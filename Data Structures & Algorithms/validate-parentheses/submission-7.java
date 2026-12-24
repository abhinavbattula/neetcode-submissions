class Solution {
    public boolean isValid(String s) {
        
        if (s.length()%2 !=0){
            return false;
        }

        Map<Character, Character> map = new HashMap<>();
        map.put('}','{');
        map.put(']','[');
        map.put(')','(');

        Stack<Character> stk = new Stack<>();
        char[] inputArray = s.toCharArray();
        int index =0;

       for(int i=0; i<inputArray.length; i++ ) {
            
            if(!map.containsKey(inputArray[i])) {
                stk.push(inputArray[i]);
            } 
            else if( !stk.isEmpty() && stk.peek() == map.get(inputArray[i])){
                 stk.pop();
            } else {
                return false;
            }
        }

        return stk.isEmpty();
        
    }
}
