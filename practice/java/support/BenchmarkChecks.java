import com.sun.source.tree.CompilationUnitTree;
import com.sun.source.tree.ExpressionTree;
import com.sun.source.tree.MemberSelectTree;
import com.sun.source.tree.MethodInvocationTree;
import com.sun.source.tree.NewClassTree;
import com.sun.source.tree.Tree;
import com.sun.source.util.JavacTask;
import com.sun.source.util.SourcePositions;
import com.sun.source.util.TreePath;
import com.sun.source.util.TreePathScanner;
import com.sun.source.util.Trees;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import javax.lang.model.element.ExecutableElement;
import javax.lang.model.element.Modifier;
import javax.lang.model.element.TypeElement;
import javax.lang.model.type.ArrayType;
import javax.lang.model.type.DeclaredType;
import javax.lang.model.type.ExecutableType;
import javax.lang.model.type.TypeKind;
import javax.lang.model.type.TypeMirror;
import javax.lang.model.util.Types;
import javax.tools.Diagnostic;
import javax.tools.DiagnosticCollector;
import javax.tools.JavaFileObject;
import javax.tools.ToolProvider;

class BenchmarkChecks {
    private record Call(Tree tree, ExpressionTree receiver, TypeMirror receiverType, String target,
            List<? extends ExpressionTree> arguments, List<? extends TypeMirror> parameters,
            boolean returnsVoid, boolean spreadArguments) {}

    private final CompilationUnitTree unit;
    private final SourcePositions positions;
    private final Types types;
    private final String source;
    private final String probeClass;
    private final List<Call> calls = new ArrayList<>();
    private int nextName;

    private BenchmarkChecks(CompilationUnitTree unit, Trees trees, Types types, String source, boolean example) {
        this.unit = unit;
        this.positions = trees.getSourcePositions();
        this.types = types;
        this.source = source;
        this.probeClass = example ? "ExampleSupport" : "BenchmarkSupport";
    }

    private int start(Tree tree) { return (int) positions.getStartPosition(unit, tree); }

    private int end(Tree tree) { return (int) positions.getEndPosition(unit, tree); }

    private String rewrite(int start, int end) {
        StringBuilder result = new StringBuilder();
        int cursor = start;
        for (Call call : calls) {
            int left = start(call.tree());
            int right = end(call.tree());
            if (left < cursor || right > end) continue;
            // The call's receiver or arguments may contain other solution calls.
            result.append(source, cursor, left).append(measuredCall(call));
            cursor = right;
        }
        return result.append(source, cursor, end).toString();
    }

    private String measuredCall(Call call) {
        String qualifier = call.target();
        String probe = call.returnsVoid() ? "measureAction" : "measureCall";
        String values = "$osrValues" + nextName++;
        List<String> evaluated = new ArrayList<>();
        List<String> arguments = new ArrayList<>();
        if (call.receiver() != null) {
            evaluated.add(expression(call.receiver()));
            qualifier = "((" + sourceType(call.receiverType()) + ") " + values + "[0])." + qualifier;
        }

        for (int index = 0; index < call.parameters().size(); index++) {
            TypeMirror type = call.parameters().get(index);
            arguments.add("(" + sourceType(type) + ") " + values + "[" + evaluated.size() + "]");
            if (call.spreadArguments() && index == call.parameters().size() - 1) {
                TypeMirror component = ((ArrayType) type).getComponentType();
                List<String> elements = call.arguments().subList(index, call.arguments().size()).stream()
                        .map(argument -> typedArgument(component, expression(argument))).toList();
                evaluated.add("new " + sourceType(types.erasure(type)) + "{" + String.join(", ", elements) + "}");
            } else {
                evaluated.add(typedArgument(type, expression(call.arguments().get(index))));
            }
        }

        return probeClass + "." + probe + "(new Object[]{" + String.join(", ", evaluated) + "}, "
                + values + " -> " + qualifier + "(" + String.join(", ", arguments) + "))";
    }

    private String expression(ExpressionTree tree) {
        return rewrite(start(tree), end(tree));
    }

    private String sourceType(TypeMirror type) {
        String sourceType = type.toString();
        return sourceType.contains("capture#") || type.getKind() == TypeKind.TYPEVAR ? types.erasure(type).toString() : sourceType;
    }

    private String typedArgument(TypeMirror type, String value) {
        if (type.getKind().isPrimitive()) return "(" + type + ") (" + value + ")";
        return probeClass + ".<" + sourceType(type) + ">argument(" + value + ")";
    }

