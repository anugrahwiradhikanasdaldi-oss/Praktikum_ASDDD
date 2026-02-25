package Praktikum3;

import java.util.Scanner;

public class MahsiswaDemo18 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        Mahasiswa18[] arrayOfMahasiswa = new Mahasiswa18[3];

        // Input data
        for (int i = 0; i < 3; i++) {
            arrayOfMahasiswa[i] = new Mahasiswa18();

            System.out.println("Data Mahasiswa ke-" + (i+1));

            System.out.print("Nama  : ");
            arrayOfMahasiswa[i].nama = input.nextLine();

            System.out.print("NIM   : ");
            arrayOfMahasiswa[i].nim = input.nextLine();

            System.out.print("Kelas : ");
            arrayOfMahasiswa[i].kelas = input.nextLine();

            System.out.print("IPK   : ");
            arrayOfMahasiswa[i].ipk = Float.parseFloat(input.nextLine());

            System.out.println();
        }

        for (int i = 0; i < 3; i++) {
            System.out.println("Data Mahasiswa ke-" + (i+1));
            System.out.println("Nama  : " + arrayOfMahasiswa[i].nama);
            System.out.println("NIM   : " + arrayOfMahasiswa[i].nim);
            System.out.println("Kelas : " + arrayOfMahasiswa[i].kelas);
            System.out.println("IPK   : " + arrayOfMahasiswa[i].ipk);
            System.out.println("-----------------------------------");
        }
    }
}