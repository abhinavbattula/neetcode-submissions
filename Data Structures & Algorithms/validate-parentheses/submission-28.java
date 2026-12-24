class Solution {
    public boolean isValid(String s) {
        if(s.length()%2 !=0){
            return false;
        }
        Stack<Character> stack = new Stack<>();
        Map<Character,Character> map = new HashMap<>();
        map.put('}','{');
        map.put(']','[');
        map.put(')', '(');

        for(char c: s.toCharArray()){
            if(!map.containsKey(c)) {
                stack.push(c);
                continue;
            } 
            if(stack.isEmpty() || map.get(c)!=stack.peek()){
                return false;
            }
            stack.pop();
        }
    return stack.isEmpty();
    }
}
