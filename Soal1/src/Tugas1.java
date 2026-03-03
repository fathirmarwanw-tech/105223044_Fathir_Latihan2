import java.util.Scanner;

public class Tugas1 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        double panjang, lebar, tinggi;
        double luasDinding, literCat;

        System.out.print("Masukkan panjang ruangan (m): ");
        panjang = input.nextDouble();

        System.out.print("Masukkan lebar ruangan (m): ");
        lebar = input.nextDouble();

        System.out.print("Masukkan tinggi ruangan (m): ");
        tinggi = input.nextDouble();

        // luas 4 sisi dinding (tanpa lantai & atap)
        luasDinding = 2 * (panjang * tinggi) + 2 * (lebar * tinggi);

        // 1 liter = 10 m2
        literCat = Math.ceil(luasDinding / 10);

        System.out.println("\nLuas permukaan dinding: " + luasDinding + " m2");
        System.out.println("Cat yang dibutuhkan: " + literCat + " liter");
    }
}
