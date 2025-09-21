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
public class multtabten3 {
    public static void main(String[] args) {
        Scanner Sc= new Scanner (System.in);
        System.out.println("Enter the number you want to print the table of");
        double a= Sc.nextDouble();
        for (int i=1; i<= 10; i++){
            System.out.println(a+" x " +i+ "= "+ (a*i) );
        }
    } 
}

