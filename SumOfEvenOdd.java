package com.codegnan.Assignment7;

import java.util.Scanner;

public class SumOfEvenOdd {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		        Scanner sc = new Scanner(System.in);
		        int n = sc.nextInt();

		        int sumEven = 0, sumOdd = 0;
		        for (int i = 1; i <= n; i++) {
		            if (i % 2 == 0) sumEven += i;
		            else sumOdd += i;
		        }

		        System.out.println("Sum of even numbers: " + sumEven);
		        System.out.println("Sum of odd numbers: " + sumOdd);

		        sc.close();
		    }
		}

		