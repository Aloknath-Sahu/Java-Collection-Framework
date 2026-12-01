import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class iiterator {
    public static void main(String[] args) {
        List<String> names = new ArrayList<>();
        names.add("Aaryan");
        names.add("Alok");
        
        Iterator<String> iterator = names.iterator();
        while(iterator.hasNext()){
            String name = iterator.next();
            System.out.println(name);
        }
    }
}
