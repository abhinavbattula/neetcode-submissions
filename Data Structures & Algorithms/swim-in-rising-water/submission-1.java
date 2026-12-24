class Solution {
    public int swimInWater(int[][] grid) {
        
        PriorityQueue<int[]> pq = new PriorityQueue<>((a,b)->a[0]-b[0]);
        int[][] visited = new int[grid.length][grid[0].length];
        int level=0;

        pq.add(new int[]{0,0,0});
        while(!pq.isEmpty()){
            int[] node =pq.poll();
            int row=node[1];
            int col=node[2];
            if(visited[row][col]==1){
                continue;
            }
            level=Math.max(level,grid[row][col]);
            if(row==grid.length-1 && col==grid[0].length-1){
                return level;
            }
            
            visited[row][col]=1;
            
            int[][] directions = {{1,0},{0,1},{-1,0},{0,-1}};
            for(int[] i : directions){
                int r= i[0]+row;
                int c= i[1]+col;
                if(r<0 || c<0 || r>=grid.length|| c>=grid[0].length || visited[r][c]==1){
                    continue;
                } else {
                    pq.add(new int[]{grid[r][c], r, c});
                }
            }
        }

        return 0;
        
    }
}
