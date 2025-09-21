/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.week4;

/**
 *
 * @author HP
 */
public class leapyear9 {
     public static void main(String[] args) {
         int y= 2003;
         if (y%4==0 && y%100!=0){
             System.out.println("The year "+y+ " is a leap year.");
         }
         else if (y%400==0){
             System.out.println("The year "+y+ " is a leap year.");
         }
         else{
             System.out.println("The year "+y+ " is not a leap year.");
         }
     }
}
