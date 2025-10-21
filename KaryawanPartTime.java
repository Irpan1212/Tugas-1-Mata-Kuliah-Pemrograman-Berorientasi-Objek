/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.bekawan;

/**
 *
 * @author muham
 */
 // Subclass KaryawanPartTime (Inheritance)
class KaryawanPartTime extends Karyawan {
    private int jamKerja;
    private int tarifPerJam;
    
    // Constructor
    public KaryawanPartTime(String nama, String nip, String alamat, int jamKerja, int tarifPerJam) {
        super(nama, nip, alamat);
        this.jamKerja = jamKerja;
        this.tarifPerJam = tarifPerJam;
    }
    
    // Override method hitungGaji() untuk Polymorphism
    @Override
    public double hitungGaji() {
        return jamKerja * tarifPerJam;
    }
    
    // Getter untuk atribut
    public int getJamKerja() {
        return jamKerja;
    }
    
    public int getTarifPerJam() {
        return tarifPerJam;
    }
}