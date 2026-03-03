import java.util.Scanner;

public class Tugas3 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int jumlahA, jumlahB, uangBayar;
        int hargaA = 25500;
        int hargaB = 14200;

        System.out.print("Jumlah Barang A: ");
        jumlahA = input.nextInt();

        System.out.print("Jumlah Barang B: ");
        jumlahB = input.nextInt();

        System.out.print("Uang dibayarkan: ");
        uangBayar = input.nextInt();

        int totalBelanja = (jumlahA * hargaA) + (jumlahB * hargaB);
        double ppn = totalBelanja * 0.11;
        int totalAkhir = (int)(totalBelanja + ppn);

        int kembalian = uangBayar - totalAkhir;

        int lembar50k = kembalian / 50000;
        kembalian = kembalian % 50000;

        int lembar10k = kembalian / 10000;

        System.out.println("\nTotal Belanja : Rp " + totalBelanja);
        System.out.println("Total + PPN   : Rp " + totalAkhir);
        System.out.println("Kembalian     : Rp " + (uangBayar - totalAkhir));
        System.out.println("Uang 50.000   : " + lembar50k + " lembar");
        System.out.println("Uang 10.000   : " + lembar10k + " lembar");
    }
}
