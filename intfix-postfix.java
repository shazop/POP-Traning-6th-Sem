import java.util.*;

class Main {
    static char[] stack = new char[20];
    static int top=-1;
    static String post = "";
    static void push(char ch){
        stack[++top]=ch;
    }
    static char pop(){
        return stack[top--];
    }
    static char peek(){
        return stack[top];
    }
    static boolean isEmpty(){
        return top==-1;
    }
    static int precedence(char ch){
        if(ch=='*' || ch=='/' ){
            return 2;
        }
        else if(ch=='+' || ch=='-'){
            return 1;
        }
        else{
            return 0;
        }
    }
    
    static void intopost(String in){
        for(int i=0;i<in.length();i++){
            char ch=in.charAt(i);
            if(Character.isLetterOrDigit(ch)){
                post+=ch;
            }
            else if(ch=='('){
                push(ch);
            }
            else if(ch==')'){
            while(!isEmpty() && peek()!='('){
                post+=pop();
            }
            pop();
            }
            else if(ch=='+' || ch=='-' || ch=='*' || ch=='/'){
                while(!isEmpty() && precedence(peek()) >= precedence(ch)){
                post+=pop();
                }
                push(ch);
            }
        }
        while(!isEmpty()){
            post+=pop();
        }
        System.out.println(post);
        
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String in = sc.next();
        intopost(in);
    }
}
