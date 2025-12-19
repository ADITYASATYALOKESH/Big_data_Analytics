import java.util.HashSet;
import java.util.Set;
public class JavaSets{
    public static void main(String[] args)
    {
        Set<Integer> set=new HashSet<>();
        set.add(10);
        set.add(20);
        set.add(30);
        System.out.println("Set after adding elements:"+set);
        set.remove(10);
        System.out.println("After removing 10:"+set);
        System.out.println("Contains 20?"+set.contains(20));
        System.out.println("Size of set:"+set.size());
        System.out.print("Set elements:");
        for(int x:set){
            System.out.print(x+"\n");
        }
        set.clear();
        System.out.println("\n After clear:"+set);
    }
}