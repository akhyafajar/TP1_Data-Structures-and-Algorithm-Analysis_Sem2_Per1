import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Menggunakan Scanner untuk menerima input dari pengguna
        try (Scanner in = new Scanner(System.in)) {
            Mahasiswa[] daftar = new Mahasiswa[5];

            // 5 objek mahasiswa
            daftar[0] = new Mahasiswa("Bijior karim", "6660001", "Teknik Informatika", 3.75);
            daftar[1] = new Mahasiswa("Budiono Siregar", "6660002", "Teknik Perkapalan", 3.40);
            daftar[2] = new Mahasiswa("Antonimus", "6660003", "Teknik Informatika", 3.90);
            daftar[3] = new Mahasiswa("Joni joni yes papa", "6660004", "Teknik Industri", 3.00);
            daftar[4] = new Mahasiswa("kahlila Septiana", "6660005", "DKV", 3.20);

            System.out.println("=== Data Mahasiswa ===");
            for (Mahasiswa mhs : daftar) {
                if (mhs != null) {
                    mhs.tampilkanInfo();
                    System.out.println();
                }
            }

            System.out.print("Masukkan NIM mahasiswa yang ingin diupdate: ");
            String nimCari = in.nextLine();
            
            System.out.print("Masukkan IPK baru: ");
            double ipkBaru = in.nextDouble();

            boolean ditemukan = false;

            for (Mahasiswa mhs : daftar) {
                if (mhs != null && mhs.getNim().equals(nimCari)) {
                    mhs.setIpk(ipkBaru); // Memperbarui nilai via setter
                    ditemukan = true;
                    
                    System.out.println("Data berhasil diperbarui!\n");
                    System.out.println("=== Data Mahasiswa ===");
                    mhs.tampilkanInfo(); // Menampilkan kembali data setelah update
                    break;
                }
            }

            if (!ditemukan) {
                System.out.println("Mahasiswa dengan NIM " + nimCari + " tidak ditemukan.");
            }
        }
    }
}