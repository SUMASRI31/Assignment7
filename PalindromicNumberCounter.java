package com.codegnan.Assignment7;

import java.util.Scanner;

public class PalindromicNumberCounter {

	
		// TODO Auto-generated method stub
		
		    public static boolean isPalindrome(int num) {
		        int original = num;
		        int reversed = 0;
		        
		        while (num > 0) {
		            int digit = num % 10;
		            reversed = reversed * 10 + digit;
		            num /= 10;
		        }
		        
		        return original == reversed;
		    }

		    public static void main(String[] args) {
		        Scanner sc = new Scanner(System.in);
		        int N = sc.nextInt();
		        sc.close();
		        
		        int count = 0;
		        int i = 1;
		        
		        while (i <= N) {
		            if (isPalindrome(i)) {
		                count++;
		            }
		            i++;
		        }
		        
		        System.out.println(count);
		    }
		}

		       