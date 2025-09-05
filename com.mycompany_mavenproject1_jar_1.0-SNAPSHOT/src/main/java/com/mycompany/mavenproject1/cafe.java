/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/File.java to edit this template
 */
package com.mycompany.mavenproject1;
import java.util.Scanner;

/**
 *
 * @author CL3-PC19
 */
public class cafe {

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        // TODO code application logic here
        System.out.println("hotdog[1] - 10");
        System.out.println("egg[2] - 12");
        System.out.println("hotdog[3] - 20");
        
        Scanner input = new Scanner(System.in);
        System.out.println("Enter Order:");
        int order = input.nextInt();
        System.out.println("Enter quntity:");
        int quantity = input.nextInt();
        int total = 0;
        
        if(order == 1) {
            total = quantity * 10;
        } else if(order == 2) {
            total = quantity * 12;
        }else if(order == 3) {
            total = quantity * 20;
        }
        
        System.out.println("Total:" + total);
        int change = -1;
        while (change <= -1) {
            System.out.println("Enter Payment:");
            int payment = input.nextInt();
            change = payment - total;
        }
        if (change >= 0) {
            System.out.println("Change:"+change);
        }
    }
}
