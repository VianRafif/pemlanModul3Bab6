class Manusia {
    private String nama;
    private boolean jenisKelamin;
    private String nik;
    private boolean menikah;

    public Manusia(String nama, boolean jenisKelamin, String nik, boolean menikah) {
        this.nama = nama;
        this.jenisKelamin = jenisKelamin;
        this.nik = nik;
        this.menikah = menikah;
    }

    // Setter
    public void setNama(String s) {
        this.nama = s;
    }

    public void setKelamin(boolean k) {
        this.jenisKelamin = k;
    }

    public void setNik(String n) {
        this.nik = n;
    }

    public void setMenikah(boolean m) {
        this.menikah = m;
    }

    // Getter
    public String getNama() {
        return this.nama;
    }

    public boolean getKelamin() {
        return this.jenisKelamin;
    }

    public String getNik() {
        return this.nik;
    }

    public boolean getMenikah() {
        return this.menikah;
    }

    public double getTunjangan() {
        if (this.menikah && this.jenisKelamin) {
            return 25;
        } else if (this.menikah && !this.jenisKelamin) {
            return 20;
        } else {
            return 0;
        }
    }

    public double getPendapatan() {
        return this.getTunjangan();
    }

    @Override
    public String toString() {
        return "Nama: " + this.nama + "\n" +
                "NIK: " + this.nik + "\n" +
                "Jenis Kelamin: " + (this.jenisKelamin ? "Laki-laki" : "Perempuan") + "\n" +
                "Pendapatan: " + this.getPendapatan();
    }

}