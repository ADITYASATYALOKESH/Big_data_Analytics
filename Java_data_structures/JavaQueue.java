import java.util.LinkedList;
import java.util.Queue;
public class JavaQueue{
    public static void main(String[] args)
    {
        Queue<Integer> queue=new LinkedList<>();
        //enqueue
        queue.add(10);
        queue.add(20);
        queue.add(30);
        int removed=queue.remove();//Dequeue
        int front=queue.peek();
        boolean empty=queue.isEmpty();
        int size=queue.size();
        System.out.println(queue+"\nRemoved:"+removed+"\nFront:"+front+"\nstatus of Queue:"+empty+"\nsize:"+size);

    }
}