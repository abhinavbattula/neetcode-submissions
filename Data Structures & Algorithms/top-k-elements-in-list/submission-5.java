class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        // PriorityQueue<int[]> pq = new PriorityQueue<>((a,b)->a[0]-b[0]);
        Map<Integer, Integer> map = new HashMap<>();

        for(int i=0; i<nums.length; i++){
            map.put(nums[i], map.getOrDefault(nums[i],0)+1);
        }

        List<Integer>[] list = new List[nums.length+1];
        
        for(Map.Entry<Integer, Integer> i : map.entrySet()){
            if(list[i.getValue()]==null){
                list[i.getValue()]=new ArrayList<>();
            }
            list[i.getValue()].add(i.getKey());
        }
        int[] res = new int[k];
        int index=0;
        for(int i=list.length-1; i>=0 && index<k; i--){
            if(list[i]==null){
                continue;
            }
            for(int j : list[i]){
                res[index]=j;
                index++;
            }
        }
        return res;
        
    }
}
