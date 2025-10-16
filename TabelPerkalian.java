package pertemuan7;
import java.util.Scanner;

public class TabelPerkalian {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan nilai n (1-10): ");
        int n = input.nextInt();

        System.out.println("\nTabel Perkalian " + n + " x " + n + ":\n");

        //Header kolom
        System.out.print("\t");
        for (int i = 1; i <= n; i++) {
            System.out.print(i + "\t");
        }
        System.out.println();

        //Isi tabel
        for (int i = 1; i <= n; i++) {
            System.out.print(i + "\t"); //Label baris
            for (int j = 1; j <= n; j++) {
                System.out.print((i * j) + "\t");
            }
            System.out.println();
        }
    }
}


