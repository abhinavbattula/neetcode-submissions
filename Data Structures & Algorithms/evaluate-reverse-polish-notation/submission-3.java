class Solution {
    public int evalRPN(String[] tokens) {
        
        Stack<Integer> stk = new Stack<>();
    
        for(String c : tokens) {

            if(c.equals("+")) {
               int a = stk.pop();
               int b = stk.pop();
               stk.push(a+b);     
            } else if(c.equals("-" )) {
               int a = stk.pop();
               int b = stk.pop();
                stk.push(b-a); //order  
            } else if(c.equals("*")) {
               int a = stk.pop();
               int b = stk.pop();
               stk.push(a*b);  
            } else if(c.equals( "/")) {
               int a = stk.pop();
               int b = stk.pop();
               stk.push(b/a);  // order
            } else {
            stk.push(Integer.parseInt(c));
            }
        }

        return stk.pop();
    }
}
