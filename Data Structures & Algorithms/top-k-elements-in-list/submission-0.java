class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        
        Map<Integer, Integer> numsMap= new HashMap<>();

        for(int i=0; i<nums.length; i++) {
            numsMap.put(nums[i], numsMap.getOrDefault(nums[i],0)+1);
        }

        List<Integer>[] countArray= new List[nums.length+1];

        for(int i=0; i<countArray.length; i++ ){
            countArray[i]= new ArrayList<Integer>();
        }

        for(Map.Entry<Integer, Integer> i: numsMap.entrySet()) {
            countArray[i.getValue()].add(i.getKey());
        }

        int[] result= new int[k];
        int index= 0;
         for (int i = countArray.length - 1; i >= 0 && index < k; i--) {
            
            for (int num : countArray[i]) {
                if (index < k) {
                    result[index++] = num;
                } else {
                    break;
                }
            }
        }
        return result;
    }
}
