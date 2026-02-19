import java.util.Scanner;
public class Mahasiswa05 {
        String nama, nim, kelas;
        double ipk;
        Scanner input = new Scanner(System.in);
    void TampilkanInformasi() {
        System.out.println("Masukkan Nama: " + nama);
        System.out.println("Masukkan NIM: " + nim);
        System.out.println("Masukkan Kelas: " + kelas);
        System.out.println("Masukkan IPK: " + ipk);
    }
    void UbahKelas(String kelasBaru) {
        kelas = kelasBaru;
    }
    void UpdateIPK(double ipkBaru) {
        if (ipkBaru >= 0.0 && ipkBaru <= 4.0) {
            ipk = ipkBaru;
        } else {
            System.out.println("IPK tidak valid. Harus antara 0.0 dan 4.0");
        }
    }
    String nilaiKinerja() {
        if (ipk >= 3.5) {
            return "Kinerja Sangat Baik";
        } else if (ipk >= 3.0) {
            return "Kinerja Baik";
        } else if (ipk >= 2.5) {
            return "Kinerja Cukup";
        } else {
            return "Kinerja Kurang";
        }
    }
}