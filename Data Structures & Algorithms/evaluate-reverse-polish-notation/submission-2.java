class Solution {
    public int evalRPN(String[] tokens) {

        Stack<Integer> st = new Stack<>();
        for( String c : tokens) {

            if(c.equals( "+")) {
                Integer a = st.pop();
                Integer b = st.pop();
                st.push(a + b); //order doesn't matter for addition 
            }
            else if ( c.equals("-")) {
                Integer a = st.pop();
                Integer b = st.pop();
                st.push(b - a); // order matters  because if we push 4,5 to stack and did 
                // st.pop() - st.pop() it will be 5-4 not 4-5 
            }
            else if ( c.equals("*")) {
                Integer a = st.pop();
                Integer b = st.pop();
                st.push(a * b); //order doesn't matter for addition 
            }
            else if (c.equals("/")) {
                Integer a = st.pop();
                Integer b = st.pop();
                st.push(b / a); // order matters  because if we push 4,5 to stack and did 
                // st.pop() - st.pop() it will be 5/4 not 4/5 
            }
            else {
                st.push(Integer.parseInt(c));
            }


        }

        return st.pop();
        
    }
}
