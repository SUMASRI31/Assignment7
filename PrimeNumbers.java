package com.codegnan.Assignment7;

import java.util.Scanner;

public class PrimeNumbers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		        Scanner sc = new Scanner(System.in);
		        int n = sc.nextInt();

		        for (int i = 2; i <= n; i++) {
		            if (isPrime(i)) {
		                System.out.print(i + " ");
		            }
		        }
		        sc.close();
		    }

		    // Function to check if a number is prime
		    public static boolean isPrime(int num) {
		        if (num <= 1) return false;
		        if (num == 2) return true;
		        if (num % 2 == 0) return false;

		        for (int i = 3; i <= Math.sqrt(num); i += 2) {
		            if (num % i == 0) return false;
		        }
		        return true;
		    }
		


	}


