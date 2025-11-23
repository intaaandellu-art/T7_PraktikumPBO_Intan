/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package praktikum7.newpackage1;

/**
 *
 * @author intan
 */
class Civitas {
    String nama;
    String status;
}

class Dosen extends Civitas {
    public Dosen(String nama) {
        this.nama = nama;
        this.status = "Dosen";
    }
}

class Mahasiswa extends Civitas {
    public Mahasiswa(String nama) {
        this.nama = nama;
        this.status = "Mahasiswa";
    }
}
class Staff extends Civitas {
    public Staff(String nama) {
        this.nama = nama;
        this.status = "Staff";
    }
}
public class CivitasAkademik {
    public static void main(String[] args) {
            Dosen dosen1 = new Dosen("Pak Ahmad");
        Mahasiswa mhs1 = new Mahasiswa("Ratna");
        Staff staff1 = new Staff("Bu Siti");

        System.out.println(dosen1.nama + " adalah " + dosen1.status);
        System.out.println(mhs1.nama + " adalah " + mhs1.status);
        System.out.println(staff1.nama + " adalah " + staff1.status);

        System.out.println("Staff merupakan bagian civitas akademika Fakultas Teknik.");
    }
    
}



