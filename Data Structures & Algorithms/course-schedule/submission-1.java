class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        
     Map<Integer, List<Integer>> map = new HashMap<>();
        Set<Integer> visited = new HashSet<>();

        for(int i=0; i< prerequisites.length; i++){
            if(!map.containsKey(prerequisites[i][0])){
                map.put(prerequisites[i][0], new ArrayList<>());
            }
            map.get(prerequisites[i][0]).add(prerequisites[i][1]);
        }
        
        for(int i=0; i<numCourses; i++){
            if(dfs(i, map, visited)==false){
                return false;
            }
        }

        return true;
    }

    private boolean dfs(int course, Map<Integer,List<Integer>> map, Set<Integer> visited){

        if(visited.contains(course)){
            return false;
        }
        if(map.get(course)==null){
            return true;
        }
        visited.add(course);
        for(int i: map.get(course)){
            if(dfs(i, map, visited) == false){
                return false;
            }
        }
        map.put(course,null);
        visited.remove(course);
        return true;
    }
}
