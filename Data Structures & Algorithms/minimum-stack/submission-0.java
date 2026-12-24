class MinStack {

    Stack<Integer> stack;
    Stack<Integer> minStack;
    public MinStack() {
        stack= new Stack<>();
        minStack= new Stack<>();
    }
    
    public void push(int val) {
        if(stack.isEmpty() || minStack.isEmpty()){
            minStack.push(val);
            stack.push(val);
        } else if(val < minStack.peek()) {
            minStack.push(val);
            stack.push(val);
        } else{
            minStack.push(minStack.peek());
            stack.push(val);
        }
        
    }
    
    public void pop() {
        stack.pop();
        minStack.pop();
        
    }
    
    public int top() {
        return stack.peek();
    }
    
    public int getMin() {
        return minStack.peek();
    }
}
