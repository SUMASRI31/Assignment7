package com.codegnan.Assignment7;

import java.util.Scanner;

public class TriangularNumberGenerator {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		        Scanner sc = new Scanner(System.in);
		        int N = sc.nextInt();

		        int i = 1;
		        int triangular = (i * (i + 1)) / 2;

		        while (triangular <= N) {
		            System.out.print(triangular + " ");
		            i++;
		            triangular = (i * (i + 1)) / 2;
		        }

		        sc.close();
		    }
		

	}


