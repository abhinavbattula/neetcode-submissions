class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        
        // Map<Integer, Integer> numsMap= new HashMap<>();

        // for(int i=0; i<nums.length; i++) {
        //     numsMap.put(nums[i], numsMap.getOrDefault(nums[i],0)+1);
        // }

        // List<Integer>[] countArray= new List[nums.length+1];

        // for(int i=0; i<countArray.length; i++ ){
        //     countArray[i]= new ArrayList<Integer>();
        // }

        // for(Map.Entry<Integer, Integer> i: numsMap.entrySet()) {
        //     countArray[i.getValue()].add(i.getKey());
        // }

        // int[] result= new int[k];
        // int index= 0;
        //  for (int i = countArray.length - 1; i >= 0 && index < k; i--) {
            
        //     for (int num : countArray[i]) {
        //         if (index < k) {
        //             result[index++] = num;
        //         } else {
        //             break;
        //         }
        //     }
        // }
        // return result;

        Map<Integer, Integer> map = new HashMap<>();

        for(int i=0; i<nums.length; i++) {
            map.put(nums[i], map.getOrDefault(nums[i],0)+1);
        }

        PriorityQueue<int[]> pq = new PriorityQueue<>((a,b)-> a[0]-b[0]);

        for(Map.Entry<Integer,Integer> e: map.entrySet()) {
            pq.add(new int[]{e.getValue(), e.getKey()});

            if(pq.size()>k){
                pq.poll();
            }
        }

        int[] result = new int[k];

        for(int i=0; i<k; i++){
            result[i]= pq.poll()[1];
        }

        return result;

    }







}
