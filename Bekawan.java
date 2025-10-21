/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.bekawan;

// Main Class untuk Testing
public class Bekawan {
    public static void main(String[] args) {
        // Membuat objek ManajemenGaji
        ManajemenGaji manajemen = new ManajemenGaji();

        // Data Karyawan Kontrak
        KaryawanKontrak kontrak1 = new KaryawanKontrak("Danial Hirzan", "K001", "Berau", 6500000, 1800000);
        manajemen.tambahKaryawan(kontrak1);

        KaryawanKontrak kontrak2 = new KaryawanKontrak("Dimas Aji Mukti", "K002", "Sambutan", 6500000, 1400000);
        manajemen.tambahKaryawan(kontrak2);

        KaryawanKontrak kontrak3 = new KaryawanKontrak("Chaesarrio", "K003", "Haryono", 6500000, 1400000);
        manajemen.tambahKaryawan(kontrak3);

        KaryawanKontrak kontrak4 = new KaryawanKontrak("Muhamad Irpan", "K004", "Tarakan", 6500000, 2000000);
        manajemen.tambahKaryawan(kontrak4);

        // Data Karyawan Part Time
        KaryawanPartTime parttime1 = new KaryawanPartTime("Ryesti", "P001", "Balikpapan", 20, 65000);
        manajemen.tambahKaryawan(parttime1);
        
        KaryawanPartTime partTime2 = new KaryawanPartTime("Chealseaa", "P002", "Tenggarong", 18, 65000);
        manajemen.tambahKaryawan(partTime2);

        // Memanggil tampilkanTotalGaji() untuk bukti Polymorphism
        manajemen.tampilkanTotalGaji();
        
        // Tampilkan detail perhitungan gaji
        manajemen.tampilkanDetailGaji();
    }
}