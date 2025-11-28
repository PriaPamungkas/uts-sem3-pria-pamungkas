package com.uts;

import com.uts.entity.Dosen;
import com.uts.entity.Mahasiswa;
import com.uts.entity.MataKuliah;

public class Main {
    public static void main(String[] args) {
        // === 1. Buat objek ===
        MataKuliah mk1 = new MataKuliah("MK001", "Pemrograman Berorientasi Objek", 3);
        MataKuliah mk2 = new MataKuliah("MK002", "Rekayasa Perangkat Lunak", 3);

        Mahasiswa mahasiswa = new Mahasiswa(
                "Budi Santoso",
                "budi.santoso@mail.com",
                "Jl. Merdeka No. 10",
                "0812-3456-7890",
                "M12345",
                "Teknik Informatika",
                3.75
        );

        Dosen dosen = new Dosen(
                "Dr. Siti Aminah",
                "siti.aminah@mail.ac.id",
                "Jl. Sudirman No. 5",
                "+62 812-0000-1111",
                "D98765",
                mk1.getNamaMatkul()
        );

        // === 2. Tampilkan info awal semua objek ===
        System.out.println("=== INFO AWAL ===\n");

        System.out.println(">> Mata Kuliah 1");
        mk1.tampilkanInfo();
        System.out.println();

        System.out.println(">> Mata Kuliah 2");
        mk2.tampilkanInfo();
        System.out.println();

        System.out.println(">> Mahasiswa");
        mahasiswa.tampilkanInfo();
        System.out.println();

        System.out.println(">> Dosen");
        dosen.tampilkanInfo();
        System.out.println();

        // === 3. Interaksi sederhana ===
        System.out.println("=== INTERAKSI ===\n");
        System.out.println("-- Mahasiswa mengambil mata kuliah (contoh):");
        mahasiswa.ambilMataKuliah(mk2);
        System.out.println();

        System.out.println("-- Dosen mengajar (contoh):");
        dosen.mengajar();
        System.out.println();

        // === 4. Validasi: tampilkan sebelum & sesudah untuk setiap objek ===
        System.out.println("=== VALIDASI SEMUA OBJEK ===\n");

        // ---------- VALIDASI MAHASISWA (sebagai User) ----------
        System.out.println(">> VALIDASI MAHASISWA (User)");
        System.out.println("-- Data sebelum validasi (Mahasiswa):");
        mahasiswa.tampilkanInfo();
        System.out.println();

        // setNama: gagal lalu berhasil
        System.out.println("-- Coba setNama(\"\")  [diharapkan gagal]");
        mahasiswa.setNama(""); // gagal -> internal println (sesuai setter)
        System.out.println("Data setelah coba setNama(\"\"):");
        System.out.println("Nama: " + mahasiswa.getNama()); // harus tetap Budi Santoso
        System.out.println();

        System.out.println("-- Set nama valid: setNama(\"Andi\")");
        mahasiswa.setNama("Andi");
        System.out.println("Data setelah setNama(\"Andi\"):");
        System.out.println("Nama: " + mahasiswa.getNama());
        System.out.println();

        // setEmail: gagal lalu berhasil
        System.out.println("-- Coba setEmail(\"salahformat\")  [diharapkan gagal]");
        mahasiswa.setEmail("salahformat");
        System.out.println("Email sekarang: " + mahasiswa.getEmail());
        System.out.println();

        System.out.println("-- Set email valid: setEmail(\"andi@example.com\")");
        mahasiswa.setEmail("andi@example.com");
        System.out.println("Email sekarang: " + mahasiswa.getEmail());
        System.out.println();

        // setAlamat: gagal lalu berhasil
        System.out.println("-- Coba setAlamat(\"\")  [diharapkan gagal]");
        mahasiswa.setAlamat("");
        System.out.println("Alamat sekarang: " + mahasiswa.getAlamat());
        System.out.println();

        System.out.println("-- Set alamat valid: setAlamat(\"Jl. Kenangan No. 12\")");
        mahasiswa.setAlamat("Jl. Kenangan No. 12");
        System.out.println("Alamat sekarang: " + mahasiswa.getAlamat());
        System.out.println();

        // setNoHP: gagal (exception) lalu berhasil
        System.out.println("-- Coba setNoHP(\"12345\")  [diharapkan gagal -> exception]");
        try {
            mahasiswa.setNoHP("12345");
        } catch (IllegalArgumentException ex) {
            System.out.println("Exception: " + ex.getMessage());
        }
        System.out.println("NoHP sekarang: " + mahasiswa.getNoHP());
        System.out.println();

        System.out.println("-- Set noHP valid: setNoHP(\"081234567890\")");
        try {
            mahasiswa.setNoHP("081234567890");
        } catch (IllegalArgumentException ex) {
            System.out.println("Exception saat setNoHP valid: " + ex.getMessage());
        }
        System.out.println("NoHP sekarang: " + mahasiswa.getNoHP());
        System.out.println();

        // ---------- VALIDASI MATA KULIAH ----------
        System.out.println(">> VALIDASI MATA KULIAH");
        MataKuliah mkTest = new MataKuliah("MK100", "Algoritma", 3);

        System.out.println("-- Data sebelum validasi (mkTest):");
        mkTest.tampilkanInfo();
        System.out.println();

        // setKode: gagal lalu berhasil
        System.out.println("-- Coba setKode(\"SALAH\")  [diharapkan gagal]");
        mkTest.setKode("SALAH");
        System.out.println("Kode sekarang: " + mkTest.getKode());
        System.out.println();

        System.out.println("-- Set kode valid: setKode(\"MK999\")");
        mkTest.setKode("MK999");
        System.out.println("Kode sekarang: " + mkTest.getKode());
        System.out.println();

        // setNamaMatkul: gagal lalu berhasil
        System.out.println("-- Coba setNamaMatkul(\"\")  [diharapkan gagal]");
        mkTest.setNamaMatkul("");
        System.out.println("Nama Matkul sekarang: " + mkTest.getNamaMatkul());
        System.out.println();

        System.out.println("-- Set nama matkul valid: setNamaMatkul(\"Struktur Data\")");
        mkTest.setNamaMatkul("Struktur Data");
        System.out.println("Nama Matkul sekarang: " + mkTest.getNamaMatkul());
        System.out.println();

        // setSks: gagal lalu berhasil
        System.out.println("-- Coba setSks(0)  [diharapkan gagal]");
        mkTest.setSks(0);
        System.out.println("SKS sekarang: " + mkTest.getSks());
        System.out.println();

        System.out.println("-- Coba setSks(5)  [diharapkan gagal]");
        mkTest.setSks(5);
        System.out.println("SKS sekarang: " + mkTest.getSks());
        System.out.println();

        System.out.println("-- Set SKS valid: setSks(3)");
        mkTest.setSks(3);
        System.out.println("SKS sekarang: " + mkTest.getSks());
        System.out.println();

        // ---------- VALIDASI MAHASISWA (khusus atribut mahasiswa) ----------
        System.out.println(">> VALIDASI ATRIBUT KHUSUS MAHASISWA");
        System.out.println("-- NIM sebelum: " + mahasiswa.getNim());
        System.out.println("Coba setNim(\"12345\")  [diharapkan gagal]");
        mahasiswa.setNim("12345");
        System.out.println("NIM sekarang: " + mahasiswa.getNim());
        System.out.println();

        System.out.println("Set NIM valid: setNim(\"M54321\")");
        mahasiswa.setNim("M54321");
        System.out.println("NIM sekarang: " + mahasiswa.getNim());
        System.out.println();

        System.out.println("-- Jurusan sebelum: " + mahasiswa.getJurusan());
        System.out.println("Coba setJurusan(\"\")  [diharapkan gagal]");
        mahasiswa.setJurusan("");
        System.out.println("Jurusan sekarang: " + mahasiswa.getJurusan());
        System.out.println();

        System.out.println("Set jurusan valid: setJurusan(\"Sistem Informasi\")");
        mahasiswa.setJurusan("Sistem Informasi");
        System.out.println("Jurusan sekarang: " + mahasiswa.getJurusan());
        System.out.println();

        System.out.println("-- IPK sebelum: " + mahasiswa.getIpk());
        System.out.println("Coba setIpk(-1)  [diharapkan gagal]");
        mahasiswa.setIpk(-1);
        System.out.println("IPK sekarang: " + mahasiswa.getIpk());
        System.out.println();

        System.out.println("Coba setIpk(5)  [diharapkan gagal]");
        mahasiswa.setIpk(5);
        System.out.println("IPK sekarang: " + mahasiswa.getIpk());
        System.out.println();

        System.out.println("Set IPK valid: setIpk(3.9)");
        mahasiswa.setIpk(3.9);
        System.out.println("IPK sekarang: " + mahasiswa.getIpk());
        System.out.println();

        // ---------- VALIDASI DOSEN ----------
        System.out.println(">> VALIDASI DOSEN");
        Dosen dosenTest = new Dosen(
                "Siti Aminah",
                "siti@uni.ac.id",
                "Jl. Mawar 10",
                "08120001111",
                "D33333",
                "Basis Data"
        );

        System.out.println("-- Data sebelum validasi (Dosen):");
        dosenTest.tampilkanInfo();
        System.out.println();

        System.out.println("Coba setNidn(\"99999\")  [diharapkan gagal]");
        dosenTest.setNidn("99999");
        System.out.println("NIDN sekarang: " + dosenTest.getNidn());
        System.out.println();

        System.out.println("Set NIDN valid: setNidn(\"D12345\")");
        dosenTest.setNidn("D12345");
        System.out.println("NIDN sekarang: " + dosenTest.getNidn());
        System.out.println();

        System.out.println("Coba setMataKuliahAjar(\"\")  [diharapkan gagal]");
        dosenTest.setMataKuliahAjar("");
        System.out.println("Mata Kuliah Ajar sekarang: " + dosenTest.getMataKuliahAjar());
        System.out.println();

        System.out.println("Set Mata Kuliah Ajar valid: setMataKuliahAjar(\"Jaringan Komputer\")");
        dosenTest.setMataKuliahAjar("Jaringan Komputer");
        System.out.println("Mata Kuliah Ajar sekarang: " + dosenTest.getMataKuliahAjar());
        System.out.println();
    }
}