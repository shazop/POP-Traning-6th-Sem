import java.util.*;

class Main {
    public static void main(String[] args) {
    Stack<Character> stack = new Stack<>();
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    for(int i=0;i<n;i++){
        String ch = sc.next();
        if(ch.equals("TYPE")){
            char c=sc.next().charAt(0);
            stack.push(c);
        }
        else{
            stack.pop();
        }
        
    }
    for(int i=0;i<stack.size();i++){
        System.out.print(stack.get(i));
    }
    
    
    }
}
