/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package praktikum7;
/**
 *
 * @author intan
 */
public class Mekanisme {
        String nama;
    int umur;

    void tampilkanData() {
        System.out.println("Nama: " + nama);
        System.out.println("Umur: " + umur);
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
               Mekanisme objek1 = new Mekanisme();
        objek1.nama = "Intan";
        objek1.umur = 20;
        objek1.tampilkanData();
       
        
    }
    
}

//Penjelasan: Kelas adalah blueprint dari objek. 
//Saat kita membuat objek dari kelas, kita membuat "instance" 
//yang memiliki atribut dan perilaku sesuai dengan definisi kelas.
