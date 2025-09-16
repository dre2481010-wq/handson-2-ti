package task3;

import java.util.Scanner;

public class DataLossStudy {
    public static void main(String[] args) {


        Scanner scanner = new Scanner(System.in);
        // Kasus 1: Sistem Penilaian
        System.out.println("\n1. Sistem Penilaian:");
        System.out.println("1. masukan nilai rupiah:");
        double rupiah = scanner.nextDouble();
        System.out.print(rupiah * 15.000); // Data loss!
        // TODO: Buat 3 skenario lagi yang mendemonstrasikan data loss:
        // - Konversi mata uang (rupiah ke dollar dengan presisi)
        // - Pengukuran jarak GPS
        // - Perhitungan waktu dengan milidetik
    }
}
