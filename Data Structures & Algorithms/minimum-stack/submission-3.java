class MinStack {
    private Deque<Integer> stack;
    private Deque<Integer> miniStack;

    public MinStack() {
        stack = new ArrayDeque<>();
        miniStack = new ArrayDeque<>();
    }
    
    public void push(int val) {
        stack.push(val);
        if(miniStack.isEmpty() || val <= miniStack.peek()){
            miniStack.push(val);
        }

        
    }
    
    public void pop() {
        if(stack.isEmpty()){
            return;
        }
        int top = stack.pop();
        if(top == miniStack.peek()){
            miniStack.pop();
        }
        
    }
    
    public int top() {
        return stack.peek();
        
    }
    
    public int getMin() {
        return miniStack.peek();
        
    }
}
