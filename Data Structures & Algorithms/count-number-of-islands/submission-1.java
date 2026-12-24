class Solution {
    public int numIslands(char[][] grid) {

        int count =0;
        for(int i=0; i<grid.length; i++){
            for(int j=0; j<grid[0].length;j++) {
                if(grid[i][j]=='1'){
                    count++;
                    // dfs(i, j, grid);
                    bfs(i,j,grid);
                }
            }
        }
    
        return count;
    }

    // private void dfs(int row, int col, char[][] grid) {

    //     if(row<0 || col <0 || row>=grid.length || col >=grid[0].length || grid[row][col]=='0' || grid[row][col]=='*') {
    //         return;
    //     }

    //     grid[row][col]='*';    
    //     dfs(row+1, col, grid);
    //     dfs(row-1, col, grid);
    //     dfs(row, col+1, grid);
    //     dfs(row, col-1, grid);
    // }

    private void bfs(int row, int col, char[][] grid) {
    
        Queue<int[]> queue = new LinkedList<>();
        queue.add(new int[]{row, col});
        grid[row][col]='0';

        while(!queue.isEmpty()) {
           int[] node = queue.poll();
           row=node[0];
           col=node[1];
           int[][] directions = {{1,0},{-1,0},{0,1},{0,-1}};

           for(int i=0;i<directions.length;i++) {
            if( row+directions[i][0] >= grid.length || col+directions[i][1]>=grid[0].length
             || row+directions[i][0]<0 || col+directions[i][1]<0 || grid[directions[i][0]+row][directions[i][1]+col]=='0'){
                continue;
             }
             queue.add(new int[]{directions[i][0]+row, directions[i][1]+col});
             grid[directions[i][0]+row][directions[i][1]+col]='0';
           }
        }
    }
}
