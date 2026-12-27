export class Solution {
  carFleet(target: number, position: number[], speed: number[]): number {
    const cars: number[][] = Array.from({ length: position.length }, () => new Array<number>(2).fill(0));
    for (let index = 0; index < position.length; index++) {
      cars[index][0] = position[index];
      cars[index][1] = speed[index];
    }
    cars.sort((left, right) => right[0] - left[0]);
    let fleets: number = 0;
    let slowestArrival: number = -1.0;
    for (const car of cars) {
      const duration: number = (target - car[0]) / car[1];
      if (duration > slowestArrival) {
        slowestArrival = duration;
        fleets += 1;
      }
    }
    return fleets;
  }
}
