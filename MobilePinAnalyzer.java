package com.codegnan.Assignment7;

import java.util.Scanner;

public class MobilePinAnalyzer {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		        Scanner sc = new Scanner(System.in);
		        int pin = sc.nextInt();  // Input PIN
		        int count = 0;

		        // Count digits
		        while (pin != 0) {
		            pin /= 10;
		            count++;
		        }

		        System.out.println(count);
		        sc.close();
		    }
		


	}


