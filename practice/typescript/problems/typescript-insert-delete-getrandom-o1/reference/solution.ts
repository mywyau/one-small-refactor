export class RandomizedSet {
  private values: number[] = [];
  private indices = new Map<number, number>();

  insert(value: number): boolean {
    if (this.indices.has(value)) return false;
    this.indices.set(value, this.values.length);
    this.values.push(value);
    return true;
  }

  remove(value: number): boolean {
    const index = this.indices.get(value);
    if (index === undefined) return false;
    const lastIndex = this.values.length - 1;
    if (index !== lastIndex) {
      const last = this.values[lastIndex];
      this.values[index] = last;
      this.indices.set(last, index);
    }
    this.values.pop();
    this.indices.delete(value);
    return true;
  }

  getRandom(): number {
    return this.values[Math.floor(Math.random() * this.values.length)];
  }
}
