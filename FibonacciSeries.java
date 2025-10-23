

package com.codegnan.Assignment7;

import java.util.Scanner;

public class FibonacciSeries {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		        Scanner sc = new Scanner(System.in);
		        int n = sc.nextInt();

		        int a = 0, b = 1;

		        for (int i = 0; i < n; i++) {
		            System.out.print(a);
		            if (i != n - 1) System.out.print(" ");

		            int next = a + b;
		            a = b;
		            b = next;
		        }

		        sc.close();
		    }
		


	}


