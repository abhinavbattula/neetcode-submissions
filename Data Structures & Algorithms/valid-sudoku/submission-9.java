class Solution {
    public boolean isValidSudoku(char[][] board) {
        

        Map<Integer, Set<Character>> rowMap = new HashMap<>();
        Map<Integer, Set<Character>> colMap = new HashMap<>();
        Map<String, Set<Character>> gridMap = new HashMap<>();

        for(int i=0; i<board.length; i++){
            rowMap.put(i, new HashSet<Character>());
            colMap.put(i, new HashSet<Character>());
        }

        for(int i=0; i<board.length; i++){
            for(int j=0; j<board[i].length; j++){
                if(board[i][j]=='.'){
                    continue;
                }
                if(rowMap.get(i).contains(board[i][j])){
                    return false;
                } else{
                    rowMap.get(i).add(board[i][j]);
                }
            }
        }

        for(int i=0; i<board.length; i++){
            for(int j=0; j<board[i].length; j++){
                if(board[j][i]=='.'){
                    continue;
                }
                if(colMap.get(i).contains(board[j][i])){
                    return false;
                } else{
                    colMap.get(i).add(board[j][i]);
                }
            }
        }

        for(int i=0; i<board.length; i++){
            for(int j=0; j<board[i].length; j++){
                if(board[i][j]=='.'){
                    continue;
                }
                String gridNum = i/3+","+j/3;
                if(!gridMap.containsKey(gridNum)){
                    gridMap.put(gridNum, new HashSet<Character>());
                }
                if(gridMap.get(gridNum).contains(board[i][j])){
                    return false;
                } else{
                    gridMap.get(gridNum).add(board[i][j]);
                }
            }
        }

        return true;
 
    }
}
