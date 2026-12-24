class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        
        Map<Integer, List<Integer>> map = new HashMap<>();
        HashSet<Integer> cycle = new HashSet<>();
        for(int[] i : prerequisites) {
            if(map.get(i[0])==null){
                map.put(i[0], new ArrayList<>());
            }
            map.get(i[0]).add(i[1]);
        }

        for(int i=0; i<numCourses; i++){ 
            if(dfs(i, map, cycle)==false){
                return false;
            }
        }

        return true;
    }

    private boolean dfs(int i, Map<Integer, List<Integer>> map, Set<Integer> cycle){

        if(cycle.contains(i)){
            return false;
        }
        cycle.add(i);

        for(int j: map.getOrDefault(i, new ArrayList<>())){
            if(dfs(j, map, cycle)==false) {
                return false;
            }
        }
        cycle.remove(i);        
        return true;
    }
}
