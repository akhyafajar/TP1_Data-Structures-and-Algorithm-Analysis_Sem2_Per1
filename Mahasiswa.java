class Mahasiswa {
    //modifier private untuk enkapsulasi
    private final String nama;
    private final String nim;
    private final String jurusan;
    private double ipk;

    public Mahasiswa(String nama, String nim, String jurusan, double ipk) {
        this.nama = nama;
        this.nim = nim;
        this.jurusan = jurusan;
        this.ipk = ipk;
    }

    public String getNim() {
        return this.nim;
    }

    public double getIpk() {
        return this.ipk;
    }

    public void setIpk(double ipkBaru) {
        if (ipkBaru >= 0.0 && ipkBaru <= 4.0) {
            this.ipk = ipkBaru;
        } else {
            System.out.println("Error: IPK harus di antara 0.0 - 4.0!");
        }
    }

    public String cekKelulusan() {
        if (this.ipk >= 3.00) {
            return "Lulus";
        } else {
            return "Belum Lulus";
        }
    }

    public String hitungPredikat() {
        if (this.ipk >= 3.75) {
            return "Dengan Pujian";
        } else if (this.ipk >= 3.50) {
            return "Sangat Memuaskan";
        } else if (this.ipk >= 3.00) {
            return "Memuaskan";
        } else {
            return "Perlu Perbaikan";
        }
    }

    public void tampilkanInfo() {
        System.out.println("Nama: " + this.nama);
        System.out.println("NIM: " + this.nim);
        System.out.println("Jurusan: " + this.jurusan);
        System.out.println("IPK: " + this.ipk);
        System.out.println("Status: " + this.cekKelulusan());
        System.out.println("Predikat: " + this.hitungPredikat());
    }
}