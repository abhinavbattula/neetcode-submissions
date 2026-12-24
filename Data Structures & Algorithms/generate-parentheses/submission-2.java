class Solution {
    public List<String> generateParenthesis(int n) {

        List<String> res = new ArrayList();

        generate(res, new StringBuilder(), 0, 0, n);

        return res;
        
    }

    private void generate( List<String> res, StringBuilder paran, int open, int closed ,int n ) {

        if(open ==n && closed ==n){
            res.add(paran.toString());
            return;
        }
        if(open<n){
        paran.append('(');
        generate(res, paran,open+1, closed, n);
        paran.deleteCharAt(paran.length()-1);
        } 
        if(closed<open) {
            paran.append(')');
            generate(res, paran,open, closed+1, n);
            paran.deleteCharAt(paran.length()-1);
        }
        
    }
}
