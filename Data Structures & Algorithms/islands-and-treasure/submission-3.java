// class Solution {
//     public void islandsAndTreasure(int[][] grid) {
        

//         for(int i=0; i<grid.length; i++) {
//             for(int j=0; j<grid[0].length; j++){
//                 if(grid[i][j]==0 || grid[i][j]==-1){
//                     continue;
//                 } else {
//                     grid[i][j]=dfs(i,j,grid);
//                 }
//             }
//         }

//     }

//     private int dfs(int row, int col, int[][] grid) {
         
//         Queue<int[]> q = new LinkedList<>();
//         int[][]visited = new int[grid.length][grid[row].length];
//         q.add(new int[]{row,col});

//         int res=0;
//         while(!q.isEmpty()) {
//             int length = q.size();
//             int i=0;
//             while(i<length) {
//                 int[] node = q.poll();
//                 int r = node[0];
//                 int c = node[1]; 
//                 visited[r][c]=1;

//                 if(grid[r][c] == 0){
//                     return res;
//                 }
//                 int[][] directions = new int[][]{{1,0},{-1,0},{0,1},{0,-1}};
//                 for(int[] dir : directions){
//                     int curRow = r+dir[0];
//                     int curCol = c+dir[1];
//                     if(curRow<0 || curCol<0 || curRow>= grid.length ||
//                      curCol>=grid[0].length || grid[curRow][curCol]== -1 || visited[curRow][curCol]==1) {
//                      continue;
//                     }

//                     q.add(new int[]{curRow,curCol});
//                     visited[curRow][curCol]=1;
//                 }
//                 i++;
//             }
//         res++;

//         }
//         return res;
//     }
// }
public class Solution {
    public void islandsAndTreasure(int[][] grid) {
        Queue<int[]> q = new LinkedList<>();
        int m = grid.length;
        int n = grid[0].length;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 0) {
                    q.add(new int[] { i, j });
                }
            }
        }
        if (q.size() == 0) return;

        int[][] dirs = { { -1, 0 }, { 0, -1 },
                         { 1, 0 }, { 0, 1 } };
        while (!q.isEmpty()) {
            int[] node = q.poll();
            int row = node[0];
            int col = node[1];
            for (int[] dir : dirs) {
                int r = row + dir[0];
                int c = col + dir[1];
                if (r >= m || c >= n || r < 0 ||
                    c < 0 || grid[r][c] != Integer.MAX_VALUE) {
                    continue;
                }
                q.add(new int[] { r, c });

                grid[r][c] = grid[row][col] + 1;
            }
        }
    }
}