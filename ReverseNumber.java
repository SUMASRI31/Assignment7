package com.codegnan.Assignment7;

import java.util.Scanner;

public class ReverseNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		        Scanner sc = new Scanner(System.in);
		        int num = sc.nextInt();

		        int reversed = 0;
		        while (num > 0) {
		            reversed = reversed * 10 + num % 10;
		            num /= 10;
		        }

		        System.out.println(reversed);
		        sc.close();
		    }
		


	}


