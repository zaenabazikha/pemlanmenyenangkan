import java.util.Scanner;

public class HitungYupi {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan jumlah bungkus Yupi: ");
        int jumlah = input.nextInt();

        System.out.print("Masukkan harga per bungkus Yupi: ");
        double harga = input.nextDouble();

        double total = jumlah * harga;

        System.out.println("Total harga Yupi: Rp " + total);
    }
}
/**
 * Metode utama (main method) yang menjalankan program perhitungan total harga Yupi.
 * <p>
 * Program ini akan meminta pengguna untuk memasukkan jumlah dan harga per bungkus,
 * kemudian menghitung total harga menggunakan operasi perkalian sederhana.
 * </p>
 *
 * @param args argumen baris perintah (tidak digunakan dalam program ini)
 */