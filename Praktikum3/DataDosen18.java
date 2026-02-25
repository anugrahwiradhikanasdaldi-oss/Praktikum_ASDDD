package Praktikum3;
public class DataDosen18 {
    // a. Tampilkan semua data dosen
    public static void dataSemuaDosen(Dosen18[] arrayOfDosen) {
        System.out.println("\n=== DATA SEMUA DOSEN ===");
        for (Dosen18 d : arrayOfDosen) {
            String jk = d.jenisKelamin ? "Pria" : "Wanita";

            System.out.println("Kode   : " + d.kode);
            System.out.println("Nama   : " + d.nama);
            System.out.println("Gender : " + jk);
            System.out.println("Usia   : " + d.usia);
            System.out.println("----------------------");
        }
    }
    // b. Jumlah dosen per jenis kelamin
    public static void jumlahDosenPerJenisKelamin(Dosen18[] arrayOfDosen) {
        int pria = 0;
        int wanita = 0;
        for (Dosen18 d : arrayOfDosen) {
            if (d.jenisKelamin) {
                pria++;
            } else {
                wanita++;
            }
        }
        System.out.println("\n=== JUMLAH DOSEN ===");
        System.out.println("Pria   : " + pria);
        System.out.println("Wanita : " + wanita);
    }
    // c. Rata-rata usia per jenis kelamin
    public static void rerataUsiaDosenPerJenisKelamin(Dosen18[] arrayOfDosen) {
        int totalPria = 0, totalWanita = 0;
        int countPria = 0, countWanita = 0;
        for (Dosen18 d : arrayOfDosen) {
            if (d.jenisKelamin) {
                totalPria += d.usia;
                countPria++;
            } else {
                totalWanita += d.usia;
                countWanita++;
            }
        }        double rataPria = (countPria > 0) ? (double) totalPria / countPria : 0;
        double rataWanita = (countWanita > 0) ? (double) totalWanita / countWanita : 0;       
        System.out.println("\n=== RATA-RATA USIA ===");
        System.out.println("Pria   : " + rataPria);
        System.out.println("Wanita : " + rataWanita);
    }
// d. Info dosen paling tua
public static void infoDosenPalingTua(Dosen18[] arrayOfDosen) {

    Dosen18 tertua = arrayOfDosen[0];

    for (Dosen18 d : arrayOfDosen) {
        if (d.usia > tertua.usia) {
            tertua = d;
        }
    }
    System.out.println("\n=== DOSEN PALING TUA ===");
    tampilkanDosen(tertua);
}
// e. Info dosen paling muda
public static void infoDosenPalingMuda(Dosen18[] arrayOfDosen) {
    Dosen18 termuda = arrayOfDosen[0];
    for (Dosen18 d : arrayOfDosen) {
        if (d.usia < termuda.usia) {
            termuda = d;
        }
    }
    System.out.println("\n=== DOSEN PALING MUDA ===");
    tampilkanDosen(termuda);
}
// Method bantu untuk cetak 1 dosen
private static void tampilkanDosen(Dosen18 d) {
    String jk = d.jenisKelamin ? "Pria" : "Wanita";
    System.out.println("Kode   : " + d.kode);
    System.out.println("Nama   : " + d.nama);
    System.out.println("Gender : " + jk);
    System.out.println("Usia   : " + d.usia);
    }
}