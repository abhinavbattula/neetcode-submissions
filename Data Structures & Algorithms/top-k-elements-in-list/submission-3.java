class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        PriorityQueue<int[]> pq = new PriorityQueue<>((a,b)->a[0]-b[0]);
        Map<Integer, Integer> map = new HashMap<>();

        for(int i=0; i<nums.length; i++){
            map.put(nums[i], map.getOrDefault(nums[i],0)+1);
        }

        for(Map.Entry<Integer, Integer> i : map.entrySet()){
            pq.add(new int[]{i.getValue(), i.getKey()});
            if(pq.size()>k){
                pq.poll();
            }
        }

        int[] res = new int[k];
        for(int i=0; i<k; i++){
            int[] node=pq.poll();
            res[i]=node[1];
        }
        return res;
    }
}
