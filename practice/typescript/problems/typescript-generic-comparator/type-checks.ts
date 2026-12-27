import { Solution } from "./solution";

const solution = new Solution();
const longer: string = solution.higher("owl", "lemur", (a, b) => a.length - b.length);
const higher: number = solution.higher(8, 3, (a, b) => a - b);

// @ts-expect-error Both values must match the supplied type parameter.
solution.higher<number>(8, "three", (a, b) => a - b);
// @ts-expect-error A comparator for numbers cannot compare two strings.
solution.higher<string>("owl", "lemur", (a: number, b: number) => a - b);
// @ts-expect-error Comparing strings produces a string result.
const wrongResult: number = solution.higher("owl", "lemur", (a, b) => a.length - b.length);
