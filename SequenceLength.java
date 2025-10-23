package com.codegnan.Assignment7;

import java.util.Scanner;

public class SequenceLength {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		        Scanner sc = new Scanner(System.in);
		        long N = sc.nextLong(); // Using long to avoid overflow for larger values
		        int length = 1; // Starting number is counted

		        while (N != 1) {
		            if (N % 2 == 0) {
		                N /= 2;
		            } else {
		                N = 3 * N + 1;
		            }
		            length++;
		        }

		        System.out.println(length);
		        sc.close();
		    }
		


	}


