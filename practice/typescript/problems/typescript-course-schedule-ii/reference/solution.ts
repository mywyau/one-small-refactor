export class Solution {
  findOrder(numCourses: number, prerequisites: number[][]): number[] {
    const incoming: number[] = new Array<number>(numCourses).fill(0);
    const outgoing: number[] = new Array<number>(numCourses).fill(0);
    for (const pair of prerequisites) {
      incoming[pair[0]] += 1;
      outgoing[pair[1]] += 1;
    }
    const dependents: number[][] = Array.from({ length: numCourses }, () => new Array<number>(0).fill(0));
    for (let course = 0; course < numCourses; course++) {
      dependents[course] = new Array<number>(outgoing[course]).fill(0);
      outgoing[course] = 0;
    }
    for (const pair of prerequisites) {
      dependents[pair[1]][outgoing[pair[1]]] = pair[0];
      outgoing[pair[1]] += 1;
    }
    const order: number[] = new Array<number>(numCourses).fill(0);
    let next: number = 0;
    for (let course = 0; course < numCourses; course++) {
      if (incoming[course] === 0) {
        order[next] = course;
        next += 1;
      }
    }
    let read: number = 0;
    while (read < next) {
      const course: number = order[read];
      read += 1;
      for (const dependent of dependents[course]) {
        incoming[dependent] -= 1;
        if (incoming[dependent] === 0) {
          order[next] = dependent;
          next += 1;
        }
      }
    }
    if (next !== numCourses) {
      return [];
    }
    return order;
  }
}
