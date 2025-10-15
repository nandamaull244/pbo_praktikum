/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pbo_praktikum;

/**
 *
 * @author nanda
 */
public class Suhu {
    public static void main(String[] args) {
        double C = 10;
        double F = 15;
        double R = 5;

        //a celcius ke fahrenheit dan sebaliknyaa
        double CkeF = (C * 9 / 5) + 32;
        double FkeC = (F - 32) * 5 / 9;

        // b celcius ke ramur dan sebaliknya
        double CkeR = C * 4 / 5;
        double RkeC = R * 5 / 4;

        // c. ahrenheit ke Reamur dan sebaliknya
        double FkeR = (F - 32) * 4 / 9;
        double RkeF = (R * 9 / 4) + 32;

        System.out.println("C ke F : " + CkeF);
        System.out.println("F ke C : " + FkeC);
        System.out.println("C ke R : " + CkeR);
        System.out.println("R ke C : " + RkeC);
        System.out.println("F ke R : " + FkeR);
        System.out.println("R ke F : " + RkeF);
    }
}
