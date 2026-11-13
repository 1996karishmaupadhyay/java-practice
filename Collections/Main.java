package Collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("Collections");
        List<Integer> list = new ArrayList<>();
        list.add(10);
        list.add(60);
        list.add(30);
        System.out.println("List: " + list);
        Collections.sort(list);
        System.out.println("Sorted List: " + list);
        Collections.addAll(list, 22, 34);
        System.out.println("List after adding elements: " + list);
        list.remove(Integer.valueOf(60));
        System.out.println("List after removing element 60: " + list);
        if (list.contains(39)) {
            System.out.println("List contains 39");
        } else {
            System.out.println("List does not contain 39");
        }
        list.set(1, 55);
        System.out.println("List after setting index 1 to 55: " + list);
    }
}
