class NumberHeap {
  private readonly values: number[] = [];

  constructor(private readonly before: (left: number, right: number) => boolean) {}

  get size(): number {
    return this.values.length;
  }

  peek(): number {
    return this.values[0];
  }

  push(value: number): void {
    let index = this.values.length;
    this.values.push(value);
    while (index > 0) {
      const parent = Math.floor((index - 1) / 2);
      if (!this.before(value, this.values[parent])) {
        break;
      }
      this.values[index] = this.values[parent];
      index = parent;
    }
    this.values[index] = value;
  }

  pop(): number {
    const first = this.peek();
    const last = this.values.pop()!;
    let index = 0;
    while (2 * index + 1 < this.size) {
      let child = 2 * index + 1;
      if (child + 1 < this.size && this.before(this.values[child + 1], this.values[child])) {
        child++;
      }
      if (!this.before(this.values[child], last)) {
        break;
      }
      this.values[index] = this.values[child];
      index = child;
    }
    if (this.size > 0) {
      this.values[index] = last;
    }
    return first;
  }
}

export class KthLargest {
  private readonly largest = new NumberHeap((left, right) => left < right);

  constructor(private readonly k: number, nums: number[]) {
    for (const value of nums) {
      this.add(value);
    }
  }

  add(val: number): number {
    this.largest.push(val);
    if (this.largest.size > this.k) {
      this.largest.pop();
    }
    return this.largest.peek();
  }
}
