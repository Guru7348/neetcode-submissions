class Obj{
    private int time;
    private int tweetId;
    Obj next = null;

    public Obj(int time, int tweetId){
        this.time = time;
        this.tweetId = tweetId;
    }
}

class Twitter {
    Map<Integer,Set<Integer>> followersList;
    Map<Integer,Obj> tweets;
    private int time = 0;
    
    public Twitter() {
        followersList = new HashMap<>();
        tweets =  new HashMap<>();
    }
    
    public void postTweet(int userId, int tweetId) {
        if(!tweets.containsKey(userId)){
            tweets.put(userId,new Obj(time,tweetId));
        }else{
            Obj tweet = tweets.get(userId);
            Obj newTweet = new Obj(time,tweetId);
            newTweet.next = tweet;
            tweets.put(userId,newTweet);
        }
        time++;
    }
    
    public List<Integer> getNewsFeed(int userId) {
        Set<Integer> followers = followersList.getOrDefault(
            userId, Collections.emptySet()
        );

        PriorityQueue<Obj> pq = new PriorityQueue<>((a,b) -> Integer.compare(b.time,a.time));
        if(tweets.containsKey(userId)){
            pq.offer(tweets.get(userId));
        }
        for (int follower : followers) {
            if (tweets.containsKey(follower)) {
                pq.offer(tweets.get(follower));
            }
        }
        int count = 0;
        List<Integer> recentTweets = new ArrayList<>();
        while(count<10 && !pq.isEmpty()){
            Obj polled = pq.poll();
            recentTweets.add(polled.tweetId);
            count++;
            if(polled.next!=null){
                pq.offer(polled.next);
            }
        }
        return recentTweets;      
    }
    
    public void follow(int followerId, int followeeId) {
        if (followerId == followeeId) return;

        followersList.computeIfAbsent(
            followerId, a -> new HashSet<>()
        ).add(followeeId);
    }

    public void unfollow(int followerId, int followeeId) {
        if (followersList.containsKey(followerId)) {
            followersList.get(followerId).remove(followeeId);
        }
    }
}
