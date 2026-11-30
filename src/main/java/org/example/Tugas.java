package org.example;

public class Tugas {

    private String judul;
    private String prioritas;
    private boolean selesai;

    public Tugas(String judul, String prioritas) {
        this.judul = judul;
        this.prioritas = prioritas;
        this.selesai = false;
    }

    // Getter
    public String getJudul() {
        return judul;
    }

    public String getPrioritas() {
        return prioritas;
    }

    public boolean isSelesai() {
        return selesai;
    }

    // Setter
    public void setSelesai(boolean selesai) {
        this.selesai = selesai;
    }

    // Teks yang tampil di ListView
    @Override
    public String toString() {
        String tanda;
        if (selesai) {
            tanda = "[x]";
        } else {
            tanda = "[ ]";
        }
        return tanda + " " + judul + "  (" + prioritas + ")";
    }
}
