public class StackImplemenation<T>{
    private Node<T> top;

    public void push(T data){
        Node<T> newNode = new Node<>(data);
        newNode.next=top;
        top=newNode;
    }

    public T pop(){
        if(isEmpty()){
            System.out.print("Stack Is Empty");
            return null;
        }
        T popedData=top.data;
        top=top.next;
        return  popedData;
    }

    public T peek(){
        if(isEmpty()){
            System.out.print("Stack Is Empty");
            return null;
        }
        return top.data;
    }


    public boolean isEmpty(){
        return top==null;
    }

    public void display(){
        Node<T> temp=top;
        while (temp!=null){
            System.out.println(temp.data);
            temp=temp.next;
        }
    }
}
