
import java.util.*;

public class collections {
    public static void main(String[] args) {

        ArrayList<String> names = new ArrayList<>();
        names.add("Rahul");
        names.add("Priya");
        names.add("Rahul");
        System.out.println("ArrayList: " + names);

        LinkedList<String> queue = new LinkedList<>();
        queue.add("A");
        queue.add("B");
        queue.addFirst("Start");
        queue.removeLast();
        System.out.println("LinkedList: " + queue);

        HashSet<Integer> numbers = new HashSet<>();
        numbers.add(10);
        numbers.add(20);
        numbers.add(10);
        System.out.println("HashSet: " + numbers);

        LinkedHashSet<String> cities = new LinkedHashSet<>();
        cities.add("Hyderabad");
        cities.add("Chennai");
        cities.add("Delhi");
        System.out.println("LinkedHashSet: " + cities);

        TreeSet<Integer> marks = new TreeSet<>();
        marks.add(80);
        marks.add(95);
        marks.add(70);
        System.out.println("TreeSet: " + marks);
        System.out.println("Highest: " + marks.last());
        System.out.println("Lowest: " + marks.first());

        HashMap<Integer, String> students = new HashMap<>();
        students.put(101, "Rahul");
        students.put(102, "Priya");
        students.put(103, "Arun");
        System.out.println("HashMap: " + students);
        System.out.println("Student: " + students.get(101));

        LinkedHashMap<Integer, String> products =
                new LinkedHashMap<>();
        products.put(1, "Laptop");
        products.put(2, "Mobile");
        products.put(3, "Tablet");
        System.out.println("LinkedHashMap: " + products);

        TreeMap<Integer, String> employees = new TreeMap<>();
        employees.put(103, "John");
        employees.put(101, "David");
        employees.put(102, "Sam");
        System.out.println("TreeMap: " + employees);
        System.out.println("First Key: " + employees.firstKey());
        System.out.println("Last Key: " + employees.lastKey());
    }
}
