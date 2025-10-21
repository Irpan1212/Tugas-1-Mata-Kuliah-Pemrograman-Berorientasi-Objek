/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.bekawan;

/**
 *
 * @author muham
 */
// Subclass KaryawanKontrak (Inheritance)
class KaryawanKontrak extends Karyawan {
    private int gajiPokok;
    private int bonusProyek;
    
    // Constructor
    public KaryawanKontrak(String nama, String nip, String alamat, int gajiPokok, int bonusProyek) {
        super(nama, nip, alamat);
        this.gajiPokok = gajiPokok;
        this.bonusProyek = bonusProyek;
    }
    
    // Override method hitungGaji() untuk Polymorphism
    @Override
    public double hitungGaji() {
        return gajiPokok + bonusProyek;
    }
    
    // Getter untuk atribut
    public int getGajiPokok() {
        return gajiPokok;
    }
    
    public int getBonusProyek() {
        return bonusProyek;
    }
}