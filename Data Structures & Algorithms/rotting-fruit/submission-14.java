class Solution {
    public int orangesRotting(int[][] grid) {

        Queue<int[]> queue = new LinkedList<>();
        int fresh=0;
        int time=0;

        for(int i=0; i<grid.length; i++){
            for(int j=0; j<grid[0].length; j++){
                if(grid[i][j]==1){
                    fresh++;
                } else if(grid[i][j]==2){
                    queue.add(new int[]{i,j});
                }
            }
        }
        
        int[][] directions = {{1,0},{-1,0},{0,1},{0,-1}};

        while(fresh>0 && !queue.isEmpty()) {
            int length = queue.size();
            int index=0;
            while(index<length){
                int[] node = queue.poll();
                int row = node[0];
                int col = node[1];
                
                for(int[] i : directions) {
                    int r1=row+i[0];
                    int c1=col+i[1];
                    if(r1<0 || c1<0 || r1>=grid.length || c1>=grid[0].length || 
                                            grid[r1][c1]==0 || grid[r1][c1]==2){
                        continue;
                    } else {
                        fresh--;
                        grid[r1][c1]=2;
                        queue.add(new int[]{r1,c1});
                        }
                }
                index++;
            }
            time++;
        }
        return fresh == 0 ? time : -1;
    }
}
