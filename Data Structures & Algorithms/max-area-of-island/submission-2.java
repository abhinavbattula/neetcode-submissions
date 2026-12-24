class Solution {
    public int maxAreaOfIsland(int[][] grid) {
        
        int maxArea =0;
        int[][] visited = new int[grid.length][grid[0].length];

        for(int i=0; i<grid.length; i++){
            for(int j=0; j<grid[0].length;j++){
                maxArea = Math.max(maxArea, dfs(i,j,grid, visited));
            }
        }

        return maxArea;
    }

    private int dfs(int row, int col, int[][] grid, int[][] visited) {
        if(row<0 || col<0 || row>=grid.length || col>=grid[0].length || grid[row][col]==0 || visited[row][col]==1){
            return 0;
        }
        

        visited[row][col]=1;
        int res =1;

        res+= dfs(row+1, col, grid, visited);
        res+= dfs(row-1, col, grid, visited);
        res+= dfs(row, col+1, grid, visited);
        res+= dfs(row, col-1, grid, visited);

        return res;
    }
}
