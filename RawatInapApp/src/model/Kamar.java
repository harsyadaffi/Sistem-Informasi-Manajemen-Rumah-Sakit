package model;

public class Kamar {
    private int id_kamar;
    private String nama_kamar;
    private double tarif;
    private String status;

    public Kamar() {}

    public Kamar(int id, String nama, double tarif, String status) {
        this.id_kamar = id;
        this.nama_kamar = nama;
        this.tarif = tarif;
        this.status = status;
    }

    public int getId_kamar() { return id_kamar; }
    public void setId_kamar(int id) { this.id_kamar = id; }

    public String getNama_kamar() { return nama_kamar; }
    public void setNama_kamar(String nama) { this.nama_kamar = nama; }

    public double getTarif() { return tarif; }
    public void setTarif(double tarif) { this.tarif = tarif; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}