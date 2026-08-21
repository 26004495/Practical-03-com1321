/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.percentage2;

import java.util.Scanner;

/**
 *
 * @author OEM
 */
public class PERCENTAGE2 {

      public static void main(String[] args) {
       Scanner input = new Scanner(System.in);
       System.out.println("Enter the first Number : ");
       double num1 = input.nextDouble();
        input.nextLine();
       System.out.println("Enter the second Number :");
       double num2 = input.nextDouble();
        input.nextLine();
       computepercent(num1 ,num2 );
       input.close();
    }
     public static void computepercent(double first,double second){
         if(second == 0)
                {
                    System.out.println("Cannot divide by zero");
                }
                    double percentage = (first/second)*100;
                   System.out.println(first + " is " + percentage + " % of " + second);   
                }  
    }

