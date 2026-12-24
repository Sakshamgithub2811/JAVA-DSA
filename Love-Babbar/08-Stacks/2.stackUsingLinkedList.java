class stackUsingLinkedList{

    static class Node{
        int data;
        Node next;

        Node(int data){
            this.data = data;
            this.next = null;

        }
    }
    private Node top;
    private int size;

    stackUsingLinkedList(){
        this.top = null;
        this.size = 0;
    }
    boolean isEmpty(){ 
        return top == null;
    }

    void push (int data){
        Node newNode = new Node(data);
        newNode.next = top;
        top = newNode;
        size++;
    }

    int pop(){
        if(isEmpty()){
            System.out.println("Stack Underflow!");
            return -1;
        }
        int val = top.data;
        top = top.next;
        size--;
        return val;
    }

    int peek(){
        if(isEmpty()){
            System.out.println("Stack Empty");
            return -1;
        }
        return top.data;
    }

    int size(){
        return size;
    }

    void display(){
        if(isEmpty()){
            System.out.println("Stack is Empty");
            return;
        }

        Node curr = top;
        while(curr!= null){
            System.out.println(curr.data+"-->");
            curr = curr.next;
        }
        System.out.println("null");
    }
    public static void main(String[] args) {
        stackUsingLinkedList st = new stackUsingLinkedList();
        st.push(10);
        st.push(20);
        st.push(30);
        st.display();
        System.out.println("Peek: " + st.peek());
        System.out.println("Pop: " + st.pop());
        st.display();
        System.out.println("Size: " + st.size());
    }
}
