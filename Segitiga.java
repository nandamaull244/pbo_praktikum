/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pbo_praktikum;

/**
 *
 * @author nanda
 */
public class Segitiga {
       double a,b;
       
       public Segitiga(double a, double b){
           this.a = a;
           this.b = b;
       }
       
       
       public void LuasSegitiga(){
           double luas = 0.5 * a * b;
           System.out.println("Luas segitiga nya adalah : " + luas);
       }
       
       public void Phytagoras(){
           double c = Math.sqrt((a*a) + (b*b));
           double keliling = a + b + c;
           System.out.println("Sisi miring (c) = "+ c);
           System.out.println("Keliling segitiga = "+ keliling);
       }
     
}
