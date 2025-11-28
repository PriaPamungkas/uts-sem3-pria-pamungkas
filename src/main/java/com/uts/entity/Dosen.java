package com.uts.entity;

public class Dosen extends User {
    private String nidn;
    private String mataKuliahAjar;

    public Dosen(String nama, String email, String alamat, String noHP, String nidn, String mataKuliahAjar) {
        super(nama, email, alamat, noHP);
        this.nidn = nidn;
        this.mataKuliahAjar = mataKuliahAjar;
    }

    @Override
    public void tampilkanInfo(){
        super.tampilkanInfo();
        System.out.println("NIDN: " + nidn);
        System.out.println("Mengajar Mata Kuliah: " + mataKuliahAjar);
    }

    public String getNidn() {
        return nidn;
    }

    public void setNidn(String nidn) {
        if (nidn == null) {
            System.out.println("NIDN tidak boleh null");
            return;
        }

        if (!nidn.matches("^D\\d+$")) {
            System.out.println("NIDN harus diawali huruf besar 'D' diikuti angka (contoh: D98765)");
            return;
        }
        this.nidn = nidn;
    }

    public String getMataKuliahAjar() {
        return mataKuliahAjar;
    }

    public void setMataKuliahAjar(String mataKuliahAjar) {
        if (mataKuliahAjar == null || mataKuliahAjar.isEmpty()) {
            System.out.println("Mata kuliah ajar tidak boleh kosong");
            return;
        }
        this.mataKuliahAjar = mataKuliahAjar;
    }

    public void mengajar() {
        System.out.println("Dosen " + getNama() +  " sedang mengajar mata kuliah " + mataKuliahAjar);
    }
}
