import java.time.LocalDate;

public class Manager extends Pekerja {
    private String departemen;

    public Manager(String nama, boolean jenisKelamin, String nik, boolean menikah, double gaji, LocalDate tahunMasuk,
            int jumlahAnak, String departemen) {
        super(nama, jenisKelamin, nik, menikah, gaji, tahunMasuk, jumlahAnak);
        this.departemen = departemen;
    }

    public void setDepartemen(String departemen) {
        this.departemen = departemen;
    }

    public String getDepartemen() {
        return this.departemen;
    }

    @Override
    public double getTunjangan() {
        return super.getTunjangan() + (this.getGaji() * 0.10);
    }

    @Override
    public String toString() {
        return super.toString() +
                "Departemen: " + (this.departemen != null ? this.departemen : "Unknown");
    }
}
