import java.util.Arrays;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int BrojOcjena,TrenutnaOcjena,suma = 0;
        System.out.println("Koliko ocjena želite upisati?: ");
        BrojOcjena = scanner.nextInt();
        int[] brojevi = new int[BrojOcjena];
        for (int i = 0; i < brojevi.length; i++){
            System.out.println("Upišite ocjenu: ");
            TrenutnaOcjena = scanner.nextInt();
            suma = suma + TrenutnaOcjena;
        }
        double suma2 = suma;
        double BrojOcjena2 = BrojOcjena;
        double prosjek = suma2 / BrojOcjena2;
        System.out.println("Prosjeka ocjena je: " + prosjek);
    }
}