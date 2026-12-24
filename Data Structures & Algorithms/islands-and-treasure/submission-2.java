class Solution {
    public void islandsAndTreasure(int[][] grid) {
        

        for(int i=0; i<grid.length; i++) {
            for(int j=0; j<grid[0].length; j++){
                if(grid[i][j]==0 || grid[i][j]==-1){
                    continue;
                } else {
                    grid[i][j]=dfs(i,j,grid);
                }
            }
        }

    }

    private int dfs(int row, int col, int[][] grid) {
         
        Queue<int[]> q = new LinkedList<>();
        int[][]visited = new int[grid.length][grid[row].length];
        q.add(new int[]{row,col});

        int res=0;
        while(!q.isEmpty()) {
            int length = q.size();
            int i=0;
            while(i<length) {
                int[] node = q.poll();
                int r = node[0];
                int c = node[1]; 
                visited[r][c]=1;

                if(grid[r][c] == 0){
                    return res;
                }
                int[][] directions = new int[][]{{1,0},{-1,0},{0,1},{0,-1}};
                for(int[] dir : directions){
                    int curRow = r+dir[0];
                    int curCol = c+dir[1];
                    if(curRow<0 || curCol<0 || curRow>= grid.length ||
                     curCol>=grid[0].length || grid[curRow][curCol]== -1 || visited[curRow][curCol]==1) {
                     continue;
                    }

                    q.add(new int[]{curRow,curCol});
                    visited[curRow][curCol]=1;
                }
                i++;
            }
        res++;

        }
        return res;
    }
}
