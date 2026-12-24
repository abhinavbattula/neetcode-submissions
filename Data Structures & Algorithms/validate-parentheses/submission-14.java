class Solution {
    public boolean isValid(String s) {
    if (s.length() % 2 != 0) {
        return false;
    }

    Map<Character, Character> map = new HashMap<>();
    map.put('}', '{');
    map.put(']', '[');
    map.put(')', '(');

    Stack<Character> stk = new Stack<>();
    char[] inputArray = s.toCharArray();

    for (int i = 0; i < inputArray.length; i++) {
        if (!map.containsKey(inputArray[i])) {
            // Opening bracket - push to stack
            stk.push(inputArray[i]);
        } else {
            // Closing bracket - check if matches top of stack
            if (stk.isEmpty() || stk.pop() != map.get(inputArray[i])) {
                return false;
            }
        }
    }

    return stk.isEmpty();
}
}
