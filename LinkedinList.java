import java.util.*;

class Node{
    int data;
    Node next;
    Node(int data){
        this.data=data;
        this.next = null;
    }
}

class Singly{
    Node head,tail;
    Singly(){
        head=null;
        tail=null;
    }


void create(int num){
    Node newNode = new Node(num);
    if(head==null){
        head = newNode;
        tail = newNode;
    }
    else{
        tail.next = newNode;
        tail = newNode;
    }
}
    void display(){
        Node temp=head;
        while(temp!=null){
            System.out.print(temp.data+" "+temp.next);
            temp = temp.next;
        }
    }
}

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Singly sll = new Singly();
        int n = sc.nextInt();

        for(int i=0;i<n;i++){
            int num = sc.nextInt();
            sll.create(num);
        }
        sll.display();
    }
}
