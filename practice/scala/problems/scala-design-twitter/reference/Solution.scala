import scala.collection.mutable
import scala.jdk.CollectionConverters.*

class Twitter {
  private case class Tweet(sequence: Long, id: Int)

  private val feedSize = 10
  private val follows = mutable.Map.empty[Int, mutable.Set[Int]]
  private val posts = mutable.Map.empty[Int, mutable.ArrayBuffer[Tweet]]
  private var nextSequence = 0L

  def postTweet(userId: Int, tweetId: Int): Unit = {
    posts.getOrElseUpdate(userId, mutable.ArrayBuffer.empty) += Tweet(nextSequence, tweetId)
    nextSequence += 1
  }

  def getNewsFeed(userId: Int): java.util.List[java.lang.Integer] = {
    val authors = Iterator.single(userId) ++ follows.get(userId).iterator.flatMap(_.iterator)
    authors.flatMap(id => posts.get(id).iterator.flatMap(_.takeRight(feedSize)))
      .toList.sortBy(_.sequence)(Ordering.Long.reverse).take(feedSize)
      .map(tweet => java.lang.Integer.valueOf(tweet.id)).asJava
  }

  def follow(followerId: Int, followeeId: Int): Unit = {
    if (followerId != followeeId) {
      follows.getOrElseUpdate(followerId, mutable.Set.empty) += followeeId
    }
  }

  def unfollow(followerId: Int, followeeId: Int): Unit = {
    follows.get(followerId).foreach(_.remove(followeeId))
  }
}
