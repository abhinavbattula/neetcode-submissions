class Solution {
    public boolean isValidSudoku(char[][] board) {
        
        Map<Integer, Set<Character>> rowMap = new HashMap<>();
        Map<Integer, Set<Character>> colMap = new HashMap<>();
        Map<String, Set<Character>> gridMap = new HashMap<>();

        for(int i=0; i<board.length; i++){
            for(int j=0; j<board[i].length; j++){
                if(board[i][j]=='.'){
                    continue;
                }
               if(!rowMap.containsKey(i)){
                    rowMap.put(i, new HashSet<Character>());
               }
               if(!colMap.containsKey(j)){
                    colMap.put(j, new HashSet<Character>());
               }
               if(!gridMap.containsKey(i/3+","+j/3)){
                    gridMap.put(i/3+","+j/3, new HashSet<Character>());
               }

               if(rowMap.get(i).contains(board[i][j]) ||
                    colMap.get(j).contains(board[i][j]) ||
                        gridMap.get(i/3+","+j/3).contains(board[i][j])){
                            return false;
                }
                rowMap.get(i).add(board[i][j]);
                colMap.get(j).add(board[i][j]);
                gridMap.get(i/3+","+j/3).add(board[i][j]);
            }
        }

        return true;
 
    }
}
