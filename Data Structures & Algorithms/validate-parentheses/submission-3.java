class Solution {
    public boolean isValid(String s) {
        
        if (s.length()%2 !=0){
            return false;
        }

        Stack<Character> st = new Stack<Character>();
        Map<Character,Character> map = new HashMap<>();

        map.put('}','{');
        map.put(')','(');
        map.put(']','[');

        for(Character c : s.toCharArray()){

            if(!map.containsKey(c)) {
                st.push(c);
            }
            else if(!st.isEmpty() && st.peek() == map.get(c)){
                st.pop();
            }
            else {
                return false;
            }

        }

        return st.isEmpty();
    }
}
