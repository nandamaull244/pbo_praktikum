/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pbo_praktikum;

/**
 *
 * @author nanda
 */
public class Cahaya {
    public static void main(String[] args) {
        double jarakBulan = 384400;
        double jarakMatahari = 152100000;
        double kecepatanCahaya = 300000;
        
        double wBulan = jarakBulan / kecepatanCahaya;
        double wMatahari = jarakMatahari / kecepatanCahaya;
        
        System.out.println("Waktu tempuh cahaya ke bulan : " + wBulan + " detik");
        System.out.println("Waktu tempuh cahaya ke matahari : " + wMatahari + " detik");
    }
    
}
