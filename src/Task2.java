import java.util.HashMap;
import java.util.Scanner;

public class Task2 {
    public static void main(String[] args) {
        HashMap<String, Integer> sehherler = new HashMap<>();

        sehherler.put("Bakı", 2200000);
        sehherler.put("Gəncə", 330000);
        sehherler.put("Sumqayıt", 300000);
        sehherler.put("Şəki", 70000);
        sehherler.put("Lənkəran", 90000);


        Scanner sc = new Scanner(System.in);
        System.out.println("Ehalisinin sayini gormek ucun seherin adini daxil edin: ");

        while (true) {
            String s = sc.nextLine();

            if (s.equalsIgnoreCase("Exit")) {
                break;
            }

            boolean tapildi = false;
            for (String key : sehherler.keySet()) {
                if (key.equalsIgnoreCase(s)) {
                    System.out.println("Əhali: " + sehherler.get(key));
                    tapildi = true;
                    break;
                }
            }

            if (!tapildi) {
                System.out.println("Belə bir şəhər tapılmadı");
            }
        }



    }
}
