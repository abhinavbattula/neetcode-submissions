class Solution {
    public boolean exist(char[][] board, String word) {

        StringBuilder s = new StringBuilder("");
        for(int i=0; i<board.length; i++){
            for(int j=0; j<board[i].length; j++){
                if(helper(i,j,board,word, s)){
                    return true;
                }
            }
        }

    return false;
    }

    private boolean helper(int row, int col, char[][]board, String word, StringBuilder str){
        if(row<0 || row>= board.length || col<0 || col >= board[row].length || board[row][col]=='*') {
            return false;
        }

        

        char temp = board[row][col];
        str.append(temp);

        if(word.equals(str.toString())){
            return true;
        }

        board[row][col]= '*';

        if(helper(row+1,col,board,word, str) || 
           helper(row-1,col,board,word, str) ||
           helper(row,col+1,board,word, str) ||
           helper(row,col-1,board,word, str) ) {
            return true;
        }
        board[row][col] = temp;
        str.deleteCharAt(str.length()-1);
    return false;
    }
}
