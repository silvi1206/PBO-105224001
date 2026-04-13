public class AsistenPraktikum extends Mahasiswa {
    private String mataKuliah;
    private double honor;

    public AsistenPraktikum(String nama, int umur, String nim, double ipk, String mataKuliah, double honor) {
        super(nama, umur, nim, ipk);
        this.mataKuliah = mataKuliah;
        this.honor = honor;
    }

    public String getMataKuliah() {
        return mataKuliah;
    }

    public void setMataKuliah(String mataKuliah) {
        this.mataKuliah = mataKuliah;
    }

    public double getHonor() {
        return honor;
    }

    public void setHonor(double honor) {
        this.honor = honor;
    }

    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.println("Mata Kuliah : " + mataKuliah);
        System.out.println("Honor : " + honor);
    }
}