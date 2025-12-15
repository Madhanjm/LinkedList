//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
      StackImplemenation<Integer> stack=new StackImplemenation<>();

      stack.push(1);
      stack.push(2);
      stack.push(3);
      stack.push(4);
      stack.display();

      System.out.println();
      System.out.println("Poped Element Is "+stack.pop());

      System.out.println("Peak Element is "+stack.peek());
      System.out.println("Stack is Empty : "+stack.isEmpty());


    }
}