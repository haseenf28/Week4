/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.week4;

/**
 *
 * @author HP
 */
import java.util.Scanner;
public class divtwotillten5 {
    public static void main(String[] args) {
       Scanner Sc= new Scanner (System.in);
        System.out.println("Enter the number");
       int n= Sc.nextInt();
       for (int i= 0; i<=n; i++){
           n=n/2;
           if (n>10)
            System.out.println("The result is "+n+" and is greater than 10.");
       }
    }
}
