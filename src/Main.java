//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        QueueUsingLinkedList<Integer> intList=new QueueUsingLinkedList<>();

        intList.enqueue(1);
        intList.enqueue(2);
        intList.enqueue(3);
        intList.enqueue(4);
        intList.display();

        System.out.println();
        intList.dequeue();
        intList.display();

        System.out.println();
        System.out.println("Peak Element "+intList.peek());
        System.out.println("Size of Dequeue "+intList.size());
    }
}