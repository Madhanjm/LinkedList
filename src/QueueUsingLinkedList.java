public class QueueUsingLinkedList <T>{
    private Node<T> front;
    private Node<T> rare;
    private int size=0;

    public void enqueue(T data){
        Node<T> newNode = new Node<>(data);

        if(rare == null){
            front=rare=newNode;
            size++;
            return;
        }
        rare.next=newNode;
        rare=newNode;
        size++;
    }

    public T dequeue(){
        if(isEmpty()){
            System.out.print("Queue is Empty");
            return null;
        }

        T removedQueue=front.data;
        front=front.next;
        size--;

        if(front==null){
            rare=null;
        }

     return removedQueue;
    }

    public boolean isEmpty(){
        return front==null;
    }

    public T peek(){
        if(front == null){
            System.out.print("Queue is Empty");
        }
     return front.data;
    }

    public int size(){
        return size;
    }

    public void display(){
        Node<T> temp = front;
        while(temp != null){
            System.out.print(temp.data+" -> ");
            temp=temp.next;
        }
        System.out.print("null");
    }
}
