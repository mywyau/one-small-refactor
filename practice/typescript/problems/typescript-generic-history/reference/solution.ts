export class History<T> {
  private readonly entries: T[] = [];

  add(value: T): void {
    this.entries.push(value);
  }

  get(index: number): T {
    return this.entries[index];
  }

  size(): number {
    return this.entries.length;
  }
}
