public class MahasiswaMain05 {
    public static void main(String[] args) {

        Mahasiswa05 mhs1 = new Mahasiswa05();
        mhs1.nama  = "Muhammad Ali Farhan";
        mhs1.nim   = "2241720171";
        mhs1.kelas = "SI 2J";
        mhs1.ipk   = 3.55;

        System.out.println("=== Info Awal mhs1 ===");
        mhs1.tampilkanInformasi();

        mhs1.ubahKelas("SI 2K");
        mhs1.updateIpk(3.60);

        System.out.println("\n=== Info mhs1 Setelah Diubah ===");
        mhs1.tampilkanInformasi();

        System.out.println();

        Mahasiswa05 mhs2 = new Mahasiswa05("Annisa Nabila", "2141720160", 3.25, "TI 2L");
        mhs2.updateIpk(3.30);

        System.out.println("=== Info mhs2 ===");
        mhs2.tampilkanInformasi();

        System.out.println();

        Mahasiswa05 mhsSendiri = new Mahasiswa05("Andreas Immanuel Wicaksono", "254107020143", 3.65, "TI 1D");

        System.out.println("=== Info mhsSendiri ===");
        mhsSendiri.tampilkanInformasi();
        System.out.println("Nilai Kinerja: " + mhsSendiri.nilaiKinerja());
    }
}