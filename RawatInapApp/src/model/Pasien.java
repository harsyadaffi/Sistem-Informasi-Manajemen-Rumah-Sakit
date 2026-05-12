package model;

public class Pasien {
    
    private int id_pasien;
    private String nama;
    private String alamat;
    private String no_hp;

    // Constructor kosong
    public Pasien() {}

    // Constructor isi
    public Pasien(int id_pasien, String nama, String alamat, String no_hp) {
        this.id_pasien = id_pasien;
        this.nama = nama;
        this.alamat = alamat;
        this.no_hp = no_hp;
    }

    // Getter & Setter
    public int getId_pasien() {
        return id_pasien;
    }

    public void setId_pasien(int id_pasien) {
        this.id_pasien = id_pasien;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getAlamat() {
        return alamat;
    }

    public void setAlamat(String alamat) {
        this.alamat = alamat;
    }

    public String getNo_hp() {
        return no_hp;
    }

    public void setNo_hp(String no_hp) {
        this.no_hp = no_hp;
    }
}