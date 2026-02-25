package Praktikum3;
import java.util.Scanner;
public class DosenDemo18 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Masukkan jumlah dosen: ");
        int jumlah = Integer.parseInt(sc.nextLine());
        Dosen18[] arrayDosen = new Dosen18[jumlah];
        for (int i = 0; i < jumlah; i++) {
            System.out.println("\nData Dosen ke-" + (i + 1));
            System.out.print("Kode          : ");
            String kode = sc.nextLine();
            System.out.print("Nama          : ");
            String nama = sc.nextLine();
            System.out.print("Jenis Kelamin (L/P) : ");
            String jeniskelam = sc.nextLine();
            Boolean jenisKelamin;
            if (jeniskelam.equalsIgnoreCase("L")) {
                jenisKelamin = true;
            } else {
                jenisKelamin = false;
            }
            System.out.print("Usia          : ");
            int usia = Integer.parseInt(sc.nextLine());
            arrayDosen[i] = new Dosen18(kode, nama, jenisKelamin, usia);
        }
        System.out.println("\n===== DATA DOSEN =====");
        for (Dosen18 d : arrayDosen) {
            String jenis_kelamin;
            if (d.jenisKelamin) {
                jenis_kelamin = "Laki-laki";
            } else {
                jenis_kelamin = "Perempuan";
            }
            System.out.println("Kode   : " + d.kode);
            System.out.println("Nama   : " + d.nama);
            System.out.println("Gender : " + jenis_kelamin);
            System.out.println("Usia   : " + d.usia);
            System.out.println("----------------------");
        }
        sc.close();
    }
}