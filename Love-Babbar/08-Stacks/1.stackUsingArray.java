//1. isEmpty() & isFull()
// 2. push(int data)
// 3. pop()
// 4.peek()
// 5.size() & display()
// 6.main() test

class stackUsingArray{
    private int[] arr;
    private int top;
    private int capacity;

    stackUsingArray(int size){
        this.capacity = size;
        this.arr  = new int[capacity];
        this.top = -1;
    }

    boolean isEmpty(){
        return top == -1;
    }
    boolean isFull(){
       return top == capacity-1;
    }

    void push(int data){
        if(isFull()){
        System.out.println("Stack Overflow!");
        return;
        }
        else{
            top++;
            arr[top] = data;
        }
    } 
    int pop(){
        if(isEmpty()){
            System.out.println("Stack underflow");
            return -1;
        }else{
             int val = arr[top];
            top--;
            return val;
        }
    }
    int peek(){
        if(isEmpty()){
            System.out.println("stack empty");
            return -1;
        }else{
            return arr[top];
        }
    }
    int size(){
        return top+1;
    }
    void display(){
        if(isEmpty()){
            System.out.println("Stack is Empty");
            return -1;
        }
        for(int i= top;i>=0;i--){
            println(arr[i]);
        }
    }
     
    
} 