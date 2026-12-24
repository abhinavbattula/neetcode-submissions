class Solution {
    public boolean validTree(int n, int[][] edges) {

        Map<Integer, List<Integer>> map = new HashMap<>();
        Set<Integer> visited = new HashSet<>();
        Set<Integer> cycle = new HashSet<>();

        for(int[] i: edges){
            if(map.get(i[0])==null){
                map.put(i[0], new ArrayList<>());
            }
            if(map.get(i[1])==null){
                map.put(i[1], new ArrayList<>());
            }
            map.get(i[0]).add(i[1]);
            map.get(i[1]).add(i[0]);
        }

       
        if(dfs(0, -1, map, visited,cycle)==false){
            return false;
        }
    
        return visited.size()==n;
    }

    private boolean dfs(int i, int prev, Map<Integer, List<Integer>> map, Set<Integer> visited, Set<Integer>cycle){
        if(visited.contains(i)){
            return true;
        }
        if(cycle.contains(i)){
            return false;
        }

        cycle.add(i);

        for(int j : map.getOrDefault(i, new ArrayList<>())){
            if(j==prev){
                continue;
            }
            if(dfs(j, i, map, visited,cycle)==false){
                return false;
            }
        }
        visited.add(i);
        cycle.remove(i);

        return true;
    }
}
