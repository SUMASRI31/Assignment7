package com.codegnan.Assignment7;

import java.util.Scanner;

public class SingleDigitNumerology {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		        Scanner sc = new Scanner(System.in);
		        int N = sc.nextInt();

		        while (N > 9) {  // Repeat until single digit
		            N = sumOfDigits(N);
		        }

		        System.out.println(N);
		        sc.close();
		    }

		    // Helper method to sum digits of a number
		    public static int sumOfDigits(int num) {
		        int sum = 0;
		        while (num > 0) {
		            sum += num % 10;
		            num /= 10;
		        }
		        return sum;
		    }
		


	}


