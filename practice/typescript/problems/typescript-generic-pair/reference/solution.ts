export class Pair<L, R> {
  constructor(private readonly leftValue: L, private readonly rightValue: R) {}

  left(): L {
    return this.leftValue;
  }

  right(): R {
    return this.rightValue;
  }

  swap(): Pair<R, L> {
    return new Pair(this.rightValue, this.leftValue);
  }
}
