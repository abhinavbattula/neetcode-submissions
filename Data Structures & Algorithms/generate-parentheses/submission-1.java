class Solution {
    public List<String> generateParenthesis(int n) {

        List<String> result = new ArrayList();
        StringBuilder st = new StringBuilder();

        generateParanthesis(0,0,result,st,n);
    

        return result;
    }

    private void generateParanthesis( int open, int closed, List<String> result, StringBuilder st, int n ) {
       
        if(open==n && closed == n ){
            result.add(st.toString());
            return;
        }

        if(open<n){
           
             st.append('(');
             generateParanthesis(open+1, closed, result, st, n);
             st.deleteCharAt(st.length() - 1);
        }

       if(closed<open) {
           
            st.append(')');
            generateParanthesis(open, closed+1, result, st, n);
            st.deleteCharAt(st.length() - 1);
        }



    }
}
