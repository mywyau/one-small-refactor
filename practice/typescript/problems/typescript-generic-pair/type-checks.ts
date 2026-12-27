import { Pair } from "./solution";

const platform = new Pair<string, number>("platform", 7);
const reversed: Pair<number, string> = platform.swap();
const originalLeft: string = platform.left();
const reversedLeft: number = reversed.left();
const reversedRight: string = reversed.right();

// @ts-expect-error The constructor must accept the types in their declared order.
new Pair<string, number>(7, "platform");
// @ts-expect-error The swapped pair has its types in reverse order.
const wrongOrder: Pair<string, number> = platform.swap();
// @ts-expect-error The swapped left value is a number.
const wrongValue: string = reversed.left();
