class Solution {
    public boolean isValidSudoku(char[][] board) {

        Map<Integer,Set<Character>> row = new HashMap<>();
        Map<Integer, Set<Character>> col = new HashMap<>();
        Map<String, Set<Character>> square = new HashMap();

        for(int r =0; r<board.length; r++){
            for(int c=0; c<board[r].length; c++){

                String sqrString= r/3 + "." +c/3;
                if(row.get(r) == null){
                    row.put(r, new HashSet<Character>());
                }
                if(col.get(c)==null){
                    col.put(c, new HashSet<Character>());
                }
                if(square.get(sqrString) == null){
                    square.put(sqrString, new HashSet());
                }

                if(board[r][c] == '.') {
                    continue;
                }
                if(row.get(r).contains(board[r][c]) ||
                    col.get(c).contains(board[r][c]) ||
                    square.get(sqrString).contains(board[r][c])){
                        return false;
                    }

                row.get(r).add(board[r][c]);
                col.get(c).add(board[r][c]);
                square.get(sqrString).add(board[r][c]);    
            }
        }

        return true; 
    }
}
