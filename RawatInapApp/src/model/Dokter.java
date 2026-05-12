package model;

public class Dokter {
    private int id_dokter;
    private String nama_dokter;
    private String spesialis;

    public Dokter() {}

    public Dokter(int id, String nama, String spesialis) {
        this.id_dokter = id;
        this.nama_dokter = nama;
        this.spesialis = spesialis;
    }

    public int getId_dokter() { return id_dokter; }
    public void setId_dokter(int id) { this.id_dokter = id; }

    public String getNama_dokter() { return nama_dokter; }
    public void setNama_dokter(String nama) { this.nama_dokter = nama; }

    public String getSpesialis() { return spesialis; }
    public void setSpesialis(String spesialis) { this.spesialis = spesialis; }
}