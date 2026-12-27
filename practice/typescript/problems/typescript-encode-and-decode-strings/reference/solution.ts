export class Codec {
  encode(strs: string[]): string {
    return strs.map((value) => `${value.length}:${value}`).join("");
  }

  decode(s: string): string[] {
    const result: string[] = [];
    let cursor = 0;
    while (cursor < s.length) {
      const separator = s.indexOf(":", cursor);
      const length = Number(s.slice(cursor, separator));
      const start = separator + 1;
      cursor = start + length;
      result.push(s.slice(start, cursor));
    }
    return result;
  }
}
