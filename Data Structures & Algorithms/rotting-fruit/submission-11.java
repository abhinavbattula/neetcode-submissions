class Solution {
    public int orangesRotting(int[][] grid) {

        int[] fresh = new int[1];
        fresh[0]=0;
        Queue<int[]> queue = new LinkedList<>();
        int[][] visited = new int[grid.length][grid[0].length];

        for(int i=0; i<grid.length; i++){
            for(int j=0; j<grid[0].length; j++) {
                if(grid[i][j]==1){
                    fresh[0]++;
                } else if( grid[i][j]==2){
                    visited[i][j]=1;
                    queue.add(new int[]{i,j});
                }
            }
        } 
        int res = dfs(fresh, queue, visited, grid);
        System.out.println(fresh[0]);
        return fresh[0] > 0 ? -1 : res ;
        
    }

    private int dfs(int[] fresh, Queue<int[]> queue, int[][] visited, int[][] grid){

        int res=0;
        while(!queue.isEmpty()) {
            int length = queue.size();
            int index=0;
            if(fresh[0]==0){
                return res;
            }
            while(index<length){
                int[] node = queue.poll();
                int row = node[0];
                int col = node[1];
                visited[row][col]=1;
                int[][] directions = {{1,0}, {-1,0}, {0,1},{0,-1}};
                for(int[] dir : directions){
                    int r = row+dir[0];
                    int c = col+dir[1];
                    if(r<0 || c<0 || r>=grid.length || c>=grid[0].length || 
                            grid[r][c]==0 || visited[r][c]==1){
                        continue;
                    }
                    queue.add(new int[]{r,c});
                    visited[r][c]=1;
                    fresh[0]= fresh[0]-1;
                }

                index++;
            }
            res++;
        }
        return res;
    }
}
