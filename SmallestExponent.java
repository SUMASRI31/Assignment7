package com.codegnan.Assignment7;

import java.util.Scanner;

public class SmallestExponent {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		        Scanner sc = new Scanner(System.in);
		        int N = sc.nextInt();
		        int K = sc.nextInt();
		        
		        int i = 1;
		        long power = K;  // Use long to avoid overflow for bigger powers
		        
		        while (power < N) {
		            power *= K;
		            i++;
		        }
		        
		        System.out.println(i);
		        sc.close();
		    }
		


	}


