import java.util.Scanner;

public class array {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("========================");
        System.out.println("    Masukkan Nilai      ");
        System.out.println("========================");

        int[] nilai = new int[5];
        for (int i = 0; i < nilai.length; i++) {
            System.out.print("Nilai ke-" + (i + 1) + " : ");
            nilai[i] = in.nextInt();
        }

        // Hitung jumlah dan rata-rata
        int jumlah = 0;
        for (int i = 0; i < nilai.length; i++) {
            jumlah += nilai[i];
        }
        double rata = (double) jumlah / nilai.length;
        System.out.println("\nJumlah = " + jumlah);
        System.out.println("Rata-rata = " + rata);

        // Cari nilai maksimum dan minimum
        int maks = nilai[0], min = nilai[0];
        int iMaks = 0, iMin = 0;
        for (int i = 1; i < nilai.length; i++) {
            if (nilai[i] > maks) {
                maks = nilai[i];
                iMaks = i;
            }
            if (nilai[i] < min) {
                min = nilai[i];
                iMin = i;
            }
        }

        System.out.println("Nilai Maks = " + maks + " di indeks " + iMaks);
        System.out.println("Nilai Min = " + min + " di indeks " + iMin);

        // Pencarian nilai genap dan ganjil
        int jumlahGenap = 0, jumlahGanjil = 0;
        System.out.print("\nNilai Genap  : ");
        for (int i = 0; i < nilai.length; i++) {
            if (nilai[i] % 2 == 0) {
                System.out.print(nilai[i] + " ");
                jumlahGenap++;
            }
        }
        System.out.println("(Total: " + jumlahGenap + ")");

        System.out.print("Nilai Ganjil : ");
        for (int i = 0; i < nilai.length; i++) {
            if (nilai[i] % 2 != 0) {
                System.out.print(nilai[i] + " ");
                jumlahGanjil++;
            }
        }
        System.out.println("(Total: " + jumlahGanjil + ")");

        // Pencarian nilai target
        System.out.print("\nMasukkan nilai yang dicari : ");
        int target = in.nextInt();

        int indeks = -1, banyak = 0;
        for (int i = 0; i < nilai.length; i++) {
            if (nilai[i] == target) {
                if (indeks == -1) {
                    indeks = i;
                }
                banyak++;
            }
        }

        if (indeks == -1) {
            System.out.println("Nilai " + target + " tidak ditemukan");
        } else {
            System.out.println("Nilai " + target + " pertama kali ditemukan di indeks " + indeks + " (muncul " + banyak + " kali)");
        }

        in.close();
    }
}