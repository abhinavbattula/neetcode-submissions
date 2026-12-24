class Solution {
    public boolean validTree(int n, int[][] edges) {

        Map<Integer, List<Integer>> map= new HashMap<>();
        Set<Integer> cycle = new HashSet<>();
        Set<Integer> visited = new HashSet<>();

        for(int[] i: edges){
            if(map.get(i[0])== null){
                map.put(i[0], new ArrayList<Integer>());
            }
            if(map.get(i[1])==null){
                map.put(i[1], new ArrayList<Integer>());
            }

            map.get(i[0]).add(i[1]);
            map.get(i[1]).add(i[0]);
        }

        
        if(dfs(0, -1, cycle,visited, map)== false){
            return false;
        }
        

    return visited.size()==n;
    }

    private boolean dfs(int node, int nodePrev, Set<Integer> cycle, Set<Integer> visited,  Map<Integer, List<Integer>> map){

        if(cycle.contains(node)){
            return false;
        }
        if(visited.contains(node)){
            return true;
        }

        cycle.add(node);

        for(int i: map.getOrDefault(node, new ArrayList<Integer>())){
            if(nodePrev==i){
                continue;
            }
            if(dfs(i, node, cycle,visited, map)== false){
                return false;
            }
        }
        visited.add(node);
        cycle.remove(node);

        return true;
    }
}
