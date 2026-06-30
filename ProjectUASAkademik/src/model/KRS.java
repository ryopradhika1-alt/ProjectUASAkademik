package model;

public class KRS {

    private int id;
    private String nim;
    private String kodeMk;

    public KRS() {
    }

    public KRS(int id, String nim, String kodeMk) {
        this.id = id;
        this.nim = nim;
        this.kodeMk = kodeMk;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNim() {
        return nim;
    }

    public void setNim(String nim) {
        this.nim = nim;
    }

    public String getKodeMk() {
        return kodeMk;
    }

    public void setKodeMk(String kodeMk) {
        this.kodeMk = kodeMk;
    }

}