import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

class Twitter {
    private static final int FEED_SIZE = 10;

    private record Tweet(long sequence, int id) {}

    private final Map<Integer, Set<Integer>> follows = new HashMap<>();
    private final Map<Integer, List<Tweet>> posts = new HashMap<>();
    private long nextSequence;

    public void postTweet(int userId, int tweetId) {
        posts.computeIfAbsent(userId, ignored -> new ArrayList<>()).add(new Tweet(nextSequence++, tweetId));
    }

    public List<Integer> getNewsFeed(int userId) {
        List<Tweet> recent = new ArrayList<>();
        addRecent(userId, recent);
        for (int followee : follows.getOrDefault(userId, Set.of())) {
            addRecent(followee, recent);
        }
        return recent.stream()
                .sorted(Comparator.comparingLong(Tweet::sequence).reversed())
                .limit(FEED_SIZE)
                .map(Tweet::id)
                .toList();
    }

    public void follow(int followerId, int followeeId) {
        if (followerId != followeeId) {
            follows.computeIfAbsent(followerId, ignored -> new HashSet<>()).add(followeeId);
        }
    }

    public void unfollow(int followerId, int followeeId) {
        Set<Integer> followees = follows.get(followerId);
        if (followees != null) {
            followees.remove(followeeId);
        }
    }

    private void addRecent(int author, List<Tweet> recent) {
        List<Tweet> timeline = posts.getOrDefault(author, List.of());
        recent.addAll(timeline.subList(Math.max(0, timeline.size() - FEED_SIZE), timeline.size()));
    }
}
