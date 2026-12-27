type Entry = { value: number; minimum: number };

export class MinStack {
  private readonly entries: Entry[] = [];

  push(val: number): void {
    const previous = this.entries.at(-1);
    const minimum = previous === undefined ? val : Math.min(val, previous.minimum);
    this.entries.push({ value: val, minimum });
  }

  pop(): void {
    this.entries.pop();
  }

  top(): number {
    return this.entries[this.entries.length - 1].value;
  }

  getMin(): number {
    return this.entries[this.entries.length - 1].minimum;
  }
}
