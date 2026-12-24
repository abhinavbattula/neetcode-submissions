class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        Map<Integer, List<Integer>> map = new HashMap<>();
        Set<Integer> visited = new HashSet<>();
        Set<Integer> cycle = new HashSet<>();
        List<Integer> list = new ArrayList<>();

        for(int[] i : prerequisites) {
            if(map.get(i[0])==null){
                map.put(i[0], new ArrayList<>());
            }
            map.get(i[0]).add(i[1]);
        }

        for(int i=0; i< numCourses; i++){
            if(dfs(i, map, visited, cycle, list)==false){
                return new int[]{};
            }
        }
        int[] res = new int[list.size()];
        int index=0;
        for(int i : list){
            res[index]= i;
            index++;
        }
        return res;
    }

    private boolean dfs(int i, Map<Integer, List<Integer>> map, Set<Integer> visited, Set<Integer> cycle, List<Integer>list){
        
        if(visited.contains(i)){
            return true;
        }
        if(cycle.contains(i)){
            return false;
        }
        cycle.add(i);

        for(int j: map.getOrDefault(i,new ArrayList<>())){
            if(dfs(j, map, visited, cycle,list)==false){
                return false;
            }
        }
        cycle.remove(i);
        visited.add(i);
        list.add(i);
        return true;
    }
}
