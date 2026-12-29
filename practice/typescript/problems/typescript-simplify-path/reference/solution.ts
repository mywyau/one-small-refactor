export class Solution {
  simplifyPath(path: string): string {
    const segments: string[] = path.split("/");
    const directories: string[] = [];
    for (const segment of segments) {
      if (segment === "..") {
        if (directories.length > 0) {
          directories.pop();
        }
      } else if (segment !== "" && segment !== ".") {
        directories.push(segment);
      }
    }
    return "/" + directories.join("/");
  }
}
