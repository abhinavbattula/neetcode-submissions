class Solution {
    public int countComponents(int n, int[][] edges) {

        Map<Integer, List<Integer>> map = new HashMap<>();
        Set<Integer> visited = new HashSet<>();
        int result=0;

        for(int i[] : edges){
            if(map.get(i[0])== null){
                map.put(i[0], new ArrayList<Integer>());
            }
            if(map.get(i[1])==null){
                map.put(i[1], new ArrayList<Integer>());
            }
            map.get(i[0]).add(i[1]);
            map.get(i[1]).add(i[0]);
        }

        for(int i=0; i<n; i++){
            if(visited.contains(i)){
                continue;
            }
            result++;
            dfs(i, visited, map);
        }

        return result;

    }

    private void dfs(int node, Set<Integer> visited, Map<Integer,List<Integer>> map){
        if(visited.contains(node)){
            return;
        }

        visited.add(node);

        for(int i : map.getOrDefault(node, new ArrayList<Integer>())){
            dfs(i, visited, map);
        }
    }
}
