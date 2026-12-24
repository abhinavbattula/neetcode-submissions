class Solution {

    Map<Integer, Integer> parent;
    Map<Integer, Integer> rank;

    public int[] findRedundantConnection(int[][] edges) {
        this.parent= new HashMap<>();
        this.rank = new HashMap<>();

        for(int i=1; i<=edges.length; i++){
            this.parent.put(i,i);
            this.rank.put(i,0);
        }

        for(int i=0; i<edges.length; i++){
            if(union(edges[i][0],edges[i][1])==false){
                return new int[]{edges[i][0],edges[i][1]};
            }
        }
        return new int[]{};

    }

    private int find(int n){
        if(n!=this.parent.get(n)){
            this.parent.put(n, find(this.parent.get(n)));
        }
        return this.parent.get(n);
    }

    private boolean union(int n1, int n2) {
        int p1 = find(n1);
        int p2 = find(n2);
        if(p1==p2){
            return false;
        } 

        if(this.rank.get(p1)>this.rank.get(p2)){
            this.parent.put(p2,p1);
        } else if( this.rank.get(p1)<this.rank.get(p2)){
            this.parent.put(p1,p2);
        } else{
            this.parent.put(p2, p1);
            this.rank.put(p1, this.rank.get(p1)+1);
        }
        return true;
    }
}
