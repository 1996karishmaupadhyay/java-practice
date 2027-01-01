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

// package Linke;

// public class Main {

//     public static void main(String[] args) {
//         LinkedList list=new LinkedList();
//         list.add(10);
//         list.add(15);
//         System.out.println(list.size);
//         list.display();

//     }
// }

// class Node{
//     int data;
//     Node next;
//     Node(int data){
//         this.data=data;
//         this.next=null;
//     }
// }

// class LinkedList{
//     Node head;
//     Node tail;
//     int size;

//     void add(int data){
//         Node node=new Node(data);

//         if(head==null){
//             head=node;
//             tail=node;
//         }else{
//             tail.next=node;
//             tail=node;
//         }
//         size++;
//     }

//     void display(){
//         Node temp=head;
//         while (temp!=null) {
//             System.out.println(temp.data);
//             temp=temp.next;
//         }
//     }
// }

package Linke;

/**
 * Main
 */

class SingliLinkedList {
    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node head;
    private Node tail;
    private int size;

    public SingliLinkedList() {
        this.head = null;
        this.tail = null;
        this.size = 0;
    }

    public void insertAtHead(int data) {
        Node newNode = new Node(data);
        if (head == null && tail == null) {
            head = newNode;
            tail = newNode;
        } else {
            newNode.next = head;
            head = newNode;
        }
        size++;
    }

    public void insertAtTail(int data) {
        Node newNode = new Node(data);
        if (size == 0) {
            head = newNode;
            tail = newNode;
        } else {
            tail.next = newNode;
            newNode.next = null;
            tail = newNode;
        }
        size++;
    }

    public void insertAtAnyPosition(int position, int data) {
        System.out.println("Inserting " + data + " at position " + position);
        Node newNode = new Node(data);
        if (position < 1 || position > size + 1) {
            return;
        }
        if (position == 1) {
            insertAtHead(data);
            return;
        }
        if (position == size) {
            insertAtTail(data);
            return;
        }

        // find the previous node
        Node prevNode = head;

        for (int i = 0; i < position - 2; i++) {
            prevNode = prevNode.next;
        }

        newNode.next = prevNode.next;
        prevNode.next = newNode;
        size++;

    }

    public void printList() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " -->");
            temp = temp.next;
        }
        System.out.println("null");
    }

    public int getSize() {
        return size;
    }

    public boolean isEmpty() {
        return head == null && tail == null;
    }

    public int getHead() {
        if (head == null) {
            return -1;
        } else {
            return head.data;
        }
    }

    public int getTail() {
        if (tail == null) {
            return -1;
        } else {
            return tail.data;
        }
    }

    public void clearList() {
        head = null;
        tail = null;
        size = 0;
    }

    public boolean searchTarget(int target) {
        Node temp = head;
        while (temp != null) {
            if (temp.data == target) {
                return true;
            } else {
                temp = temp.next;
            }

        }
        return false;
    }

    public int findPosition(int target) {
        Node temp = head;
        int postion = 1;
        while (temp != null) {
            if (temp.data == target) {
                return postion;
            } else {
                temp = temp.next;
                postion++;
            }
        }
        return -1;
    }

    public void updateNode(int position, int data) {
        Node temp = head;
        if (position < 1 || position > size) {
            return;
        }
        for (int i = 1; i < position; i++) {
            temp = temp.next;
        }
        temp.data = data;
    }

    public void updateValue(int oldValue, int newValue) {
        Node temp = head;
        while (temp != null) {
            if (temp.data == oldValue) {
                temp.data = newValue;

            } else {
                temp = temp.next;
            }
        }
    }

    public void deleteHead() {
        if (head == null) {
            return;
        }
        head = head.next;
        size--;
        if (head == null) {
            tail = null;
        }
    }

    public void deleteTail() {
        if (tail == null) {
            return;
        }
        if (head == tail) {
            head = tail = null;
            size--;
        }
        Node temp = head;
        for (int i = 0; i < size - 2; i++) {
            temp = temp.next;

        }
        temp.next = null;
        tail = temp;
        size--;
    }

    public void deleteAtPosition(int position) {
        if (position < 1 || position > size) {
            return;
        }

        if (position == 1) {
            deleteHead();
            return;
        }
        if (position == size) {
            deleteTail();
            return;
        }
        // previous node
        Node prevNode = head;
        for (int i = 0; i < position - 2; i++) {
            prevNode = prevNode.next;
        }

        // current node
        Node currNode = prevNode.next;

        // forward node
        Node forwardNode = currNode.next;

        prevNode.next = forwardNode;
        size--;

    }


    public void deleteByValue(int value){
        
        if(head==null){
            return;
        }
        if(head.data==value){
            deleteHead();
            return;
        }
       Node prev=head;
       Node curr=head.next;
       while(curr!=null){
        if(curr.data==value){
            Node forward=curr.next;
            prev.next=forward;
            curr.next=null;
            if(tail==curr){
                tail=prev;
            }
            size--;
            return;
        }
        else{
            prev=curr;
            curr=curr.next;
        }
       }
    
    }
}

public class Main {

    public static void main(String[] args) {
        SingliLinkedList list = new SingliLinkedList();
        // if (list.isEmpty()) {
        // System.out.println("list is empty");
        // }
        // System.out.println("Size of the list: " + list.getSize());
        // list.insertAtHead(10);
        // list.insertAtTail(30);
        // list.insertAtAnyPosition(1, 24);
        // list.printList();
        // System.out.println("Head of the list: " + list.getHead());
        // System.out.println("Tail of the list: " + list.getTail());

        list.insertAtHead(20);
        list.insertAtTail(40);
        list.insertAtTail(20);
        list.insertAtAnyPosition(2, 25);
        list.insertAtHead(20);

        list.printList();
        list.updateValue(20, 22);
        System.out.println("search " + list.searchTarget(20));
        System.out.println("Position of 30: " + list.findPosition(30));
        list.updateNode(5, 23);
        list.printList();
        list.deleteHead();
        list.printList();
        list.deleteTail();
        list.printList();
        list.deleteAtPosition(2);
        list.printList();
        list.deleteByValue(40);
        list.printList();
        list.clearList();
        System.out.println("Size of the list after clearing: " + list.getSize());

    }
}