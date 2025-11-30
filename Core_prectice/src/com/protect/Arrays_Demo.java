package com.protect;

import java.util.HashSet;

import java.util.Scanner;
import java.util.Set;
import java.util.*;

public class  Arrays_Demo {

//	public static void main(String[] args) {
//		int [] arr= {10,100,10,20,30,40,18,20,234};
//		for(int i=0; i<arr.length;i++) {
//			for(int j=i+1;j<arr.length; j++) {
//				if(arr[i]<arr[j]) {
//					System.out.println("Duplicate element is :"+arr[i]);
//					break;
//				}
//			}
//		}
//
//	}
//	public static void main(String[] args) {
//		Scanner sc=new Scanner(System.in)
//			int age=sc.nextInt();
//			
//			if(age>18) {
//				System.out.println("adult");
//			}else {
//				System.out.println("Not a Adult");
//			}
//	} 
	
//	public static void main(String[] args) {
//		Scanner sc =new Scanner(System.in);
//		int x=sc.nextInt();
//		if(x%2==0) {
//			System.out.println("Number is even number");
//		}else {
//			System.out.println("Number is odd number");
//		}
//	}
	
//	public static void main(String[] args) {
//		Scanner sc=new Scanner(System.in);
//		int button=sc.nextInt();
//		
//		if(button==1) {
//			System.out.println("hello");
//		}else if(button==2) {
//			System.out.println("namaste");
//		}else if(button==3) {
//			System.out.println("bashinga");
//		}else
//		{
//			System.out.println("invalid button");
//		}
//	}
	 
//	public static void main(String[] args) {
//		Scanner sc=new Scanner(System.in);
//		int button=sc.nextInt();
//		
//		switch(button) {
//		case 1:
//			System.out.println("happy");
//			break;
//			
//		case 2:
//			System.out.println("mahashivratri");
//			break;
//			
//		case 3:
//			System.out.println("today is divin night");
//			break;
//			
//		default :
//			System.out.println("invalid enter the day");
//		
//		}
//	}
	
//	public static void main(String[] args) {
//		Scanner sc=new Scanner(System.in);
//		System.out.println("Enter the value of a: ");
//		int a=sc.nextInt();
//		System.out.println("Enter the value of b: ");
//		int b=sc.nextInt();
//		System.out.println("select symbols(+,-,*,/,%): ");
//		String symb=sc.next();
//		int ans;
//		
//		switch(symb)
//		{
//		case "+":
//			ans=a+b;
//			System.out.println("The addition is:"+ans);
//			break;
//		case "-":
//			ans=a-b;
//			System.out.println("The substraction is "+ans);
//			break;
//		case "*": 
//			ans=a*b;
//			System.out.println("The multiplication is "+ans);
//			break;
//		case "/":
//			ans=a/b;
//			System.out.println("The division is "+ans);
//			break;
//		case "%":
//			ans=a%b;
//			System.out.println("The is modulus is "+ans);
//			break;
//		default:
//			System.out.println("invalid inpput is enter");
//			break;
//		}
//		
//		}
	
//	public static void main(String[] args) {
//		int[] arr= {46,76,89,65,46,74,46};
//		Set<Integer> ds=new HashSet<Integer>();
//		for(Integer number:arr) {
//			if(!ds.add(number)) {
//				System.out.println("Duplicate element s found: "+number); 
//				
//			}
//			
//		}
//	}
//
//	private static int add(Integer number) {
//		// TODO Auto-generated method stub
//		return number;
	
//	public static void main(String[] args) {
//		int [] arr= {35,46,76,89,79,45};
//		int max=arr[0];
//		int min=arr[0];
//		
//		for(int i=0;i<arr.length;i++) {
//			if(max<arr[i]) {
//				max=arr[i];
//			}else
//				if(min>arr[i]) {
//					min=arr[i];
//				}
//		}
//		System.out.println("largest number"+max);
//		System.out.println("Smalest number"+min);
//	}
	
	
//	public static void main(String[] args) {
//		int[] arr1= {45,36,52,73,68,76};
//		int[] arr2= {48,32,51,72,68,76};
//		for(int i=0;i<arr1.length;i++) {
//			for(int j=0;j<arr2.length;j++) {
//				if(arr1[i]==arr2[j]) {
//					System.out.println("Common elements are "+arr1[i]);
//					break;
//				}
//			}
//			
//		}
//	}
//	
//	public static void main(String[] args) {
//		int[] arr= {86,21,53,43,48,78,77,85};
//		int max1=0;
//		int max2=0;
//		for(int i=0;i<arr.length;i++) {
//			if(max1<arr[i]) {
//				max2=max1;
//				max1=arr[i];
//			}else
//			if(max2<arr[i]) {
//				max2=arr[i];
//			}
//		}
//		System.out.println("max1 is: "+max1);
//		System.out.println("max2 is: "+max2);
//	}
	
//	public static void main(String[] args) {
//		int[] arr= {1,2,2,3,4,5,5,5,5};
//		int j=0;
//		for(int i=0; i<arr.length-1;i++) {
//			if(arr[i]!=arr[i+1]) {
//				arr[j]=arr[i];
//				j++;
//			}	
//			}
//		arr[j]=arr[arr.length-1];
//		for(int i=0;i<j+1;i++) {
//			System.out.println(arr[i]+"");
//		}
//	}
	//Method declaration
//	public int sum(int a,int b) {
//		return a+b;
//		
//	}	
	
//	public static void main(String[] args) {
//		Scanner sc=new Scanner(System.in);
//		System.out.println("Enter the number: ");
//		int no=sc.nextInt();
//		int temp=0;
//		for(int i=2; i<=no-1;i++) {
//			if(no%i==0) {
//				temp=temp+1;
//			}
//		}
//		if(temp==0) {
//			System.out.println("Number is prime number:");
//		}else
//		{
//			System.out.println("Number is not prime number:");
//		}
//	}
	
//	public static void main(String[] args) {
//		for(int no=1; no<=100; no++) {
//			int temp=0;
//			for(int i=2; i<=no-1;i++) {
//				if(no%i==0) {
//					temp=temp+1;
//				}
//				if(temp==0) {
//					System.out.println(no);
//				}
//			}
//			
//		}
//	}
//	public static void main(String[] args) {
//		String name="vipin";
//		int leng=name.length();
//		String rev="";
//		for(int i=leng-1;i>=0;i--) {
//			rev=rev+name.charAt(i);
//		}
//		System.out.println("Reverse of the name is: "+rev);
//	}
	
//        public static void main(String[] args) {
//        	StringBuffer sb=new StringBuffer("Software testing material");
//        	System.out.println(sb.reverse());
//        		
//        	
//        }
	
//	public static void main(String[] args) {
//		String input="Software Testing Material";
//		StringBuilder sb=new StringBuilder();
//		sb.append(input);
//		sb=sb.reverse();
//		for(int i=0; i<input.length();i++) {
//			System.out.println(sb.charAt(i));
//			
//		}
//		
//	}
	
//	public static void main(String[] args) {
//		int a=1, b=0;
//		System.out.println(a+""+b);
//		int c;
//		for(int i=1;i<=10;i++) {
//			c=a+b;
//			System.out.println(""+c);
//			a=b;
//			b=c;
//		}
//	}
	
//	public static void main(String[] args) {
//		int no=54321,rem,rev=0;
//		while(no!=0) {
//			rem=no%10;
//			rev=rev*10+rem;
//			no=no/10;
//		}
//		System.out.println(rev);
//	}
	
//	public static void main(String[] args) {
//		Scanner sc=new Scanner(System.in);
//		System.out.println("Enter the number that you wnat to print table:");
//		int no=sc.nextInt();
//		for(int i=1; i<=10;i++) {
//			System.out.println(no+"*"+i+"="+no*i);
//		}
//	}
	
//	public static void main(String[] args) {
//		int a=10,b=20,t;
//		t=a;
//		a=b;
//		b=t;
//		System.out.println("a: "+a);
//		System.out.println("b: "+b);
//	}
//====================================================================================================	
//	public static void main(String[] args) {
//		int n=5;
//		
//		//outer loop
//		
//		for(int i=1; i<=n;i++) {
//			//inner loop
//			for(int j=1;j<=i;j++) {
//				int sum=i+j;
//				if(sum%2==0) {
//					System.out.print("1");//even
//				}else {//odd
//					System.out.println("0");
//				}
//			}
//		}
//	}
	
//	public static void main(String[] args) {
//		int n=4;
//		int m=5;
//		//outer loop
//		for(int i=1;i<=n;i++) {
//			//inner loop
//			for(int j=1;j<=m;j++) {
//				System.out.print("*");
//			}
//			System.out.println();	
//		}	
//	}
	
//	public static void main(String[] agrs) {
//		
//		int n=4;
//		int m=5;
//		//outer loop
//		for(int i=1;i<=n;i++) {
//			//inner loop
//			for(int j=1;j<=m;j++) {
//				if(i==1||j==1||i==n||j==m) {
//					System.out.print("*");
//				}else
//				{
//					System.out.print(" ");
//				}
//			}
//			System.out.println();
//		}
//	}
	
//	public static void main(String[] args) {
//		int n=4;
//		//outer loop
//		for(int i=1;i<=n;i++) {
//			//inner loop
//			for(int j=1;j<=i;j++) {
//				System.out.print("*");
//			}
//			System.out.println();	
//		}
//	}
	
//	public static void main(String[] args) {
//	int n=4;
//	//outer loop
//	for(int i=1;i<=n;i++) {
//		//inner loop
//		for(int j=1;j<=n-i;j++) {
//			System.out.print(" ");
//		}
//		
//		//inner loop
//		for(int j=1;j<=i;j++) {
//			System.out.print("*");
//	}
//		System.out.println();
//}
//}
	
//	public static void main(String[] agrs) {
//		int n=5;
//		int number=1;
//		
//		//outer loop
//		for(int i=1;i<=n;i++) {
//			for(int j=1;j<=i;j++) {
//				System.out.print(number+" ");
//				number++;
//			}
//			System.out.println();
//		}
//	}
	
//	public static void main(String[] agrs) {
//		int n=5;
//		int number=1;
//		
//		//outer loop
//		for(int i=1;i<=n;i++) {
//			for(int j=1;j<=n-i+1;j++) {
//				System.out.print(j);
//				number++;
//			}
//			System.out.println();
//		}
//	}
}


	



