import { copyFile, readFile, writeFile } from "node:fs/promises";
import path from "node:path";

const driverFiles = {
  java: "DebugMain.java",
  python: "debug_main.py",
  typescript: "debug-main.ts",
  scala: "DebugMain.scala",
  go: "debug_main.go",
};

const resultLaunchers = {
  java: {
    file: "DebugCase.java",
    source: `class DebugMain {
    public static void main(String[] args) {
        String wrapped = java.util.Arrays.deepToString(new Object[]{DebugCase.run()});
        System.out.println(wrapped.substring(1, wrapped.length() - 1));
    }
}
`,
  },
  python: {
    file: "debug_case.py",
    source: `from debug_case import run

print(run())
`,
  },
  typescript: {
    file: "debug-case.ts",
    source: `import { run } from "./debug-case";

console.log(run());
`,
  },
  scala: {
    file: "DebugCase.scala",
    source: `object DebugMain {
  def main(args: Array[String]): Unit = {
    val wrapped = java.util.Arrays.deepToString(Array[AnyRef](DebugCase.run().asInstanceOf[AnyRef]))
    println(wrapped.substring(1, wrapped.length - 1))
  }
}
`,
  },
  go: {
    file: "debug_case.go",
    source: `package main

import "fmt"

func main() {
    fmt.Println(debugRun())
}
`,
  },
};

function goMainPackage(source) {
  return source.replace(/^(\s*package[ \t]+)exercise\b/m, "$1main");
}

export async function prepareDebugProgram(language, { scratch, sourceFile, code, driver, support, model, showResult, program }) {
  const entry = driverFiles[language];
  const programFile = program?.sourceFile ?? sourceFile;
  const files = [programFile];
  await writeFile(path.join(scratch, programFile), language === "go" ? goMainPackage(code) : code);
  if (!program) {
    const resultLauncher = showResult ? resultLaunchers[language] : null;
    await writeFile(path.join(scratch, entry), resultLauncher?.source ?? driver);
    files.push(entry);
    if (resultLauncher) {
      await writeFile(path.join(scratch, resultLauncher.file), driver);
      files.push(resultLauncher.file);
    }
  }
  if (model && path.basename(model) !== programFile) {
    const file = path.basename(model);
    await copyFile(model, path.join(scratch, file));
    files.push(file);
  }

  switch (language) {
    case "java":
      return [["javac", ["--release", "21", "-d", ".", ...files]], ["java", ["-cp", ".", program?.mainClass ?? "DebugMain"]]];
    case "python":
      await copyFile(path.join(support, "models.py"), path.join(scratch, "models.py"));
      return [["python3", ["-u", program ? sourceFile : entry]]];
    case "typescript": {
      await copyFile(path.join(support, "models.ts"), path.join(scratch, "models.ts"));
      const compiler = path.resolve("node_modules/typescript/lib/tsc.js");
      return [
        [process.execPath, [compiler, "--target", "es2022", "--module", "commonjs", "--strict", "--noEmitOnError", "--pretty", "false", ...files, "models.ts"]],
        [process.execPath, [program ? "solution.js" : "debug-main.js"]],
      ];
    }
    case "scala": {
      const javaHome = process.env.SCALA_JAVA_HOME && path.resolve(process.env.SCALA_JAVA_HOME);
      const jvm = javaHome ? ["--java-home", javaHome] : ["--jvm", "system"];
      return [[process.env.SCALA_CLI || "scala-cli", [
        "run", ...files, "--server=false", "--scala", "3.3.6", ...jvm, "--color", "never",
        ...(program ? [] : ["--main-class", "DebugMain"]),
      ], javaHome ? { JAVA_HOME: javaHome } : undefined]];
    }
    case "go": {
      const models = await readFile(path.join(support, "models.go"), "utf8");
      await Promise.all([
        copyFile(path.join(support, "go.mod"), path.join(scratch, "go.mod")),
        writeFile(path.join(scratch, "models.go"), goMainPackage(models)),
      ]);
      return [["go", ["run", "."], { GOWORK: "off", GOTOOLCHAIN: "local" }]];
    }
  }
}
