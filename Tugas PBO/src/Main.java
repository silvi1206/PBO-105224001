public class Main {
    public static void main(String[] args) {

        Dosen dosen = new Dosen("Pak Budi", 45, "123456");
        Mahasiswa mahasiswa = new Mahasiswa("Ani", 20, "202301", 3.8);
        AsistenPraktikum asprak = new AsistenPraktikum("Rina", 21, "202302", 3.9, "Pemrograman Java", 1000000);

        System.out.println("=== Data Dosen ===");
        dosen.tampilkanInfo();

        System.out.println("\n=== Data Mahasiswa ===");
        mahasiswa.tampilkanInfo();

        System.out.println("\n=== Data Asisten Praktikum ===");
        asprak.tampilkanInfo();
    }
}