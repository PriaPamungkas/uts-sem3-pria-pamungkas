package com.uts.entity;

public class User {
    private String nama;
    private String email;
    private String alamat;
    private String noHP;

    public User(String nama, String email, String alamat, String noHP) {
        this.nama = nama;
        this.email = email;
        this.alamat = alamat;
        this.noHP = noHP;
    }

    public void tampilkanInfo() {
        System.out.println("Nama: " + nama);
        System.out.println("E-mail: " + email);
        System.out.println("Alamat: " + alamat);
        System.out.println("No Hp: " + noHP);
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        if (nama == null || nama.isEmpty()) {
            System.out.println("Nama tidak boleh kosong");
            return;
        }
        this.nama = nama;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        if (email == null || !email.contains("@")) {
            System.out.println("Email harus mengandung karakter '@'");
            return;
        }
        this.email = email.trim();
    }

    public String getAlamat() {
        return alamat;
    }

    public void setAlamat(String alamat) {
        if (alamat == null || alamat.isEmpty()) {
            System.out.println("Alamat tidak boleh kosong");
            return;
        }
        this.alamat = alamat;
    }

    public String getNoHP() {
        return noHP;
    }

    public void setNoHP(String noHP) {
        if (noHP == null) {
            System.out.println("No HP tidak boleh kosong");
            return;
        }

        if (noHP.length() < 10) {
            System.out.println("No HP minimal 10 digit");
            return;
        }
        this.noHP = noHP;
    }
}
