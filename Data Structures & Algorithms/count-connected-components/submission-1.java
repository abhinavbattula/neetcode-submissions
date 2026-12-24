class Solution {
    // public int countComponents(int n, int[][] edges) {

    //     Map<Integer, List<Integer>> map = new HashMap<>();
    //     Set<Integer> visited = new HashSet<>();
    //     int result=0;

    //     for(int i[] : edges){
    //         if(map.get(i[0])== null){
    //             map.put(i[0], new ArrayList<Integer>());
    //         }
    //         if(map.get(i[1])==null){
    //             map.put(i[1], new ArrayList<Integer>());
    //         }
    //         map.get(i[0]).add(i[1]);
    //         map.get(i[1]).add(i[0]);
    //     }

    //     for(int i=0; i<n; i++){
    //         if(visited.contains(i)){
    //             continue;
    //         }
    //         result++;
    //         dfs(i, visited, map);
    //     }

    //     return result;

    // }

    // private void dfs(int node, Set<Integer> visited, Map<Integer,List<Integer>> map){
    //     if(visited.contains(node)){
    //         return;
    //     }

    //     visited.add(node);

    //     for(int i : map.getOrDefault(node, new ArrayList<Integer>())){
    //         dfs(i, visited, map);
    //     }
    // }

    Map<Integer, Integer> parent;
    Map<Integer, Integer> rank;
    public int countComponents(int n, int[][] edges) {
        this.parent = new HashMap<Integer, Integer>();
        this.rank = new HashMap<Integer,Integer>();

        int result=n;

        for(int i=0; i<n; i++){
            this.parent.put(i,i);
            this.rank.put(i,0);
        }

        for(int i=0; i<edges.length; i++){
            if(union(edges[i][0], edges[i][1])){
                result--;
            }
        }
    return result;
    }

    private int find(int n){

        while(n!= this.parent.get(n)){
            this.parent.put(n, find(this.parent.get(n)));
            n = this.parent.get(n);
        }
        return n;
    }

    private boolean union(int n1, int n2){

        int p1=find(n1);
        int p2=find(n2);
        if(p1==p2){
            return false;
        }

        if(this.rank.get(p1)>this.rank.get(p2)){
            this.parent.put(p2,p1);
        } else if(this.rank.get(p1)<this.rank.get(p2)){
            this.parent.put(p1,p2);
        }
        else{
            this.parent.put(p2,p1);
            this.rank.put(p1, this.rank.get(p1)+1);
        }

        return true;
    }






























}
