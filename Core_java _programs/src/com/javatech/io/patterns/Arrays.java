package com.javatech.io.patterns;

import java.util.Scanner;

//public class Arrays {
//	public static void main(String[] args) {
		//creating an array method 1.
//		int[] marks = new int[3];
//		marks[0]=97;
//		marks[1]=70;
//		marks[2]=40;
//		
//		//Creating an array of method 2.
//		int[] marks1= {1,3,4,5,5,6};
		
//		Scanner sc = new Scanner(System.in);
//		int n = sc.nextInt();
//		
//		int num[] = new int[n];
//		// taking array input
//		for(int i=0; i<num.length; i++) {
//			num[i] = sc.nextInt();
//		}
//		
//		// printing array elements.
//		for(int i=0; i<num.length; i++) {
//			System.out.print(num[i]+" ");
//			
//		}
		
//		Scanner sc = new Scanner(System.in);
//		String name = sc.nextLine();
//		
//		String[] nums = new String[4];
//		for(int i=0; i<nums.length; i++) {
//			nums[i] = sc.nextLine();
//		}
//		for(int i=0; i<nums.length; i++) {
//			System.out.println(nums[i]+" ");
//		}
//		
//	}
		
//	Scanner sc = new Scanner(System.in);
//	int n = sc.nextInt();
//	
//	if(n<=0) {
//		return;
//	}
//	
//	int[] num = new int[n];
//	
//	for(int i=0; i<n; i++) {
//		num[i] = sc.nextInt();
//	}
//	
//	int max = Integer.MIN_VALUE;
//	int min = Integer.MAX_VALUE;
//	
//	for(int val: num) {
//		if(val < min) {
//			min=val;
//		}
//		if(val > max) {
//			max=val;
//		}
//		
//	}
//	System.out.println("Largest ele is: "+max);
//	System.out.println("Smallest ele is: "+min);
//	}
		
		
		
//	}
//}

//Bubble sort:-

//Bubble sort compares adjacent elements and swaps them if they’re in the wrong order, gradually pushing larger values toward the end. This process repeats in passes until the array is sorted. It’s simple but inefficient, with average and worst-case time complexity of O(n²)

//class Arrays {
//	public static void printArray(int[] arr) {
//		for(int i=0; i<arr.length; i++) {
//			System.out.print(arr[i]+" ");
//		}
//		System.out.println();
//	}
//	
//			
//	public static void main(String[] args) {
//		int[] arr = {7,8,3,1,2};
//		
//		int n = arr.length;
//		
//		for(int i=0; i<n-1; i++) {
//			for(int j=0; j<n-i-1; j++) {
//				if(arr[j] > arr[j+1]) {
//					// swap it
//					int temp = arr[j];
//					arr[j] = arr[j+1];
//					arr[j+1] = temp;
//				}
//			}
//		}
//		printArray(arr);
//	}
//}

//Selection sort:-
//It repeatedly selects the smallest element from the unsorted portion and swaps it with the first unsorted element, effectively growing a sorted section at the front of the array

//class Arrays {
//	public static void printArray(int[] arr) {
//		for(int i=0; i<arr.length; i++) {
//			System.out.print(arr[i]+" ");
//		}
//		System.out.println();
//	}
//	
//			
//	public static void main(String[] args) {
//			int arr[]= {7,8,3,1,2};
//			int n = arr.length;
//			
//			for(int i=0; i<n-1; i++) {
//				int smallest = i;
//					for(int j=i+1; j<n; j++) {
//						if(arr[j] < arr[smallest]) {
//								smallest = j;
//						}
//					}
//					// Swap it
//					int temp = arr[smallest];
//					arr[smallest] = arr[i];
//					arr[i] = temp;
//			}
//			printArray(arr);
//	}
//}

//Insertion sort:-
//Starting from the second element, each new element (called the "key") is compared with the already sorted left side and inserted in its correct position. This mimics the way you might sort a hand of playing cards.

//class Arrays {
//		public static void printArray(int[] arr) {
//			for(int i=0; i<arr.length; i++) {
//				System.out.print(arr[i]+" ");
//			}
//			System.out.println();
//		
//		}
//		public static void main(String[] args) {
//			int[] arr = {7,8,3,1,2};
//			int n = arr.length;
//				
//			for(int i=0; i<n; i++) {
//					int curr = arr[i];
//					int j= i-1;
//					while(j>=0 && arr[j] > curr) {
//						arr[j+1] = arr[j];
//						j--;
//						
//					}
//					arr[j+1] = curr;
//			}
//			printArray(arr);
//		}
//}


//class Arrays {
//	public static void main(String[] args) {
//		int arr[] =  {8,10,5,7,9};
//	    System.out.println("The Largest element in the array is: "+largestElement(arr));
//	
//	}
//	
//	public static int largestElement(int[] arr) {
//	int max = arr[0];
//
//	for(int i=0; i<arr.length; i++) {
//		if(arr[i] > max) {
//			max= arr[i];
//		}
//	}
//	return max;
//	}
//}

//class Arrays {
//	public static void main(String[] args) {
//		int[] arr= {10, 20, 4, 45,80, 91};
//		System.out.print("second larget element: "+secondLarget(arr));
//	}
//	public static int secondLarget(int[] arr) {
//		int max1 = Integer.MIN_VALUE;
//		int max2 = Integer.MIN_VALUE;
//		
//		for(int i=0; i<arr.length; i++) {
//			if(arr[i] > max1) {
//				max2 = max1;
//				max1 = arr[i];
//			} else if(arr[i] > max2){
//				max2=arr[i];
//				
//			}
//		}
//		return max2;
//	}
//}

class Arrays {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};
        System.out.print("The array is sorted: " + isSorted(arr));
    }

    static boolean isSorted(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            if (arr[i] > arr[i + 1]) {
                return false; // Found a pair out of order
            }
        }
        return true; // All adjacent pairs are in order
    }
}

