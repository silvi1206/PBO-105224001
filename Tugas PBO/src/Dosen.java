public class Dosen extends SivitasAkademika {
    private String nidn;

    public Dosen(String nama, int umur, String nidn) {
        super(nama, umur);
        this.nidn = nidn;
    }

    public String getNidn() {
        return nidn;
    }

    public void setNidn(String nidn) {
        this.nidn = nidn;
    }

    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.println("NIDN : " + nidn);
    }
}