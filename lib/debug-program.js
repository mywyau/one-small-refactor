const emptyDrivers = {
  java: `class DebugCase {
    static Object run() {
        throw new UnsupportedOperationException("Return the result of calling your solution here.");
    }
}
`,
  python: `import solution

def run():
    raise NotImplementedError("Return the result of calling your solution here.")
`,
  typescript: `import * as solution from "./solution";

export function run() {
  throw new Error("Return the result of calling your solution here.");
}
`,
  scala: `object DebugCase {
  def run(): Any = {
    throw new UnsupportedOperationException("Return the result of calling your solution here.")
  }
}
`,
  go: `package main

func debugRun() any {
    panic("Return the result of calling your solution here.")
}
`,
};

const removeElementDrivers = {
  java: `class DebugCase {
    static Object run() {
        int[] nums = {2, 7, 2, 8, 0};
        int target = 2;
        return new Solution().removeElement(nums, target);
    }
}
`,
  python: `from solution import Solution

def run():
    nums = [2, 7, 2, 8, 0]
    target = 2
    return Solution().remove_element(nums, target)
`,
  typescript: `import { Solution } from "./solution";

export function run() {
  const nums = [2, 7, 2, 8, 0];
  const target = 2;
  return new Solution().removeElement(nums, target);
}
`,
  scala: `object DebugCase {
  def run(): Any = {
    val nums = Array(2, 7, 2, 8, 0)
    val target = 2
    new Solution().removeElement(nums, target)
  }
}
`,
  go: `package main

func debugRun() any {
    nums := []int{2, 7, 2, 8, 0}
    target := 2
    return removeElement(nums, target)
}
`,
};

export function debugDriver(problemId, language) {
  const example = problemId === "remove-element";
  return { example, code: (example ? removeElementDrivers : emptyDrivers)[language] };
}
