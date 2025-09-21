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
public class eventoN8 {
     public static void main(String[] args) {
         Scanner Sc= new Scanner (System.in);
         System.out.println("Enter the number N.");
         int N= Sc.nextInt();
         int sum= 0, i;
         for (i=1 ; i <=N; i++){
             if (i%2==0){
                 sum= sum+i;
             }
         }
         System.out.println("The sum of even numbers from 1 to "+N+ " is " +sum);
     }
}
