package interviewQuestions;
import java.util.LinkedHashSet;
import java.util.LinkedHashMap;

public class OccuranceofChar {
    public static void main(String[] args) {

        // Step 1: LinkedHashSet
        LinkedHashSet<String> fruits = new LinkedHashSet<>();
        fruits.add("Banana");
        fruits.add("Apple");
        fruits.add("Mango");
        fruits.add("Apple"); // Duplicate [Banana, Apple, Mango]

        System.out.println("LinkedHashSet (Fruits):");
        System.out.println(fruits); // Should maintain insertion order, no duplicates

        // Step 2: LinkedHashMap
        LinkedHashMap<Integer, String> students = new LinkedHashMap<>();
        students.put(101, "Hariprasad");
        students.put(102, "Vishala");
        students.put(103, "Srikanth");
        students.put(101, "Hephzibah"); // Duplicate key, should update value

        System.out.println("\nLinkedHashMap (Students):");
        for (Integer key : students.keySet()) {
            System.out.println("Roll No: " + key + ", Name: " + students.get(key));
        }
    }
}
