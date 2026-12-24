class Solution {
    public int maxAreaOfIsland(int[][] grid) {

        int[] res=new int[1];

        for(int i=0; i<grid.length; i++){
            for(int j=0; j<grid[i].length; j++){
                if(grid[i][j]==1){
                    dfs(i, j, grid,res);
                }
            }
        }

    
    return res[0];  
    }

    private int dfs(int r, int c, int[][]grid, int[] res){
        if(r<0 || c<0 || r>=grid.length || c>=grid[0].length || grid[r][c]==0){
            return 0;
        }

        int curMax=1;
        grid[r][c]=0;
        curMax+=dfs(r+1,c,grid,res);
        curMax+=dfs(r-1,c,grid,res);
        curMax+=dfs(r,c+1,grid,res);
        curMax+=dfs(r,c-1,grid,res);

        res[0]=Math.max(curMax,res[0]);

        return curMax;
    }
}
