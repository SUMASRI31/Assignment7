package com.codegnan.Assignment7;

import java.util.Scanner;

public class SumOfDigits {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		        Scanner sc = new Scanner(System.in);
		        int num = sc.nextInt();   // Input number
		        int sum = 0;

		        // Calculate sum of digits
		        while (num > 0) {
		            sum += num % 10;  // Add last digit
		            num /= 10;        // Remove last digit
		        }

		        System.out.println(sum);  // Output the sum
		        sc.close();
		    }
		


	}


