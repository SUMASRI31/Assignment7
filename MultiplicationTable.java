package com.codegnan.Assignment7;

import java.util.Scanner;

public class MultiplicationTable {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		        Scanner sc = new Scanner(System.in);
		        int num = sc.nextInt(); // Input number

		        // Print multiplication table up to 10
		        for (int i = 1; i <= 10; i++) {
		        	 System.out.println(num + " x " + i + " = " + (num * i));
		        }

		        sc.close();
		    }
		


	}


