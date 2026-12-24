class Solution {
    public int countComponents(int n, int[][] edges) {

        Map<Integer, List<Integer>> map = new HashMap<>();
        Set<Integer> visited = new HashSet<Integer>();
        Set<Integer> cycle = new HashSet<Integer>();
        int res =0;

        for(int[] i : edges){
            if(map.get(i[0])==null){
                map.put(i[0], new ArrayList<>());
            }
            if(map.get(i[1])==null){
                map.put(i[1], new ArrayList<>());
            }
            map.get(i[0]).add(i[1]);
            map.get(i[1]).add(i[0]);
        }    

        for(int i=0; i<n; i++){
            if(visited.contains(i)){
                continue;
            } 
            dfs(i, map, visited);
            res++;
        
        }
        return res;
    }

    private void dfs(int i,  Map<Integer, List<Integer>> map, Set<Integer> visited){
        
        if(visited.contains(i)){
            return;
        }
        visited.add(i);
        for(int j : map.getOrDefault(i, new ArrayList<>())){
            dfs(j, map, visited);
        }
        
    }
}
