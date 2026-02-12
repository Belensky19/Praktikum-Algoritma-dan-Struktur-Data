import java.util.Scanner;
public class Assigment3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=================================");
        System.out.println("Program menghitung IP Semester");
        System.out.println("=================================");

    
        System.out.print("Nilai Pancasila: ");
        double nilaiPancasila = sc.nextDouble();

        System.out.print("Nilai Konsep Teknologi Informasi: ");
        double nilaiKonsepTeknologiInformasi = sc.nextDouble();

        System.out.print("Nilai Critical Thinking and Problem Solving: ");
        double nilaiCriticalThinking = sc.nextDouble();

        System.out.print("Nilai Matematika Dasar: ");
        double nilaiMatematikaDasar = sc.nextDouble();

        System.out.print("Nilai Bahasa Inggris: ");
        double nilaiBahasaInggris = sc.nextDouble();

        System.out.print("Nilai Dasar Pemograman: ");
        double nilaiDasarPemrograman = sc.nextDouble();

        System.out.print("Nilai Praktikum Dasar Pemrograman: ");
        double nilaiPraktikumDasarPemrograman = sc.nextDouble();

        System.out.print("Keselamatan dan Kesehatan Kerja: ");
        double KeselamatandanKesehatanKerja = sc.nextDouble();

        double NilaiRata = (nilaiPancasila + nilaiKonsepTeknologiInformasi + nilaiCriticalThinking + nilaiMatematikaDasar + nilaiBahasaInggris + nilaiDasarPemrograman + nilaiPraktikumDasarPemrograman + KeselamatandanKesehatanKerja) / 8;

        System.out.println("=================================");
        System.out.printf("IP Semester: %.2f%n", NilaiRata);

        System.out.printf("Nilai Akhir Semester: %.2f%n", NilaiRata);

        if (NilaiRata >= 80) {
                System.out.println("IP: 4.0");
            } else if (NilaiRata >= 73) {
                System.out.println("IP: 3.5");
            } else if (NilaiRata >= 65) {
                System.out.println("IP: 3.0");
            } else if (NilaiRata >= 60) {
                System.out.println("IP: 2.5");
            } else if (NilaiRata >= 50) {
                System.out.println("IP: 2.0");
            } else if (NilaiRata >= 39) {
                System.out.println("IP: 1.0");
            } else {
                System.out.println("IP: 0.0");
            }

        sc.close();
    }

}

