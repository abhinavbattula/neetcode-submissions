class Solution {
    
    Map<Integer, Integer> rank;
    Map<Integer, Integer> parent;

    public Solution(){
        this.rank = new HashMap<>();
        this.parent = new HashMap<>();
    }    
    
    public int[] findRedundantConnection(int[][] edges) {
        
        for( int i=1; i<= edges.length; i++){
            rank.put(i, 0);
            parent.put(i,i);
        }

        for(int[] i: edges){
            if(union(i[0], i[1])==true){
                return new int[]{i[0],i[1]};
            }
        }
        return new int[]{};  
    }

    private int find(int i){
        
        if(i!=parent.get(i)){
            parent.put(i, find(parent.get(i)));
        }
        return parent.get(i);
    }

    private boolean union(int i, int j){
        int p1 = find(i);
        int p2 = find(j);
        if(p1==p2){
            return true;
        }
        if(rank.get(p1)>rank.get(p2)){
            parent.put(p2,p1);
            rank.put(p1, rank.get(p1)+1);
        } else if(rank.get(p2)>rank.get(p1)){
            parent.put(p1,p2);
            rank.put(p2, rank.get(p2)+1);
        } else{
            parent.put(p2,p1);
            rank.put(p1, rank.get(p1)+1);
        }

        return false;
    }
}
