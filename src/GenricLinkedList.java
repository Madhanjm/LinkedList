public class GenricLinkedList<T> {

    private Node<T> head;
    private int size=0;

    public void insertAtFront(T data){
        Node<T> newNode=new Node<>(data);
        newNode.next=head;
        head=newNode;
        size++;
    }

    public void insertAtRare(T data){
        Node<T> newNode=new Node<>(data);
        if(head == null){
            head = newNode;
            size++;
            return;
        }

        Node<T> temp=head;
        if(temp.next!=null){
            temp=temp.next;
        }
        temp.next=newNode;
        size++;
    }

    public void deleteByValue(T data) {
        if (data == null) return;

        if (head.data.equals(data)) {
            head = head.next;
            size--;
            return;
        }

        Node<T> temp = head;
        if (temp.next != null && !temp.next.data.equals(data)) {
            temp = temp.next;
        }

        if (temp != null) {
            temp.next = temp.next.next;
            size--;
        }
    }

    public void deleteAtFront(){

        if(head ==null) return;
        head=head.next;
        size--;
        }

    public void deleteAtRare(){
        if(head == null) return;

        if(head.next==null){
            head=null;
            size--;
            return;
        }
        Node<T> temp=head;
        while(temp.next.next!=null)
        {
            temp=temp.next;
        }
            temp.next=null;
            size--;
    }

    public boolean isEmpty(){
        return head==null;
    }

    public void insertAtParticluarPosition(T data,int position){
        if(position < 1 || position > size+1){
            System.out.print("Invalid Position");
            return;
        }
        if(position==1){
            insertAtFront(data);
            return;
        }
        if(position==size+1)
        {
            insertAtRare(data);
            return;
        }

        Node<T> newNode=new Node<>(data);
        Node<T> temp = head;

        for(int i=1;i<position-1;i++){
            temp=temp.next;
        }
        newNode.next=temp.next;
        temp.next=newNode;
        size++;
    }

    public void deleteAtParticluarPosition(T data,int position){
        if(position < 1 || position > size+1){
            System.out.print("Invalid Position");
            return;
        }
        if(position==1){
            deleteAtFront();
            return;
        }

        Node<T> temp = head;

        for(int i=1;i<position-1;i++){
            temp=temp.next;
        }
        temp.next=temp.next.next;
        size--;
    }

    public int size(){
        return size;
    }

    public void display(){
        Node<T> temp =head;
        while(temp!=null){
            System.out.print(temp.data+"->");
            temp=temp.next;
        }
        System.out.print("null");
    }
}
