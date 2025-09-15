package task2;

import java.util.Scanner;

public class SimpleCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== KALKULATOR SEDERHANA ===");

        // Input dua angka
        System.out.print("Masukkan angka pertama: ");
        double angka1 = scanner.nextDouble();

        System.out.print("Masukkan angka kedua: ");
        double angka2 = scanner.nextDouble();

        System.out.print(angka1 + angka2);


        // Input dua angka
        System.out.print("\nMasukkan angka pertama: ");
        double angkaA = scanner.nextDouble();

        System.out.print("Masukkan angka kedua: ");
        double angkaB = scanner.nextDouble();

        System.out.print(angkaA - angkaB);

        System.out.print("\nMasukkan angka pertama: ");
        double angkaC = scanner.nextDouble();

        System.out.print("Masukkan angka kedua: ");
        double angkaD = scanner.nextDouble();

        System.out.print(angkaC * angkaD);

        System.out.print("\nMasukkan angka pertama: ");
        double angkaE = scanner.nextDouble();

        System.out.print("Masukkan angka kedua: ");
        double angkaF = scanner.nextDouble();

        System.out.print(angkaE / angkaF);

        System.out.print("\nMasukkan angka pertama: ");
        double angkaG = scanner.nextDouble();

        System.out.print("Masukkan angka kedua: ");
        double angkaH = scanner.nextDouble();

        System.out.print(angkaG % angkaH);

        // Hitung dan tampilkan hasil operasi matematika
        // TODO: Implementasikan operasi berikut:
        // - Penjumlahan
        // - Pengurangan
        // - Perkalian
        // - Pembagian (perhatikan pembagian dengan nol)
        // - Modulus/sisa bagi

        // Tampilkan hasil dengan format yang rapi
        System.out.println("\n=== HASIL PERHITUNGAN ===");
        // Implementasi di sini...

        scanner.close();
    }
}
