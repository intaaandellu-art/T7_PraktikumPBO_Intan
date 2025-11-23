/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package praktikum7;
/**
 *
 * @author intan
 */
public class keliling_persegipanjang {
    public static int hitungKeliling(int panjang, int lebar) {
        return 2 * (panjang + lebar);
    }
    public static void main(String[] args) {
         int p = 6, l = 4;
        int keliling = hitungKeliling(p, l);
        System.out.println("Keliling persegi panjang = " + keliling);
        
    }
    
}
