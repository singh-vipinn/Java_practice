package com.protect;
import java.util.*;

public class FactorialByRecusion {
	static int fact=1;
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number: ");
		int no=sc.nextInt();
		
		FactorialByRecusion obj=new FactorialByRecusion();
		obj.calcfact(no);
		System.out.println("Factorial of +no+ is :"+fact);
	}
	 void calcfact(int no) {
		 if(no>=1) {
			 fact=fact*no;
			 calcfact(no-1);	 
		 }	
	 }
}
