package com.codegnan.Assignment7;

import java.util.Scanner;

public class Factorial {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		        Scanner sc = new Scanner(System.in);
		        int n = sc.nextInt();
		        long fact = 1;

		        // Factorial of 0 is 1, so this works for n=0 as well
		        for (int i = 1; i <= n; i++) {
		            fact *= i;
		        }

		        System.out.println(fact);
		        sc.close();
		    }
		


	}


