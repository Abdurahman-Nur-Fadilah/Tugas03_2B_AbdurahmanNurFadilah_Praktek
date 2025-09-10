package id.ac.polban.model;

public class Karyawan {
    private String nama;
    private int umur;
    private String posisi;

    public Karyawan(String nama, int umur, String posisi) {
        this.nama = nama;
        this.umur = umur;
        this.posisi = posisi;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        if (nama != null && !nama.trim().isEmpty()) {
            this.nama = nama;
        }
    }

    public int getUmur() {
        return umur;
    }

    public void setUmur(int umur) {
        if (umur > 0) {
            this.umur = umur;
        }
    }

    public String getPosisi() {
        return posisi;
    }

    public void setPosisi(String posisi) {
        if (posisi != null && !posisi.trim().isEmpty()) {
            this.posisi = posisi;
        }
    }

    public void tampilkanInfo() {
        System.out.println("Nama Karyawan : " + nama);
        System.out.println("Umur          : " + umur + " tahun");
        System.out.println("Posisi        : " + posisi);
        System.out.println("-----------------------------");
    }
}