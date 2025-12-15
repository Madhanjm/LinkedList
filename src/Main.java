//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        GenricLinkedList<Integer> intList=new GenricLinkedList();
        intList.insertAtRare(1);
        intList.insertAtRare(2);
        intList.insertAtRare(3);
        intList.display();
        System.out.println();
        System.out.println("Size"+intList.size());

        intList.deleteByValue(2);
        intList.display();
        System.out.println();

        intList.insertAtFront(0);
        intList.display();

        System.out.println();
        System.out.println("Size"+intList.size());

        intList.deleteAtFront();
        intList.display();

        System.out.println();
        System.out.println("Size"+intList.size());
        intList.deleteAtRare();
        intList.display();

        System.out.println();
        System.out.println("Size"+intList.size());

        System.out.println(intList.isEmpty());

        intList.insertAtParticluarPosition(5,2);
        intList.display();

        System.out.println();
        intList.insertAtParticluarPosition(0,1);
        intList.display();

        System.out.println();
        intList.deleteAtParticluarPosition(0,1);
        intList.display();
        System.out.println();
        System.out.println("Size"+intList.size());
    }
}