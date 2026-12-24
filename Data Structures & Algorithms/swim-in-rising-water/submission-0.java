class Solution {
    public int swimInWater(int[][] grid) {

        Queue<int[]> queue = new PriorityQueue<>((a,b)->a[0]-b[0]);
        boolean[][]visited = new boolean [grid.length][grid[0].length];
        
        queue.add(new int[]{grid[0][0],0,0});

        while(!queue.isEmpty()){
            int[] node = queue.poll();
            int n1 = node[0];
            int row = node[1];
            int col= node[2];
            if(row==grid.length-1 && col==grid[0].length-1){
                return n1;
            }
            if(visited[row][col]==true){
                continue;
            }
            visited[row][col]=true;
            int[][] directions = {{0,1},{0,-1},{1,0},{-1,0}};
            for(int[] dir : directions){
                int r=row+dir[0];
                int c= col+dir[1];
                if(r<0 || c<0 || r>=grid.length ||c>=grid[0].length || visited[r][c]==true){
                    continue;
                }
                queue.add(new int[]{Math.max(n1,grid[r][c]),r,c});
            }
        }

        return -1;
    }
}
