export class Solution {
  countEntries(events: string[]): number {
    let unlocked = false;
    let entries = 0;
    for (const event of events) {
      switch (event) {
        case "coin":
          unlocked = true;
          break;
        case "push":
          if (unlocked) {
            entries++;
            unlocked = false;
          }
          break;
        case "reset":
          unlocked = false;
          break;
      }
    }
    return entries;
  }
}
