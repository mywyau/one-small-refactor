export class Solution {
  isInterleave(s1: string, s2: string, s3: string): boolean {
    if (s1.length + s2.length !== s3.length) {
      return false;
    }
    const possible: boolean[] = new Array<boolean>(s2.length + 1).fill(false);
    possible[0] = true;
    for (let i = 1; i < s2.length + 1; i++) {
      possible[i] = possible[i - 1] && s2[i - 1] === s3[i - 1];
    }
    for (let first = 1; first < s1.length + 1; first++) {
      possible[0] = possible[0] && s1[first - 1] === s3[first - 1];
      for (let second = 1; second < s2.length + 1; second++) {
        const desired: string = s3[first + second - 1];
        possible[second] = possible[second] && s1[first - 1] === desired || possible[second - 1] && s2[second - 1] === desired;
      }
    }
    return possible[s2.length];
  }
}
