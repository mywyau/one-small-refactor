type Entry = { timestamp: number; value: string };

export class TimeMap {
  private readonly history = new Map<string, Entry[]>();

  set(key: string, value: string, timestamp: number): void {
    const entries = this.history.get(key);
    if (entries === undefined) {
      this.history.set(key, [{ timestamp, value }]);
    } else {
      entries.push({ timestamp, value });
    }
  }

  get(key: string, timestamp: number): string {
    const entries = this.history.get(key) ?? [];
    let low = 0;
    let high = entries.length;
    while (low < high) {
      const mid = low + Math.floor((high - low) / 2);
      if (entries[mid].timestamp <= timestamp) {
        low = mid + 1;
      } else {
        high = mid;
      }
    }
    return low === 0 ? "" : entries[low - 1].value;
  }
}
