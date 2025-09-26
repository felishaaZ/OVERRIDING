/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package overriding;

/**
 *
 * @author msi 14
 */
public class Main {
    public static void main(String [] args){
        Lingkaran l = new Lingkaran(14);
        l.hitungLuas();
        l.hitungKeliling();
        l.tampilData();
        
        System.out.println("-----------------");
        
        SegitigaSamaKaki sg = new SegitigaSamaKaki(8, 3);
        sg.hitungLuas();
        sg.hitungKeliling();
        sg.tampilData();
        
        System.out.println("-----------------");
        
        SegiEmpat se = new SegiEmpat(5, 8);
        se.hitungLuas();
        se.hitungKeliling();
        se.hitngDiagonal();
        se.tampilData();
    }
}
