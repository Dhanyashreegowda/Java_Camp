package com.dhanya;
import java.util.Scanner;

public class Sum {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the first num ");
        int num1 = input.nextInt();
        System.out.println("Enter the second num ");
        int num2 = input.nextInt();
        int num3 = num1 + num2 ;
        System.out.println("The sum of above num is:" + num3);
    }
}