    public static void main(String[] args) throws Exception {
        boolean example = args[0].equals("--example");
        if (example) args = Arrays.copyOfRange(args, 1, args.length);
        Path checks = Path.of(args[0]);
        Path output = Path.of(args[1]);
        String classpath = args[2];
        List<Path> files = new ArrayList<>();
        files.add(checks);
        for (String file : Arrays.copyOfRange(args, 3, args.length)) files.add(Path.of(file));

        var compiler = ToolProvider.getSystemJavaCompiler();
        var diagnostics = new DiagnosticCollector<JavaFileObject>();
        try (var manager = compiler.getStandardFileManager(diagnostics, null, null)) {
            JavacTask task = (JavacTask) compiler.getTask(null, manager, diagnostics,
                    List.of("-proc:none", "--release", "21", "-classpath", classpath), null, manager.getJavaFileObjectsFromPaths(files));
            CompilationUnitTree unit = task.parse().iterator().next();
            task.analyze();
            for (var diagnostic : diagnostics.getDiagnostics()) {
                if (diagnostic.getKind() == Diagnostic.Kind.ERROR) throw new IllegalStateException(diagnostic.toString());
            }
            Trees trees = Trees.instance(task);
            Types types = task.getTypes();
            BenchmarkChecks rewriter = new BenchmarkChecks(unit, trees, types, Files.readString(checks), example);
            boolean compiledSolution = files.stream().noneMatch(file -> file.getFileName().toString().equals("Solution.java"));

            new TreePathScanner<Void, Void>() {
                private ExecutableElement solutionCall() {
                    if (!(trees.getElement(getCurrentPath()) instanceof ExecutableElement method)) return null;
                    if (!(method.getEnclosingElement() instanceof TypeElement owner)) return null;
                    TreePath origin = trees.getPath(owner);
                    if (origin != null) {
                        return origin.getCompilationUnit().getSourceFile().getName().endsWith("/Solution.java") ? method : null;
                    }
                    String packageName = unit.getPackageName() == null ? "" : unit.getPackageName().toString();
                    boolean solutionPackage = task.getElements().getPackageOf(owner).getQualifiedName().contentEquals(packageName);
                    return compiledSolution && solutionPackage ? method : null;
                }

                private boolean spread(ExecutableElement method, List<? extends ExpressionTree> arguments,
                        List<? extends TypeMirror> parameters) {
                    if (!method.isVarArgs()) return false;
                    if (arguments.size() != parameters.size()) return true;
                    int last = arguments.size() - 1;
                    TypeMirror argument = trees.getTypeMirror(new TreePath(getCurrentPath(), arguments.get(last)));
                    return !types.isAssignable(argument, parameters.get(last));
                }

                @Override
                public Void visitMethodInvocation(MethodInvocationTree call, Void unused) {
                    ExecutableElement method = solutionCall();
                    if (method != null) {
                        ExpressionTree select = call.getMethodSelect();
                        ExpressionTree receiver = null;
                        String target = rewriter.source.substring(rewriter.start(select), rewriter.end(select));
                        if (select instanceof MemberSelectTree member && !method.getModifiers().contains(Modifier.STATIC)) {
                            receiver = member.getExpression();
                            target = member.getIdentifier().toString();
                        }
                        if (trees.getTypeMirror(new TreePath(getCurrentPath(), select)) instanceof ExecutableType signature) {
                            TypeMirror receiverType = receiver == null ? null : trees.getTypeMirror(TreePath.getPath(unit, receiver));
                            rewriter.calls.add(new Call(call, receiver, receiverType, target, call.getArguments(), signature.getParameterTypes(),
                                    signature.getReturnType().getKind() == TypeKind.VOID, spread(method, call.getArguments(), signature.getParameterTypes())));
                        }
                    }
                    return super.visitMethodInvocation(call, unused);
                }

                @Override
                public Void visitNewClass(NewClassTree call, Void unused) {
                    ExecutableElement constructor = solutionCall();
                    if (constructor != null && call.getClassBody() == null && call.getEnclosingExpression() == null) {
                        Tree identifier = call.getIdentifier();
                        String target = "new " + rewriter.source.substring(rewriter.start(identifier), rewriter.end(identifier));
                        DeclaredType constructed = (DeclaredType) trees.getTypeMirror(getCurrentPath());
                        List<? extends TypeMirror> parameters = ((ExecutableType) types.asMemberOf(constructed, constructor)).getParameterTypes();
                        rewriter.calls.add(new Call(call, null, null, target, call.getArguments(), parameters, false,
                                spread(constructor, call.getArguments(), parameters)));
                    }
                    return super.visitNewClass(call, unused);
                }
            }.scan(unit, null);

            if (example && rewriter.calls.stream().anyMatch(call -> call.tree() instanceof MethodInvocationTree)) {
                rewriter.calls.removeIf(call -> call.tree() instanceof NewClassTree);
            }
            rewriter.calls.sort(Comparator.comparingInt((Call call) -> rewriter.start(call.tree()))
                    .thenComparingInt(call -> -rewriter.end(call.tree())));
            if (rewriter.calls.isEmpty()) throw new IllegalStateException(example
                    ? "This exercise needs a custom call in Debug inputs."
                    : "The checks did not call a measurable solution method.");
            Files.writeString(output, rewriter.rewrite(0, rewriter.source.length()));
        }
    }
}
