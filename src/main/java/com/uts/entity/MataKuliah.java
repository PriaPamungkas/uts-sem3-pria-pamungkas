package com.uts.entity;

public class MataKuliah {
    private String kode;
    private String namaMatkul;
    private int sks;

    public MataKuliah(String kode, String namaMatkul, int sks) {
        this.kode = kode;
        this.namaMatkul = namaMatkul;
        this.sks = sks;
    }

    public String getKode() {
        return kode;
    }

    public void setKode(String kode) {
        if (kode == null) {
            System.out.println("Kode mata kuliah tidak boleh null");
            return;
        }

        if (!kode.matches("^MK\\d+$")) {
            System.out.println("Kode harus diawali huruf besar 'MK' diikuti angka (contoh: MK001)");
            return;
        }
        // valid -> assign
        this.kode = kode;
    }

    public String getNamaMatkul() {
        return namaMatkul;
    }

    public void setNamaMatkul(String namaMatkul) {
        if (namaMatkul == null || namaMatkul.trim().isEmpty()) {
            System.out.println("Nama mata kuliah tidak boleh kosong");
            return;
        }
        this.namaMatkul = namaMatkul.trim();
    }

    public int getSks() {
        return sks;
    }

    public void setSks(int sks) {
        if (sks < 1 || sks > 4) {
            System.out.println("SKS harus antara 1 sampai 4");
            return;
        }
        this.sks = sks;
    }

    public void tampilkanInfo() {
        System.out.println("Kode: " + kode);
        System.out.println("Nama Mata Kuliah: " + namaMatkul);
        System.out.println("SKS: " + sks);
    }
}
