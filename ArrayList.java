// import java.util.ArrayList;
import java.util.List;

public class ArrayList {
    public static void main(String[] args) {
        List<String> names = new java.util.ArrayList<>();
        names.add("Aaryan");
        names.add("Alok");
        names.add("Alok");
        System.out.println(names);
        System.out.println("First: " + names.get(0));
        System.out.println("Size: " + names.size());

        names.set(2,"Ravi");
        names.remove("Alok");
        System.out.println(names);
        System.out.println("Has Aaryan? " + names.contains("Aaryan"));
    }
}
