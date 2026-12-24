class Solution {
    public boolean checkValidString(String s) {

        // return dfs(s,0,0,0);

        int leftMin=0;
        int leftMax=0;
        for(int i=0; i<s.length();i++){
            if(s.charAt(i)=='('){
                leftMin++;
                leftMax++;
            } else if(s.charAt(i)==')'){
                leftMin--;
                leftMax--;
            } else{ // if charAt(i) is *
                leftMin--;
                leftMax++;
            }

            if(leftMax<0){ // this means we have more ')' than '('
                return false;
            } 
            if(leftMin<0){ // this means we need to reset the left count--> ex:string = '****' or '**))' 
                leftMin=0;
            }
        }
        return leftMin==0; //at the end after all the add & sudtract if the string is valid leftMin becomes 0
    }

    // private boolean dfs(String s, int index, int left, int right){
    //     if(index==s.length()){
    //         return left==right;
    //     }

    //     if(right>left){
    //         return false;
    //     }
    
    //     if(s.charAt(index)=='('){
    //         left++;
    //         index++;
    //         return dfs(s,index,left,right);
    //     } else if(s.charAt(index)==')'){
    //         right++;
    //         index++;
    //         return dfs(s,index,left,right);
    //     } else {
    //         return dfs(s,index+1,left+1,right) || dfs(s,index+1,left,right+1) || dfs(s,index+1,left,right);
    //     }

    // }
}
