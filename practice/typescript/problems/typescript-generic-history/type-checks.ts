import { History } from "./solution";

const events = new History<string>();
const scores = new History<number>();

events.add("opened");
scores.add(7);
const event: string = events.get(0);
const score: number = scores.get(0);

// @ts-expect-error A history of strings only accepts strings.
events.add(7);
// @ts-expect-error A history of numbers only accepts numbers.
scores.add("opened");
// @ts-expect-error A history of strings returns a string.
const numericEvent: number = events.get(0);
