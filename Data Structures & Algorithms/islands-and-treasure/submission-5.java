class Solution {
    public void islandsAndTreasure(int[][] grid) {

        for(int i=0; i<grid.length; i++){
            for(int j=0; j<grid[0].length; j++){
                bfs(i,j,grid);
            }
        }
    }
        
        private void bfs(int r, int c, int[][]grid){
            if(grid[r][c]==0 || grid[r][c]==-1){
                return;
            }

            Queue<int[]> queue = new LinkedList<>();
            int[][] visited = new int[grid.length][grid[0].length];
            int distance = 0;
            queue.add(new int[]{r,c});
            while(!queue.isEmpty()) {
                int length = queue.size();
                int index = 0;
                while(index<length) {
                    int[] node = queue.poll();
                    int row = node[0];
                    int col = node[1];
                    visited[row][col]=1;
                    if(grid[row][col] ==0){
                        grid[r][c]=distance;
                        return;
                    }
                    int[][] directions = {{1,0},{0,1},{-1,0},{0,-1}};
                    for(int[] i : directions){
                        int r1 = row+i[0];
                        int c1 = col+i[1];
                        if(r1<0 || c1<0 || r1>=grid.length || c1>=grid[0].length || grid[r1][c1]==-1 || visited[r1][c1]==1){
                            continue;
                        } else{
                            queue.add(new int[]{r1,c1});
                        }

                    }
                    index++;
                }
                distance++;
            }
        }
    }

