import java.util.Arrays;
import java.util.HashMap;

public class Task3 {
    public static void main(String[] args) {

        String cumle = "Java proqramlasdırma dili, Java Java.";

        cumle = cumle.replaceAll("[,\\.?!]", "");

        String[] sozler = cumle.split(" ");

        HashMap<String,Integer> elmentler = new HashMap<>();

        for (int i = 0; i < sozler.length; i++){
            if (elmentler.containsKey(sozler[i])) {
                elmentler.put(sozler[i], elmentler.get(sozler[i]) + 1);
            } else {
                elmentler.put(sozler[i], 1);
            }
        }

        System.out.println(elmentler);
        System.out.println(Arrays.toString(sozler));
    }
}
