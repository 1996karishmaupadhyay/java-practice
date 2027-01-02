package doubly;


public class Main {
    static class Node {
        int data;
        Node next;
        Node prev;

        Node(int data) {
            this.data = data;
            this.next = null;
            this.prev = null;
        }
    }

    private Node head;
    private Node tail;
    private int size;

    public Main() {
        this.head = null;
        this.tail = null;
        this.size = 0;
    }

    public void insertAtHead(int data) {
        if (head == null && tail == null) {
            head = new Node(data);
            tail = head;
        } else {
            Node newNode = new Node(data);
            newNode.next = head;
            head.prev = newNode;
            head = newNode;
        }
        size++;
    }

    public void insertAtTail(int data) {
        if (head == null && tail == null) {
            head = new Node(data);
            tail = head;
        } else {
            Node newNode = new Node(data);
            newNode.prev = tail;
            tail.next = newNode;
            tail = newNode;
        }
        size++;
    }


    public void insertAtPosition(int data,int position){
        if(position<0 || position>size){
            System.out.println("Invalid position");
        }
        if(position==0){
            insertAtHead(data);
        }else if(position==size){
            insertAtTail(data);
        }else{
            Node temp=head;
            for(int i=0;i<position-2;i++){
                temp=temp.next;
            }
            Node prev=temp;
            Node prevnex=temp.next;
            Node newNode=new Node(data);
            prev.next=newNode;
            newNode.prev=prev;;
            newNode.next=prevnex;
            prevnex.prev=newNode;
            size++; 
        }
    }

    public void display() {
        Node temp = head;
        while (temp != null) {  
            System.out.print(temp.data + " ");

            temp = temp.next;
        }
        System.out.println();
    }

    public void displayReverse() {
        Node temp = tail;
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.prev;
        }
        System.out.println();
    }

    public boolean search(int target){
        Node temp=head;
        if(head==null){
            System.out.println("No node avalable");
        }
        while(temp!=null){
            if(temp.data==target){
                return true;
            }else{
                temp=temp.next;
            }
          
        }
        return false;
    }

    public void deleteHead(){
        if(head==null){
            System.out.println("there is no node");
        }
        if(head==tail){
            head=null;
            tail=null;
            size--;
        }
        head=head.next;
        head.prev=null;
        size--;
    }

    public void deleteTail(){
        if(head==null){
            System.out.println("no node present ");
        }
        if(head==tail){
            head=null;
            tail=null;
            size--;
        }
        tail=tail.prev;
        tail.next=null;
        size--;
    }

    public void deletePosition(int position){
if(position<0|| position>size){
    System.out.println("invalid position");
    return;
}
if(position==1){
    deleteHead();
    return;
}
if(position==size){
    deleteTail();
    return;
}
Node curr=head;
for(int i=1;i<=position-1;i++){
    
    curr=curr.next;
}
Node prev=curr.prev;
Node currNext=curr.next;

prev.next=currNext;
curr.prev=prev;
curr.prev=null;
curr.next=null;
size--;
    }
    public static void main(String[] args) {
        Main dll = new Main();
        dll.insertAtHead(1);
        dll.insertAtHead(4);
        dll.insertAtTail(2);
        dll.insertAtPosition(3, 1);
        dll.display();
        dll.displayReverse();
        System.out.println(dll.search(8));
        // dll.deleteHead();
        // dll.deleteTail();
        dll.deletePosition(2);
        dll.display();
    }
}
