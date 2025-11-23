/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package praktikum7;

/**
 *
 * @author intan
 */
public class Tebak_TanggalLahir {
    public static int gabungAngka(int bulan, int tanggal) {
        return bulan * 100 + tanggal;
    }
    public static void main(String[] args) {
        int bulan = 2; // Januari
        int tanggal = 14;
        int hasil = gabungAngka(bulan, tanggal);
        System.out.println("Hasil: " + hasil);
        
    }
    
}
