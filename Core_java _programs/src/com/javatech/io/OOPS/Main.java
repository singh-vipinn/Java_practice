package com.javatech.io.OOPS;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

//public class Main {
//	public static void main(String[] args) {
//		String yn = null;
//		do {		
//		Scanner sc = new Scanner(System.in);
//		int age = sc.nextInt();
//		if(age>18) {
//			System.out.println("adult");
//		}else {
//			System.out.println("not adult");
//		}
//		System.out.println("do you want to continue!!( pess y for yes and n for no(y/n)):");
//		yn= sc.next();
//		} while (yn.equals("y")|| yn.equals("Y"));
//	}
//}

//public class Main{
//	public static void reverse(int[] arr) {
//		int left=0;
//		int right=arr.length-1;
//		while(left<right) {
//			int temp=arr[left];
//			arr[left]=arr[right];
//			arr[right]=temp;
//			left++;
//			right--;
//		}
//		
//	}
//	public static void main(String[] args) {
//		int arr[] = {1,2,3,4,5,6,7,8,9};
//		reverse(arr);
//		for(int num: arr) {
//			System.out.println(num);
//		}
//	}
//}

//public class Main{
//	public static void main(String[] args) {
//		int[] arr1= {20,50,85,30,45};
//		int[] arr2= {20,56,89,50,45};
//		
//		System.out.println("The common element between two array are:");
//		for(int i=0; i<arr1.length; i++) {
//			for(int j=0; j<arr2.length; j++) {
//				if(arr1[i]==arr2[j]) {
//					System.out.println(arr1[i]);
//				}
//			}
//		}
//	}
//}

//public class Main{
//	public static void main(String[] args) {
//		int[] arr= {12,98,37,24,63,5};
//		int max1=0;
//		int max2=0;
//		for(int i=0; i<arr.length; i++) {
//			if(max1<arr[i]) {
//				max2=max1;
//				max1=arr[i];
//			} else if(max2<arr[i] && arr[i]<max1) {
//				max2=arr[i];
//				
//			}
//		}
//		System.out.println("Largest element is:"+max1);
//		System.out.println("Second largest element is:"+max2);		
//	}
//}


//public class Main{
//	public static void main(String[] args) {
//		int[] arr= {209,84,56,85,24,38};
//		int max=arr[0];
//		int min=arr[0];
//		for(int i=0; i<arr.length; i++) {
//			if(max<arr[i]) {
//				max=arr[i];
//			} else {
//				if(min>arr[i]) {
//					min=arr[i];
//				}
//			}
//		}
//		System.out.println("Largest element is:"+max);
//		System.out.println("smallest element is:"+min);
//	}
//}

//public class Main{
//	public static void main(String[] args) {
//		int[] arr= {65,78,98,89,88,99};
//		for(int i=0; i<arr.length; i++) {
//			for(int j=i+1; j<arr.length; j++) {
//				if(arr[i]==arr[j]) {
//					System.out.println("The dupicate element f an array is :"+arr[i]);
//				}
//			}
//		}
//	}
//}

//Trapping Rain water

//public class Main{
//	public int trap(int[] height) {
//		int n=height.length;
//		int[] left= new int[n];
//		int[] right= new int[n];
//		
//		left[0] = height[0];
//		right[n-1] = height[n-1];
//		
//		for(int i=1; i<n; i++) {
//			if(height[i] > left[i-1]) {
//				left[i] = height[i];
//			} else {
//				left[i] = left[i-1];
//			}
//		}
//		
//		for(int i=n-2; i<n; i++) {
//			if(height[i] > right[i+1]) {
//				right[i] = height[i];
//			} else {
//				right[i] = right[i+1];
//			}
//		}
//		
//		int water=0;
//		for(int i=0; i<n; i++) {
//			int x = Math.min(left[i], right[i]);
//			water+=x-height[i];
//		}
//		return water;
//	}
//}

//public class Main{
//	public int[] twoSum(int[] nums, int target) {
//		Map<Integer, Integer> map= new HashMap<>();
//		for(int i=0; i<nums.length; i++) {
//			int rem= target-nums[i];
//			if(map.containsKey(rem)) {
//				return new int[] {
//						map.get(rem),i};
//				}
//			map.put(nums[i],i);
//			}
//		return new int[] {};
//		}
//			
//	}


//static variable
//public class Main{
//	static int count=0;
//	
//	public Main() {
//		count++;
//	}
//	public void displayCount() {
//		System.out.println("Current count:"+count);
//	}
//	public static void main(String[] args) {
//		Main obj1 = new Main();
//		Main obj2 = new Main();
//		Main obj3 = new Main();
//		obj1.displayCount();
//		obj2.displayCount();
//		obj3.displayCount();
//	}
//}

//static method
//public class Main{
//	public static int square(int num) {
//		return num*num;
//	}
//	public static void main(String[] args) {
//		int result= Main.square(5);
//		System.out.println("Square of 5 is:"+result);
//	}
//}

//static block
//public class Main{
//	static int defaultTimeout=0;
//	static {
//		System.out.println("static block executed");
//		defaultTimeout=35;
//	}
//	public static void main(String[] args) {
//		System.out.println("Default Timeout:"+Main.defaultTimeout);
//	}
//}

//static Nested Class
//public class Main{
//	private static String greeting = "Hello, static Nested class!";
//	// static Nested class
//	
//	static class Nested{
//		public void displayGreeting() {
//			//Can access static member of the outer class
//			System.out.println(greeting);
//		}
//	}
//	
//	public static void main(String[] args) {
//		//No need to create an instance of outer to create nested
//		Main.Nested obj= new Main.Nested();
//		obj.displayGreeting(); // outer:  Hello, static Nested Class!
//	}
//}

//Class AND Object

//public class Main{
//	
//	//fields(attributes)
//	
//	String model;
//	String color;
//	int year;
//	
//	//Constructor: Initialize a new Car object
//	
//	public Main(String model, String color, int year) {
//		this.model= model;
//		this.model= color;
//		this.year=year;
//	}
//	
//	//mthod: Behavior of the car
//	public void displayInfo() {
//		System.out.println("Model:"+model+", Color:"+color+",year"+year);
//	}
//	
//	public static void main(String[] args) {
//		Main obj1= new Main("Honda city","Rad", 2022);
//		Main obj2= new Main("Toyota carniver","black", 2019);
//		
//		obj1.displayInfo();
//		obj2.displayInfo();
//	}
//}

//Encapsulation

//public class Main{
//	//private field: cannot be accessed directly from outside
//	private String name;
//	private double salary;
//	
//	//Constructor 
//	public Main(String name, double salary) {
//		this.name=name;
//		this.salary= salary;
//	}
//	
//	//public getter for name
//	public String getName() {
//		return name;
//	}
//	// public setter for salary with validation logic
//	public void setSalary(double salary) {
//		if(salary > 0) {
//			this.salary=salary;
//		} else {
//			System.out.println("salray must be +ve");
//		}
//	}
//	public void displayInfo() {
//		System.out.println("Employee:" +name+",salary :"+salary);
//	}
//	public static void main(String[] args) {
//		Main emp= new Main("vipin", 1000000);
//		emp.displayInfo();
//		emp.setSalary(2000000);
//		emp.displayInfo();
//	}
//	
//}







