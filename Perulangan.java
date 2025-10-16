package pertemuan7;
import java.util.Scanner;

public class Perulangan {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int pilih;

        do {
            System.out.println("\n=== MENU PERULANGAN ===");
            System.out.println("1. Bilangan Prima");
            System.out.println("2. Bilangan Ganjil & Genap");
            System.out.println("3. Huruf dari Z ke A");
            System.out.println("4. Lagu Anak Ayam");
            System.out.println("5. Keluar");
            System.out.print("Pilih menu (1-5): ");
            pilih = input.nextInt();

            switch (pilih) {
                case 1:
                    System.out.println("\nBilangan Prima dari 0 - 20 : ");
                    for (int i = 2; i <= 20; i++) {
                        boolean prima = true;
                        for (int j = 2; j <= i / 2; j++) {
                            if (i % j == 0) {
                                prima = false;
                                break;
                            }
                        }
                        if (prima) System.out.print(i + " ");
                    }

                    System.out.println("\n\nBukan Bilangan Prima dari 0 - 20 : ");
                    for (int i = 0; i <= 20; i++) {
                        if (i < 2) {
                            System.out.print(i + " ");
                            continue;
                        }
                        boolean prima = true;
                        for (int j = 2; j <= i / 2; j++) {
                            if (i % j == 0) {
                                prima = false;
                                break;
                            }
                        }
                        if (!prima) System.out.print(i + " ");
                    }
                    System.out.println();
                    break;

                case 2:
                    System.out.println("\nBilangan Genap dari 0 - 20:");
                    for (int i = 0; i <= 20; i++) {
                        if (i % 2 == 0) System.out.print(i + " ");
                    }

                    System.out.println("\n\nBilangan Ganjil dari 0 - 20:");
                    for (int i = 0; i <= 20; i++) {
                        if (i % 2 != 0) System.out.print(i + " ");
                    }
                    System.out.println();
                    break;

                case 3:
                    System.out.println("\nHuruf dari Z ke A :");
                    for (char c = 'Z'; c >= 'A'; c--) {
                        System.out.print(c + " ");
                    }
                    System.out.println();
                    break;

                case 4:
                    System.out.print("\nMasukkan jumlah anak ayam: ");
                    int n = input.nextInt();
                    for (int i = n; i >= 1; i--) {
                        if (i > 1) {
                            System.out.println("Anak ayam turun " + i + ", mati satu tinggal " + (i - 1));
                        } else {
                            System.out.println("Anak ayam turun 1, mati satu habis semua");
                        }
                    }
                    break;

                case 5:
                    System.out.println("\nProgam Selesai");
                    break;

                default:
                    System.out.println("\nPilihan tidak valid");
            }

            if (pilih != 5) {
                System.out.println("\nKembali ke menu utama\n");
            }

        } while (pilih != 5);
    }
}
