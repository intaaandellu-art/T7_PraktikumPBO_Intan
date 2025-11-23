/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package praktikum7;

/**
 *
 * @author intan
 */
public class Rekursif_contoh {
        public static void hitungMundur(int n) {
        if(n <= 0) {
            System.out.println("Selesai!");
        } else {
            System.out.println(n);
            hitungMundur(n-1); // Rekursif: method memanggil dirinya sendiri
        }
    }
    public static void main(String[] args) {
         hitungMundur(5);
    }
    
}
