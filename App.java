import java.time.LocalDate;

public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("1. Manusia");
        Manusia m1 = new Manusia("Andi", true, "3201010101010001", true);
        System.out.println("1a. Laki-laki telah menikah");
        System.out.println(m1);
        System.out.println("---------------------------------");

        Manusia m2 = new Manusia("Siti", false, "3201010101010002", true);
        System.out.println("1b. Perempuan telah menikah");
        System.out.println(m2);
        System.out.println("---------------------------------");

        Manusia m3 = new Manusia("Budi", true, "3201010101010003", false);
        System.out.println("1c. Belum menikah");
        System.out.println(m3);
        System.out.println("=================================");

        System.out.println("2. MahasiswaFILKOM (NIM 255150700111029)");
        MahasiswaFILKOM mahasiswa1 = new MahasiswaFILKOM("Al", true, "3201010101010004", false, "255150700111029",
                2.75);
        System.out.println("2a. IPK < 3");
        System.out.println(mahasiswa1);
        System.out.println("---------------------------------");

        MahasiswaFILKOM mahasiswa2 = new MahasiswaFILKOM("Vi", true, "3201010101010005", false, "255150700111029",
                3.25);
        System.out.println("2b. IPK 3 – 3.5");
        System.out.println(mahasiswa2);
        System.out.println("---------------------------------");

        MahasiswaFILKOM mahasiswa3 = new MahasiswaFILKOM("An", true, "3201010101010006", false, "255150700111029",
                3.75);
        System.out.println("2c. IPK 3.5 – 4");
        System.out.println(mahasiswa3);
        System.out.println("=================================");

        System.out.println("3. Pekerja");
        Pekerja pekerja1 = new Pekerja("Eka", true, "3201010101010007", true, 5000,
                LocalDate.now().minusYears(2), 2);
        System.out.println("3a. Lama bekerja 2 tahun, anak 2");
        System.out.println(pekerja1);
        System.out.println("---------------------------------");

        Pekerja pekerja2 = new Pekerja("Fajar", true, "3201010101010008", true, 5000,
                LocalDate.now().minusYears(9), 0);
        System.out.println("3b. Lama bekerja 9 tahun");
        System.out.println(pekerja2);
        System.out.println("---------------------------------");

        Pekerja pekerja3 = new Pekerja("Hana", false, "3201010101010009", true, 5000,
                LocalDate.now().minusYears(20), 10);
        System.out.println("3c. Lama bekerja 20 tahun, anak 10");
        System.out.println(pekerja3);
        System.out.println("=================================");

        System.out.println("4. Manager, lama bekerja 15 tahun dengan gaji 7500");
        Manager manager = new Manager("Joko", true, "3201010101010010", true, 7500,
                LocalDate.now().minusYears(15), 0, "Finance");
        System.out.println(manager);
    }

}
