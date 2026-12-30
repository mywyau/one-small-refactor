import { javaLanguage } from "@codemirror/lang-java";
import { typescriptLanguage } from "@codemirror/lang-javascript";
import { pythonLanguage } from "@codemirror/lang-python";

function javaEntry(code) {
  const root = javaLanguage.parser.parse(code).topNode;
  const text = (node) => node ? code.slice(node.from, node.to) : "";
  const packageDeclaration = root.getChild("PackageDeclaration");
  const namespace = text(packageDeclaration?.getChild("ScopedIdentifier") ?? packageDeclaration?.getChild("Identifier")).replace(/\s/g, "");
  const candidates = [];
  let publicType = "";

  function isMain(method) {
    const modifiers = method.getChild("Modifiers");
    if (text(method.getChild("Definition")) !== "main" || !method.getChild("void")
        || !modifiers?.getChild("public") || !modifiers.getChild("static")) return false;

    const parameters = method.getChild("FormalParameters");
    const [parameter, extra] = [
      ...(parameters?.getChildren("FormalParameter") ?? []),
      ...(parameters?.getChildren("SpreadParameter") ?? []),
    ];
    if (!parameter || extra) return false;
    const array = parameter.getChild("ArrayType");
    const type = array ?? parameter;
    const name = text(type.getChild("ScopedTypeName") ?? type.getChild("TypeName")).replace(/\s/g, "");
    const dimensions = (array?.getChildren("Dimension").length ?? 0) + parameter.getChildren("Dimension").length;
    return (name === "String" || name === "java.lang.String")
      && (parameter.name === "SpreadParameter" ? dimensions === 0 : dimensions === 1);
  }

  for (let declaration = root.firstChild; declaration; declaration = declaration.nextSibling) {
    const name = text(declaration.getChild("Definition"));
    if (!publicType && declaration.getChild("Modifiers")?.getChild("public")) publicType = name;
    const body = declaration.getChild("ClassBody") ?? declaration.getChild("RecordBody")
      ?? declaration.getChild("InterfaceBody") ?? declaration.getChild("EnumBody")?.getChild("EnumBodyDeclarations");
    if (body?.getChildren("MethodDeclaration").some(isMain)) candidates.push(name);
  }
  const main = candidates.includes("Solution") ? "Solution" : candidates[0];
  if (!main) return null;
  return {
    mainClass: [namespace, main].filter(Boolean).join("."),
    sourceFile: publicType ? `${publicType}.java` : undefined,
  };
}

function hasScriptEntry(language, code) {
  const root = (language === "python" ? pythonLanguage : typescriptLanguage).parser.parse(code).topNode;
  const text = (node) => node ? code.slice(node.from, node.to) : "";

  function callsEntry(node) {
    if (!node) return false;
    if (["AwaitExpression", "UnaryExpression"].includes(node.name)) return callsEntry(node.getChild("CallExpression"));
    if (node.name !== "CallExpression") return false;
    const callee = node.firstChild;
    const name = text(callee).replace(/\s/g, "");
    return language === "python" ? name === "print"
      : /^(?:main|console\.(?:log|info|warn|error|dir))$/.test(name) || callsEntry(callee?.getChild("CallExpression"));
  }

  if (language === "python") {
    for (const statement of root.getChildren("IfStatement")) {
      const condition = statement.getChild("BinaryExpression") ?? statement.getChild("ParenthesizedExpression")?.getChild("BinaryExpression");
      if (/^(?:__name__\s*==\s*(['"])__main__\1|(['"])__main__\2\s*==\s*__name__)$/.test(text(condition))) return true;
    }
  }
  return root.getChildren("ExpressionStatement").some((statement) => callsEntry(statement.firstChild));
}

export function programEntry(language, code) {
  if (language === "java") return javaEntry(code);
  if (language === "python" || language === "typescript") return hasScriptEntry(language, code) ? {} : null;

  // Ignore comments and string literals when looking for the entry point.
  const source = code.replace(/\/\/[^\r\n]*|\/\*[\s\S]*?\*\/|"""[\s\S]*?"""|`[^`]*`|"(?:\\.|[^"\\])*"|'(?:\\.|[^'\\])*'/g,
    (token) => token.replace(/[^\r\n]/g, " "));
  if (language === "go") return /^\s*func\s+main\s*\(\s*\)\s*\{/m.test(source) ? {} : null;
  if (language === "scala") {
    return /@main\s+def\b|\bdef\s+main\s*\(\s*\w+\s*:\s*Array\s*\[\s*String\s*\]|\bobject\s+\w+\s+extends\s+(?:scala\.)?App\b/.test(source)
      ? {} : null;
  }
  return null;
}
