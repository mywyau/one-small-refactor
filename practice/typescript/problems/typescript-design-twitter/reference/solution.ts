type Tweet = { sequence: number; id: number };

export class Twitter {
  private readonly feedSize = 10;
  private readonly follows = new Map<number, Set<number>>();
  private readonly posts = new Map<number, Tweet[]>();
  private nextSequence = 0;

  postTweet(userId: number, tweetId: number): void {
    const tweet = { sequence: this.nextSequence++, id: tweetId };
    const timeline = this.posts.get(userId);
    if (timeline === undefined) {
      this.posts.set(userId, [tweet]);
    } else {
      timeline.push(tweet);
    }
  }

  getNewsFeed(userId: number): number[] {
    const authors = [userId, ...(this.follows.get(userId) ?? [])];
    const recent = authors.flatMap((author) => this.posts.get(author)?.slice(-this.feedSize) ?? []);
    recent.sort((left, right) => right.sequence - left.sequence);
    return recent.slice(0, this.feedSize).map((tweet) => tweet.id);
  }

  follow(followerId: number, followeeId: number): void {
    if (followerId === followeeId) {
      return;
    }
    const followees = this.follows.get(followerId);
    if (followees === undefined) {
      this.follows.set(followerId, new Set([followeeId]));
    } else {
      followees.add(followeeId);
    }
  }

  unfollow(followerId: number, followeeId: number): void {
    this.follows.get(followerId)?.delete(followeeId);
  }
}
