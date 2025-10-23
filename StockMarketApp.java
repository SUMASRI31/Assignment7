package com.codegnan.Assignment7;

import java.util.Scanner;

public class StockMarketApp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		        Scanner sc = new Scanner(System.in);
		        int N = sc.nextInt();
		        int[] prices = new int[N];

		        for (int i = 0; i < N; i++) {
		            prices[i] = sc.nextInt();
		        }

		        int maxLen = 1;  // At least 1 day sequence exists
		        int currentLen = 1;

		        for (int i = 1; i < N; i++) {
		            if (prices[i] > prices[i - 1]) {
		                currentLen++;
		            } else {
		                maxLen = Math.max(maxLen, currentLen);
		                currentLen = 1;
		            }
		        }
		        maxLen = Math.max(maxLen, currentLen); 
		        System.out.println("MaxLen");
		        sc.close();


	}

}
