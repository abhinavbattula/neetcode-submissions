class Solution {
    public int maxAreaOfIsland(int[][] grid) {
        
        int maxArea =0;
        int[] res = new int[1];

        for(int i=0; i<grid.length; i++){
            for(int j=0; j<grid[0].length;j++){
                res[0]=0;
                dfs(i,j,res,grid);
                maxArea = Math.max(maxArea, res[0]);
            }
        }

        return maxArea;
    }

    private void dfs(int row, int col, int[] res, int[][] grid ) {
        if(row<0 || col<0 || row>=grid.length || col>=grid[0].length || grid[row][col]==0){
            return;
        }
        res[0]++;

        grid[row][col]=0;

        dfs(row+1, col, res, grid);
        dfs(row-1, col, res, grid);
        dfs(row, col+1, res, grid);
        dfs(row, col-1, res, grid);

    }
}
