package com.mycompany.tugaspbo1;
import com.mycompany.tugaspbo1.akademis.MataKuliah;

public class TugasPBO1 {
    public static void main(String[] args) {
       
        Mahasiswa mhs1 = new Mahasiswa("2410020081", "Febry", 3.80, 4);

        System.out.println("=== DATA MAHASISWA ===");
        mhs1.tampilData();

        System.out.println("\n=== DATA MATA KULIAH ===");

        
        MataKuliah mk1 = new MataKuliah("SI101", "Pemrograman Berbasis Objek");

        mk1.tampilMk();
        System.out.println();
    }
}