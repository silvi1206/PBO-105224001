public class Mahasiswa extends SivitasAkademika {
    private String nim;
    private double ipk;

    public Mahasiswa(String nama, int umur, String nim, double ipk) {
        super(nama, umur);
        this.nim = nim;
        this.ipk = ipk;
    }

    public String getNim() {
        return nim;
    }

    public void setNim(String nim) {
        this.nim = nim;
    }

    public double getIpk() {
        return ipk;
    }

    public void setIpk(double ipk) {
        this.ipk = ipk;
    }

    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.println("NIM : " + nim);
        System.out.println("IPK : " + ipk);
    }
}