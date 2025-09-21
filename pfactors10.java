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
public class pfactors10 {
     public static void main(String[] args) {
         Scanner Sc= new Scanner(System.in);
         System.out.println("Enter the number whose factors are to be printed");
         int n= Sc.nextInt();
         System.out.println("The factors of "+n+" are");
         for(int i=1; i<=n/2; i++){
             if (n%i==0){
                 System.out.println(i);
             }
         } 
     }
}
