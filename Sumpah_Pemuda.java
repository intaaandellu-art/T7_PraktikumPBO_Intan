/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package praktikum7;

/**
 *
 * @author intan
 */
public class Sumpah_Pemuda {
    String kalimatUtama;

    public Sumpah_Pemuda() {
        this.kalimatUtama = "Kami putra dan putri Indonesia";
    }
        public void tampilkanSumpah() {
        System.out.println(kalimatUtama);
        System.out.println("1. Bertumpah darah yang satu, tanah air Indonesia.");
        System.out.println("2. Berbangsa yang satu, bangsa Indonesia.");
        System.out.println("3. Menjunjung bahasa persatuan, bahasa Indonesia.");
    }
    
    public static void main(String[] args) {
        Sumpah_Pemuda sumpah = new Sumpah_Pemuda();
        sumpah.tampilkanSumpah();
    }
}
