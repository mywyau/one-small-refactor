package exercise

import "sort"

const feedSize = 10

type tweet struct {
	sequence int64
	id       int
}

type Twitter struct {
	follows      map[int]map[int]bool
	posts        map[int][]tweet
	nextSequence int64
}

func NewTwitter() *Twitter {
	return &Twitter{follows: make(map[int]map[int]bool), posts: make(map[int][]tweet)}
}

func (t *Twitter) PostTweet(userId, tweetId int) {
	t.posts[userId] = append(t.posts[userId], tweet{sequence: t.nextSequence, id: tweetId})
	t.nextSequence++
}

func (t *Twitter) GetNewsFeed(userId int) []int {
	recent := []tweet{}
	addRecent := func(author int) {
		timeline := t.posts[author]
		start := max(0, len(timeline)-feedSize)
		recent = append(recent, timeline[start:]...)
	}
	addRecent(userId)
	for followee := range t.follows[userId] {
		addRecent(followee)
	}
	sort.Slice(recent, func(i, j int) bool { return recent[i].sequence > recent[j].sequence })
	feed := make([]int, min(feedSize, len(recent)))
	for i := range feed {
		feed[i] = recent[i].id
	}
	return feed
}

func (t *Twitter) Follow(followerId, followeeId int) {
	if followerId == followeeId {
		return
	}
	if t.follows[followerId] == nil {
		t.follows[followerId] = make(map[int]bool)
	}
	t.follows[followerId][followeeId] = true
}

func (t *Twitter) Unfollow(followerId, followeeId int) {
	delete(t.follows[followerId], followeeId)
}
