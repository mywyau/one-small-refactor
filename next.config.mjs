const exerciseFiles = ["./practice/*/*.tsv", "./practice/*/problems/**/*.{cjs,go,java,py,scala,ts,txt}"];
const exerciseWorkspaceFiles = [
  ...exerciseFiles,
  "./practice/java/support/tree/TreeNode.java",
  "./practice/python/support/models.py",
  "./practice/typescript/support/models.ts",
  "./practice/go/support/models.go",
];

export default {
  agentRules: false,
  outputFileTracingIncludes: {
    "/": exerciseFiles,
    "/exercises": exerciseWorkspaceFiles,
    "/topics": exerciseFiles,
    "/topics/faang": exerciseFiles,
    "/leetcode": exerciseFiles,
    "/leetcode/exercises": exerciseWorkspaceFiles,
    "/topics/scala": exerciseWorkspaceFiles,
    "/api/exercises/\\[id\\]": exerciseWorkspaceFiles,
    "/api/exercises/\\[id\\]/checks": exerciseFiles,
    "/api/exercises/\\[id\\]/solution": exerciseFiles,
    "/api/exercises/\\[id\\]/run": [...exerciseFiles, "./practice/python/practice", "./practice/python/support/*.py"],
  },
};
