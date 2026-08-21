/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.percentages1;

/**
 *
 * @author OEM
 */
public class PERCENTAGES1 {

    public static void main(String[] args) {
        double num1 = 2.0;
        double num2 = 5.0;
        computepercent(num1, num2);
    }
        public static void computepercent(double first,double second){
                {
                    double percentage = (first/second)*100;
                   System.out.println(first + " is " + percentage + " percent of " + second);   
                   
                }
        }
}
