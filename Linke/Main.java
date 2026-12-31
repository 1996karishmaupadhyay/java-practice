// package Linke;

// public class Main {
//     public static void main(String[] args) {
//         Node first=new Node(10);
//         Node second=new Node(20);
//         Node third=new Node(30);

//         first.next=second;
//         second.next=third;

//         Node curr=first;
//         while (curr!=null) {
//             System.out.println("data" + curr.data );
//              System.out.println("node address" + curr );
//             curr=curr.next;
//         }
// System.out.println(" ");
//     }
// }

// class Node {
//     int data;
//     Node next;

//     Node(int data){
//         this.data=data;
//         this.next=null;
//     }
// }


package Linke;

public class Main {

    public static void main(String[] args) {
        LinkedList list=new LinkedList();
        list.add(10);
        list.add(15);
        System.out.println(list.size);
        list.display();
        
    }
}

class Node{
    int data;
    Node next;
    Node(int data){
        this.data=data;
        this.next=null;
    }
}

class LinkedList{
    Node head;
    Node tail;
    int size;

    void add(int data){
        Node node=new Node(data);

        if(head==null){
            head=node;
            tail=node;
        }else{
            tail.next=node;
            tail=node;
        }
        size++;
    }

    void display(){
        Node temp=head;
        while (temp!=null) {
            System.out.println(temp.data);
            temp=temp.next;
        }
    }
}