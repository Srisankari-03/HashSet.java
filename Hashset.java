package HashSet;
import java.util.HashSet;

public class Hashset {
    public static void main(String[] args){
        //Declare -> Integer
        HashSet<Integer> set = new HashSet<>();
        //add() - to add the element in HashSet()
        set.add(5);
        set.add(15);
        set.add(8);
        set.add(105);
        set.add(29);
        System.out.println("Original HashSet:"+set);
        set.add(15);
        System.out.println("After Adding again 15:"+set);
        // to check element contains by HashSet or not
        System.out.println("is 29 Contains?"+set.contains(29));
        //removing element 
        set.remove(105);
        System.out.println("After removing 105:"+set);
        //to iterate over HashSet
        for(int num: set){
            System.out.println(num+" ");
        }
        //Remove everything from HashSet
        set.clear();

    }
    
}
