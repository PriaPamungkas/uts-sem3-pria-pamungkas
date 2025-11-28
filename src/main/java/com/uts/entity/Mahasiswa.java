package com.uts.entity;

public class Mahasiswa extends User {
    private String nim;
    private String jurusan;
    private double ipk;

    public Mahasiswa(String nama, String email, String alamat, String noHP, String nim, String jurusan, double ipk) {
        super(nama, email, alamat, noHP);
        this.nim = nim;
        this.jurusan = jurusan;
        this.ipk = ipk;
    }

    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.println("NIM: " + nim);
        System.out.println("Jurusan: " + jurusan);
        System.out.println("IPK: " + ipk);
    }

    public String getNim() {
        return nim;
    }

    public void setNim(String nim) {
        if (nim == null) {
            System.out.println("NIM tidak boleh null");
            return;
        }

        if (!nim.matches("^M\\d+$")) {
            System.out.println("NIM harus diawali huruf besar 'M' diikuti angka (contoh: M12345)");
            return;
        }
        this.nim = nim;
    }

    public String getJurusan() {
        return jurusan;
    }

    public void setJurusan(String jurusan) {
        if (jurusan == null || jurusan.isEmpty()) {
            System.out.println("Jurusan tidak boleh kosong");
            return;
        }
        this.jurusan = jurusan;
    }

    public double getIpk() {
        return ipk;
    }

    public void setIpk(double ipk) {
        if (ipk < 0.0 || ipk > 4.0) {
            System.out.println("IPK harus antara 0.00 dan 4.00");
            return;
        }
        this.ipk = ipk;
    }

    public void ambilMataKuliah(MataKuliah mk) {
        System.out.println("Mahasiswa " + getNama() + "mengambil mata kuliah " + mk.getNamaMatkul());
    }
}
