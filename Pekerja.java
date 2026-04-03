import java.time.LocalDate;
import java.time.Period;

public class Pekerja extends Manusia {
    private double gaji;
    private LocalDate tahunMasuk;
    private int jumlahAnak;

    public Pekerja(String nama, boolean jenisKelamin, String nik, boolean menikah, double gaji, LocalDate tahunMasuk,
            int jumlahAnak) {
        super(nama, jenisKelamin, nik, menikah);
        this.gaji = gaji;
        this.tahunMasuk = tahunMasuk;
        this.jumlahAnak = jumlahAnak;
    }

    // Setter
    public void setGaji(double gaji) {
        this.gaji = gaji;
    }

    public void setTahunMasuk(LocalDate tahunMasuk) {
        this.tahunMasuk = tahunMasuk;
    }

    public void setJumlahAnak(int jumlahAnak) {
        this.jumlahAnak = jumlahAnak;
    }

    // Getter
    public double getGaji() {
        return this.gaji;
    }

    public LocalDate getTahunMasuk() {
        return this.tahunMasuk;
    }

    public int getJumlahAnak() {
        return this.jumlahAnak;
    }

    public double getBonus() {
        if (tahunMasuk == null) {
            return 0;
        }

        int lamaKerja = Period.between(tahunMasuk, LocalDate.now()).getYears();
        if (lamaKerja < 0) {
            lamaKerja = 0;
        }

        if (lamaKerja <= 5) {
            return this.gaji * 0.05;
        } else if (lamaKerja <= 10) {
            return this.gaji * 0.10;
        } else {
            return this.gaji * 0.15;
        }
    }

    public double getGajiTotal() {
        return this.gaji + this.getBonus();
    }

    @Override
    public double getTunjangan() {
        return super.getTunjangan() + (20 * this.jumlahAnak);
    }

    @Override
    public double getPendapatan() {
        return this.getGajiTotal() + this.getTunjangan();
    }

    @Override
    public String toString() {
        return "Nama: " + this.getNama() + "\n" +
                "NIK: " + this.getNik() + "\n" +
                "Jenis Kelamin: " + (this.getKelamin() ? "Laki-laki" : "Perempuan") + "\n" +
                "Pendapatan: " + this.getPendapatan() + "\n" +
                "Tahun Masuk: " + (this.tahunMasuk != null ? this.tahunMasuk : "Unknown") + "\n" +
                "Jumlah Anak: " + this.jumlahAnak + "\n" +
                "Gaji: " + this.gaji + "\n";
    }
}
