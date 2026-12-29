export class Solution {
  openingHour(day: string): number {
    switch (day) {
      case "mon":
      case "tue":
      case "wed":
      case "thu":
      case "fri":
        return 9;
      case "sat":
      case "sun":
        return 10;
      default:
        return -1;
    }
  }
}
