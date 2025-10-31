import java.util.Scanner;


class YupiCalculator {
    public static double hitungTotalHarga(int jumlah, double hargaPerBungkus) {
        if (jumlah < 0 || hargaPerBungkus < 0) {
            throw new IllegalArgumentException("Jumlah dan harga tidak boleh negatif!");
        }
        return jumlah * hargaPerBungkus;
    }
}


class HitungYupiRefactor {
    public static void main(String[] args) {

        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Masukkan jumlah bungkus Yupi: ");
            int jumlah = scanner.nextInt();

            System.out.print("Masukkan harga per bungkus Yupi: ");
            double harga = scanner.nextDouble();

            double total = YupiCalculator.hitungTotalHarga(jumlah, harga);

            System.out.printf("Total harga untuk %d bungkus Yupi adalah: Rp %.2f%n", jumlah, total);

        } catch (IllegalArgumentException e) {
            System.out.println("Terjadi kesalahan: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Input tidak valid, pastikan Anda memasukkan angka!");
        }
    }
}
/**
 * Menghitung total harga dari sejumlah bungkus Yupi.
 *
 * @param jumlah jumlah bungkus Yupi yang dibeli
 * @param hargaPerBungkus harga satu bungkus Yupi
 * @return total harga seluruh bungkus Yupi
 * @throws IllegalArgumentException jika jumlah atau harga bernilai negatif
 */