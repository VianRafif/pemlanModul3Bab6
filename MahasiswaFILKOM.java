public class MahasiswaFILKOM extends Manusia {
    private String nim;
    private double ipk;

    public MahasiswaFILKOM(String nama, boolean jenisKelamin, String nik, boolean menikah, String nim, double ipk) {
        super(nama, jenisKelamin, nik, menikah);
        this.nim = nim;
        this.ipk = ipk;
    }

    // Setter
    public void setNim(String nim) {
        this.nim = nim;
    }

    public void setIpk(double ipk) {
        this.ipk = ipk;
    }

    // Getter
    public String getNim() {
        return this.nim;
    }

    public double getIpk() {
        return this.ipk;
    }

    public String getStatus() {
        if (this.nim == null || this.nim.length() < 7) {
            return "Unknown, Unknown";
        }
        String angkatanS = this.nim.substring(0, 2);
        String tahunAngkatan = 2000 + Integer.parseInt(angkatanS) + "";
        char prodiDigit = this.nim.charAt(6);
        String prodi;
        switch (prodiDigit) {
            case '2':
                prodi = "Teknik Informatika";
                break;
            case '3':
                prodi = "Teknik Komputer";
                break;
            case '4':
                prodi = "Sistem Informasi";
                break;
            case '6':
                prodi = "Pendidikan Teknologi Informasi";
                break;
            case '7':
                prodi = "Teknologi Informasi";
                break;
            default:
                prodi = "Unknown";
        }
        return prodi + ", " + tahunAngkatan;
    }

    public double getBeasiswa() {
        if (this.ipk >= 3.0 && this.ipk < 3.5) {
            return 50;
        }
        if (this.ipk >= 3.5 && this.ipk <= 4.0) {
            return 75;
        }
        return 0;
    }

    @Override
    public double getPendapatan() {
        return super.getPendapatan() + this.getBeasiswa();
    }

    @Override
    public String toString() {
        return "Nama: " + this.getNama() + "\n" +
                "NIK: " + this.getNik() + "\n" +
                "Jenis Kelamin: " + (this.getKelamin() ? "Laki-laki" : "Perempuan") + "\n" +
                "Pendapatan: " + this.getPendapatan() + "\n" +
                "NIM: " + this.nim + "\n" +
                "IPK: " + this.getIpk() + "\n" +
                "Status: " + this.getStatus();
    }
}
