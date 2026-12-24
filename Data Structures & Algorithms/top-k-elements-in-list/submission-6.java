class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> map = new HashMap<>();
        int[] result = new int[k];
        List<Integer>[] list = new List[nums.length + 1];

        for (int i : nums) {
            if (map.containsKey(i)) {
                map.put(i, map.get(i) + 1);
            } else {
                map.put(i, 1);
            }
        }

        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            if (list[entry.getValue()] == null) {
                list[entry.getValue()] = new ArrayList<>();
            }
            list[entry.getValue()].add(entry.getKey());
        }
        int count = 0;
        for (int i = list.length - 1; i > 0; i--) {
            if (list[i] == null) {
                continue;
            }
            for (int j : list[i]) {
                result[count] = j;
                count++;
                if (count == k) {
                    return result;
                }
            }
        }
        return result;
    }
}
