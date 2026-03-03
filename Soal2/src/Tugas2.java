import java.util.Scanner;

public class Tugas2 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        double celcius, fahrenheit, kelvin, reamur;

        System.out.print("Masukkan suhu Celcius: ");
        celcius = input.nextDouble();

        fahrenheit = (celcius * 9/5) + 32;
        kelvin = celcius + 273.15;
        reamur = celcius * 4/5;

        System.out.printf("Fahrenheit : %.2f\n", fahrenheit);
        System.out.printf("Kelvin     : %.2f\n", kelvin);
        System.out.printf("Reamur     : %.2f\n", reamur);
    }
}