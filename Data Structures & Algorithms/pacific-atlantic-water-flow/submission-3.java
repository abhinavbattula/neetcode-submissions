class Solution {
    public List<List<Integer>> pacificAtlantic(int[][] heights) {

        boolean[][] pacific = new boolean[heights.length][heights[0].length];
        boolean[][] atlantic = new boolean[heights.length][heights[0].length];
        List<List<Integer>> res = new ArrayList<>();
        
        for(int col=0; col<heights[0].length; col++){
            dfs(0, col, pacific, heights[0][col], heights);
            dfs(heights.length-1, col, atlantic, heights[heights.length-1][col], heights);
        }

        for(int row=0; row<heights.length; row++){
            dfs(row, 0, pacific, heights[row][0], heights);
            dfs(row, heights[0].length-1, atlantic, heights[row][heights[0].length-1], heights);
        }

        for(int i=0; i<heights.length; i++){
            for(int j=0; j<heights[0].length; j++){
                if(pacific[i][j] && atlantic[i][j]){
                    List<Integer> list = new ArrayList();
                    list.add(i);
                    list.add(j);
                    res.add(list);
                }
            }
        }

        return res;
    }

    private void dfs(int row, int col, boolean[][] visited, int previousHeight, int[][]heights){

        if(row<0|| col<0|| row>=heights.length || col>=heights[0].length || visited[row][col]==true 
            ||   heights[row][col]< previousHeight  ){
            return;
        }
        visited[row][col]=true;

        dfs(row+1, col, visited, heights[row][col], heights);
        dfs(row-1, col, visited, heights[row][col],  heights);
        dfs(row, col+1, visited, heights[row][col],  heights);
        dfs(row, col-1, visited, heights[row][col],  heights);
    }
}
