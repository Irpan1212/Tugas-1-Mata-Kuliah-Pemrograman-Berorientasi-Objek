/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.bekawan;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author muham
 */

// Class ManajemenGaji
// Class ManajemenGaji
class ManajemenGaji {
    private List<Karyawan> karyawanList;
    
    // Constructor
    public ManajemenGaji() {
        karyawanList = new ArrayList<>();
    }
    
    // Method untuk menambah karyawan ke list
    public void tambahKaryawan(Karyawan karyawan) {
        karyawanList.add(karyawan);
    }
    
    // Method tampilkanTotalGaji() dengan Polymorphism dan format tabel
    public void tampilkanTotalGaji() {
        System.out.println("=".repeat(70));
        System.out.println("               RINCIAN GAJI KARYAWAN UMKM KOPI BEKAWAN");
        System.out.println("=".repeat(70));
        System.out.printf("| %-3s | %-15s | %-12s | %-15s | %-12s |\n", 
                         "No", "Nama", "Tipe", "NIP", "Gaji");
        System.out.println("=".repeat(70));
        
        int no = 1;
        double totalSeluruhGaji = 0;
        
        for (Karyawan k : karyawanList) {
            String tipe = (k instanceof KaryawanKontrak) ? "Kontrak" : "Paruh Waktu";
            double gaji = k.hitungGaji();
            totalSeluruhGaji += gaji;
            
            // Format gaji dengan pemisah ribuan
            String gajiFormatted = String.format("Rp %,10.2f", gaji);
            
            System.out.printf("| %-3d | %-15s | %-12s | %-15s | %-12s |\n", 
                            no, k.getNama(), tipe, k.getNip(), gajiFormatted);
            no++;
        }
        
        System.out.println("=".repeat(70));
        System.out.printf("| %-45s | %-12s |\n", "TOTAL SELURUH GAJI:", String.format("Rp %,10.2f", totalSeluruhGaji));
        System.out.println("=".repeat(70));
    }
    
    // Method tambahan untuk menampilkan detail per karyawan (PERBAIKI AKSES ATRIBUT)
    public void tampilkanDetailGaji() {
        System.out.println("\n" + "=".repeat(80));
        System.out.println("                  DETAIL PERHITUNGAN GAJI KARYAWAN");
        System.out.println("=".repeat(80));
        
        for (Karyawan k : karyawanList) {
            if (k instanceof KaryawanKontrak) {
                KaryawanKontrak kk = (KaryawanKontrak) k;
                System.out.println("Nama          : " + kk.getNama());
                System.out.println("NIP           : " + kk.getNip());
                System.out.println("Alamat        : " + kk.getAlamat());
                System.out.println("Tipe          : Karyawan Kontrak");
                System.out.println("Gaji Pokok    : Rp " + String.format("%,d", kk.getGajiPokok())); // Gunakan getter
                System.out.println("Bonus Proyek  : Rp " + String.format("%,d", kk.getBonusProyek())); // Gunakan getter
                System.out.println("Total Gaji    : Rp " + String.format("%,.2f", kk.hitungGaji()));
                System.out.println("-".repeat(80));
            } else if (k instanceof KaryawanPartTime) {
                KaryawanPartTime kpt = (KaryawanPartTime) k;
                System.out.println("Nama          : " + kpt.getNama());
                System.out.println("NIP           : " + kpt.getNip());
                System.out.println("Alamat        : " + kpt.getAlamat());
                System.out.println("Tipe          : Karyawan Part Time");
                System.out.println("Jam Kerja     : " + kpt.getJamKerja() + " jam"); // Gunakan getter
                System.out.println("Tarif per Jam : Rp " + String.format("%,d", kpt.getTarifPerJam())); // Gunakan getter
                System.out.println("Total Gaji    : Rp " + String.format("%,.2f", kpt.hitungGaji()));
                System.out.println("-".repeat(80));
            }
        }
    }
}