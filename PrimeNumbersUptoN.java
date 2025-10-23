package com.codegnan.Assignment7;

import java.util.Scanner;

public class PrimeNumbersUptoN {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		        Scanner sc = new Scanner(System.in);
		        int N = sc.nextInt();

		        int sum = 0;
		        for (int i = 2; i <= N; i++) {
		            if (isPrime(i)) {
		                sum += i;
		            }
		        }

		        System.out.println(sum);
		        sc.close();
		    }

		    // Helper method to check if a number is prime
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

		
		       

	

