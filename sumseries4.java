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
public class sumseries4 {
    public static void main(String[] args) {
        Scanner Sc= new Scanner (System.in);
        System.out.println("Enter the last number of the series.");
        int n= Sc.nextInt();
        int sum=0;
        for(int i= 1; i<= n; i++){
            sum+=i;
        }
        System.out.println("The sum of the series is "+sum);
    }
}
