package com.javatech.io.Data_Structures_and_Algorithms;

public class Basic_Math {

	// Count Digit		
		public static int countDigit(int n) {
			int count=0;
			while(n>0) {
				 count++;
				 n=n/10;
			}
			return count;
	}
		public static void main(String[] args) {
			int n=20;
			int result =countDigit(n);
			System.out.println(result);
		}

}
