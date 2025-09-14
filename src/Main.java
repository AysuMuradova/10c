import java.util.HashMap;
import java.util.Map;

public class Main {
    public static void main(String[] args) {

        HashMap<String, Integer> mehsul = new HashMap<>();
        mehsul.put("alma", 10);
        mehsul.put("armud", 5);
        mehsul.put("banan", 7);

        for (Map.Entry<String, Integer> entry : mehsul.entrySet()) {
            System.out.println("Məhsul: " + entry.getKey() + ", Say: " + entry.getValue());
        }

        System.out.println(mehsul.get("alma") );
        System.out.println(mehsul.replace("alma", 5));

        mehsul.computeIfAbsent("heyva", k->8);
        mehsul.computeIfPresent("armud",(k,v)->v+18);

        mehsul.remove("banan");

        mehsul.forEach((k,v)-> System.out.println("Mehsul: "+ k +"Say: " +v));

    }
}