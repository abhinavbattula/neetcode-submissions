class Solution {
    public boolean checkValidString(String s) {

        return dfs(s,0,0,0);
        
    }

    private boolean dfs(String s, int index, int left, int right){
        if(index==s.length()){
            return left==right;
        }

        if(right>left){
            return false;
        }
    
        if(s.charAt(index)=='('){
            left++;
            index++;
            return dfs(s,index,left,right);
        } else if(s.charAt(index)==')'){
            right++;
            index++;
            return dfs(s,index,left,right);
        } else {
            return dfs(s,index+1,left+1,right) || dfs(s,index+1,left,right+1) || dfs(s,index+1,left,right);
        }

    }
}
