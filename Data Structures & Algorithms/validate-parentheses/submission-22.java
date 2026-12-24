class Solution {
    public boolean isValid(String s) {
        if(s.length()%2 !=0){
            return false;
        }
        Map<Character, Character> map = new HashMap<>();
        map.put(']','[');
        map.put('}','{');
        map.put(')','(');
        Stack<Character> stk = new Stack<>();
        int l=0;
        while(l<s.length()){
            if(!map.containsKey(s.charAt(l))){
                stk.push(s.charAt(l));
            }
            else if(stk.isEmpty() || stk.pop()!= map.get(s.charAt(l))){
                    return false;
                } 
                l++;
            }
            
            return stk.isEmpty();
        }    
    
}
