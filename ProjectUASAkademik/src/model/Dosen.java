package model;

public class Dosen {

    private String nidn;
    private String nama;
    private String nohp;

    public Dosen() {
    }

    public Dosen(String nidn, String nama, String nohp) {
        this.nidn = nidn;
        this.nama = nama;
        this.nohp = nohp;
    }

    public String getNidn() {
        return nidn;
    }

    public void setNidn(String nidn) {
        this.nidn = nidn;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getNohp() {
        return nohp;
    }

    public void setNohp(String nohp) {
        this.nohp = nohp;
    }

}