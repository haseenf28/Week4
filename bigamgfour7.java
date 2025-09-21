/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.week4;

/**
 *
 * @author HP
 */
public class bigamgfour7 {
     public static void main(String[] args) {
         double a=23.4, b=29, c=57.32, d=89;
        double big;
        if (a>b && a>c && a>d){
            big= a;
        }
        else if (b>c && b>d && b>a){
            big= a;
        }
        else if (c>b && c>d && c>a){
            big= a;
        }
        else{
            big= d;
        }
         System.out.println("The greatest number is "+big);
     
     }
}
