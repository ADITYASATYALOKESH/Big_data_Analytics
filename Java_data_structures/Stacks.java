import java.util.Stack;
public class Stacks{
    public static void main(String[] args)
    {
        Stack<Integer> stack=new Stack<Integer>();
        stack.push(10);
        stack.push(20);
        stack.push(30);
        System.out.println("Top Element: "+stack.peek());
        //Remove Elements
        System.out.println("popped Element: "+stack.pop());
        System.out.println("Popping Element: "+stack.pop());
        System.out.println("Is Empty:"+stack.isEmpty());
        
    }
}