import java.util.HashMap;
import java.util.Map;

public class Hashmap {
    public static void main(String[] args) {
        Map<Integer, String> students = new HashMap<>();

        students.put(1, "Aaryan");
        students.put(2, "ALok");
        students.put(3, "Rahul");
        students.put(3, "Ravi"); // Replace Rahul

        System.out.println(students.get(1));
        System.out.println(students.containsKey(2));
        System.out.println(students.size());

        for (Map.Entry<Integer, String> entry : students.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
    }
}
