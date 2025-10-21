/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.bekawan;

/**
 *
 * @author muham
 */
abstract class Karyawan {
    private String nama;
    private String nip;
    private String alamat;
    // Constructor
    public Karyawan(String nama, String nip, String alamat) {
        this.nama = nama;
        this.nip = nip;
        this.alamat = alamat;
    }
    // Getter methods untuk Encapsulation
    public String getNama() {
        return nama;
    }
    public String getNip() {
        return nip;
    }
    public String getAlamat() {
        return alamat;
    }
    // Abstract method untuk Polymorphism
    public abstract double hitungGaji();
}