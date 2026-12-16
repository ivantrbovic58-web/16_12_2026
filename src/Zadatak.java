import java.util.Scanner;

public class Zadatak {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String tekst = sc.nextLine();

        int slova = 0;
        int brojevi = 0;
        int ostali = 0;

        for (int i = 0; i < tekst.length(); i++) {
            char znak = tekst.charAt(i);

            boolean Slovo = false;
            boolean Broj = false;

            if (znak >= 'a') {
                if (znak <= 'z') {
                    Slovo = true;
                }
            }
            if (znak >= 'A') {
                if (znak <= 'Z') {
                    Slovo = true;
                }
            }
            if (znak >= '0') {
                if (znak <= '9') {
                    Broj = true;
                }
            }
            if (Slovo) {
                slova++;
            } else if (Broj) {
                brojevi++;
            } else {
                ostali++;
            }

        }

        System.out.println("Slova: " + slova);
        System.out.println("Brojevi: " + brojevi);
        System.out.println("Ostali znakovi: " + ostali);
    }
}
