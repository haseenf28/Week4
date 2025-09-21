/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.week4;

/**
 *
 * @author HP
 */
public class largestathree2 {
    public static void main(String[] args) {
        double a= 11, b=13, c=15;
        double big;
        if (a>b && a>c){
            big= a;
        }
        else if (b>a && b>c){
            big= b;
        }
        else{
            big=c;
        }
        System.out.println("The greatest number is " +big);
    }
}
