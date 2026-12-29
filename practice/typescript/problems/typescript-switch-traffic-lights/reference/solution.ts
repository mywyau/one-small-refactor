export class Solution {
  trafficAction(light: string): string {
    switch (light) {
      case "red":
        return "stop";
      case "yellow":
        return "wait";
      case "green":
        return "go";
      default:
        return "unknown";
    }
  }
}
