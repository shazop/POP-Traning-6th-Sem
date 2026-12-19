class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> stack = new Stack<>();
        for(String str:tokens){
            if("+".equals(str)){
                stack.push(stack.pop()+stack.pop());
            }
            else if("-".equals(str)){
                int b = stack.pop();
                int a = stack.pop();
                stack.push(a-b);
            }
            else if("*".equals(str)){
                stack.push(stack.pop()*stack.pop());
        }
        else if("%".equals(str)){
            stack.push(stack.pop()%stack.pop());
        }
        else if("/".equals(str)){
                int b = stack.pop();
                int a = stack.pop();
                stack.push(a/b);
        }
        else{
            stack.push(Integer.parseInt(str));
        }
       
    }
     return stack.pop();
}
}