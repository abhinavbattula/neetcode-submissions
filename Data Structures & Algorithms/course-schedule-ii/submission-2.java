class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {

        Map<Integer, List<Integer>> map = new HashMap<>();
        Set<Integer> visited = new HashSet<>();
        Set<Integer> cycle = new HashSet<>();
        List<Integer> res = new ArrayList<>();

        for(int[] i: prerequisites) {
            if(map.get(i[0]) ==null){
                map.put(i[0], new ArrayList<Integer>());
            }
            map.get(i[0]).add(i[1]);
        }

        for(int i=0; i<numCourses; i++){
            if(dfs(i, visited, cycle, map, res)==false){
                return new int[]{};
            }
        }

        int index=0;
        int[] result= new int[res.size()];
        for(int i: res) {
            result[index]=i;
            index++;
        }
    return result;
        
    }

    private boolean dfs(int course, Set<Integer> visited, Set<Integer> cycle, Map<Integer, List<Integer>> map, List<Integer> res) {
            if(visited.contains(course)){
                return true;
            }
            if(cycle.contains(course)){
                return false;
            }

            cycle.add(course);

            for(int i: map.getOrDefault(course, new ArrayList<Integer>())){
                if(dfs(i, visited, cycle, map, res) == false){
                    return false;
                }
            }
            visited.add(course);
            cycle.remove(course);
            res.add(course);

            return true;
    }
}
