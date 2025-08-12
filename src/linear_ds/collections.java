package linear_ds;

import java.util.LinkedList;
import java.util.Iterator;

public class collections {

    public static void main(String[] args) {
        // Create LinkedList
        LinkedList<Integer> li = new LinkedList<>();

        // Add elements
        for (int i = 0; i < 10; i++) {
            li.add(i);
        }

        // Print entire list
        System.out.println("LinkedList: " + li);

        // Using Iterator
        Iterator<Integer> j = li.iterator();
        System.out.println("\nUsing Iterator:");
        while (j.hasNext()) {
            System.out.println(j.next());
        }

        // Using enhanced for loop
        System.out.println("\nUsing Enhanced For Loop:");
        for (Integer i : li) {
            System.out.println(i);
        }
    }
}
