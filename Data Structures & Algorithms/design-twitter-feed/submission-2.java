class Twitter {

    int index;
    Map<Integer, List<int[]>> tweetsMap;
    Map<Integer, Set<Integer>> followMap;

    public Twitter() {
        this.index = 0;
        this.tweetsMap = new HashMap<>();
        this.followMap = new HashMap<>();
    }
    
    public void postTweet(int userId, int tweetId) {
        tweetsMap.computeIfAbsent(userId, k -> new ArrayList<>()).add(new int[]{this.index, tweetId});
        this.index++;
    }
    
    public List<Integer> getNewsFeed(int userId) {
        List<Integer> res = new ArrayList<>();
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(b[0], a[0]));
        
        // Get all followees including self
        Set<Integer> followees = new HashSet<>(followMap.getOrDefault(userId, new HashSet<>()));
        followees.add(userId); // User sees their own tweets
        
        // Add most recent tweet from each followee to priority queue
        for(int followeeId : followees){
            if(tweetsMap.containsKey(followeeId)) {
                List<int[]> tweetList = tweetsMap.get(followeeId);
                int lastIndex = tweetList.size() - 1;
                int[] tweet = tweetList.get(lastIndex);
                pq.offer(new int[]{tweet[0], tweet[1], followeeId, lastIndex});
            }
        }

        // Get top 10 most recent tweets
        while(!pq.isEmpty() && res.size() < 10) {
            int[] tweetDetails = pq.poll();
            res.add(tweetDetails[1]); // Add tweetId to result
            
            int followeeId = tweetDetails[2];
            int currentIndex = tweetDetails[3];
            
            // Add next older tweet from same user if exists
            if(currentIndex > 0){
                List<int[]> tweetList = tweetsMap.get(followeeId);
                int[] nextTweet = tweetList.get(currentIndex - 1);
                pq.offer(new int[]{nextTweet[0], nextTweet[1], followeeId, currentIndex - 1});
            }
        }

        return res;
    }
    
    public void follow(int followerId, int followeeId) {
        followMap.computeIfAbsent(followerId, k -> new HashSet<>()).add(followeeId);
    }
    
    public void unfollow(int followerId, int followeeId) {
        Set<Integer> followees = followMap.get(followerId);
        if(followees != null){
            followees.remove(followeeId);
        }
    }
}