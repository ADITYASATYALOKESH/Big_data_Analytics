import java.util.LinkedList;
public class JavaLinkedList{
    public static void main(String[] args)
    {
        LinkedList<Integer> list=new LinkedList<>();
        //Adding Elements
        list.add(10);
        list.add(20);
        list.addFirst(5);
        list.addLast(30);
        System.out.println("List after additions: "+list);
        //Remove elements
        list.remove();
        list.removeLast();
        System.out.println("List after removaks:"+list);
        int value=list.get(0);
        System.out.println("Element at index 0:"+value);
        list.set(0,100);
        System.out.println("List after update:"+list);
        //Checking size
        System.out.println("Size of list"+list.size());
        System.err.println("Is list empty?"+list.isEmpty());
        System.out.println("Contains 20?"+list.contains(20));
        //Clear all
        list.clear();
        System.out.println("List after clear:"+list);
    }
}