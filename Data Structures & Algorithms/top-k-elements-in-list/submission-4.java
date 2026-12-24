class Solution {
    public int[] topKFrequent(int[] nums, int k) {

        List<Integer>[] intList = new List[nums.length+1];

        Map<Integer, Integer> map = new HashMap<>();

        for(int i=0; i<nums.length; i++){

            map.put(nums[i], map.getOrDefault(nums[i], 0)+1);
        }

        for(int i=0; i<=nums.length;i++){

            intList[i]= new ArrayList<>();

        }

        for(Map.Entry<Integer,Integer> m : map.entrySet()){
            
            intList[m.getValue()].add(m.getKey());
        }

        int[] result = new int[k];
        int index=0;

        for(int i=intList.length-1; i>0 && index<k; i--){

            for(int r : intList[i]){
                result[index]=r;
                index++;
            }
        }

        return result;
        
    }
}
