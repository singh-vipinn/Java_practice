package com.javatech.io.arrays;

import java.util.ArrayList;

import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Scanner;

//====================================================================================================================================
//Java Arrays:
//An array is typically a grouping of elements of the same kind that are stored in a single, 
//contiguous block of memory.
//Java array: is an object which contains elements of a similar data type. 
//Additionally, The elements of an array are stored in a contiguous memory location. It is a data structure where we store similar elements. 
//We can store only a fixed set of elements in a Java array.

//Array in Java is index-based, the first element of the array is stored at the 0th index,
//2nd element is stored on 1st index and so on.

//Advantages:-
//Code Optimization: It makes the code optimized, we can retrieve or sort the data efficiently.
//Random access: We can get any data located at an index position.
//Disadvantages:-
//Size Limit: Arrays have a fixed size and do not grow dynamically at runtime.

//Types of Array in java:-
//There are two types of array.

//Single Dimensional Array
//Multidimensional Array

//Instantiation of an Array in Java

//arrayRefVar=new datatype[size]; 
//====================================================================================================================================


//public class Arrays {
	
//	public static void main(String[] args) {
//		int arr[] = new int[5];
//		arr[0]=10;
//		arr[1]=20;
//		arr[2]=30;
//		arr[3]=40;
//		arr[4]=50;
//		for(int i=0; i<arr.length; i++) {
//			System.out.println(arr[i]);
//		}
//	}
	
//	int arr[]= {33,3,4,5};
//	for(int i=0; i<arr.length; i++) {
//		System.out.println(arr[i]);
//	}
	
//	int arr[]= {33,3,4,5};
//	for(int i:arr) {
//		System.out.println(i);
//	}
//}
	
	// find out the min and max number in given array.
//	static void min(int arr[]) {
//		int min=arr[0];
//		for(int i=1; i<arr.length; i++) {
//			if(min>arr[i]) {
//				min=arr[i];
//			}
//		}
//		System.out.println(min);
//		 
//	 }
//	public static void main(String[] args) {
//		int arr[]= {33,3,4,5};
//		min(arr);
//		
//		 
//	}
	// AnonymousArray
//	static void printArray(int arr[]) {
//		for(int i=0; i<arr.length; i++) {
//			System.out.println(arr[i]);
//		}
//	}
//	public static void main(String[] args) {
//		printArray(new int[] {35,57,68});
//	}

//Find the Common element of this two given Arryas?
//	public class Arrays{
//		public static void main(String[] args) {
//			int[] arr1= {92,34,87,56,03};
//			int[] arr2= {92,47,35,64,98};
//			for(int i=0; i<arr1.length; i++) {
//				for(int j=0; j<arr2.length; j++) {
//					if(arr1[i]==arr2[j]) {
//						System.out.println(arr1[i]+" ");
//						break;
//					}
//				}
//			}
//		}		
//}

//Find the Missing number of this given array?

//public class Arrays{
//	 public static void main(String[] args){
//       Scanner sc = new Scanner(System.in);
//       int[] arr={1,2,3,4,6};
//       int n=arr.length+1;
//       int sum=(n*(n+1))/2;
//       for(int i=0; i<arr.length;i++){
//           sum=sum-arr[i];
//       }
//       System.out.println("Missing number is: "+sum);
//   }
//	}
//Program to find the largest and Smallest element of an arrays?

//public class Arrays{
//	public static void main(String[] args) {
//		int[] arr= {93,87,46,93,87,4,93,46,-4,400,0};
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
//		System.out.println("Maximum value is:"+max);
//		System.out.println("Minimum value is:"+min);
//		
//	}
//	
//}

//Program to find the duplicate number or element inside an arrays?

//public class Arrays{
//	public static void main(String[] args) {
//		Scanner sc = new Scanner(System.in);
//		int[] arr= {19,28,37,4,83,67,6,75,19};
//		for(int i=0; i<arr.length; i++) {
//			for(int j=i+1; j<arr.length; j++) {
//				if(arr[i]==arr[j]) {
//					System.out.println("duplicate element is:"+arr[i]);
//				}
//			}
//		}
//	}
//}

//public class Arrays{
//	public static void main(String[] args) {
//		int[] arr = {87,36,45,92,79,72};
//		HashSet<Integer> hs = new HashSet<>();
//		for(int i=0; i<arr.length; i++) {
//			hs.add(arr[i]);
//		}
//		for(int n:arr) {
//			System.out.println(n+" ");
//		}
//	}
//}

//public class Arrays{
//	public  static void main(String[] args) {
//		int[] arr= {93,46,93,5,8};
//		int max1=0;
//		int max2=0;
//		for(int i=0; i<arr.length; i++) {
//			if(max1<arr[i]) {
//				max2=max1;
//				max1=arr[i];
//			} else {
//			if(max2<arr[i]) {
//				max2=arr[i];
//			}
//		}
//	}
//		System.out.println("max1 :"+max1);
//		System.out.println("max2 :"+max2);
//	
//	} 
//}

//public class Arrays{
//	public static void main(String[] args) {
//		int[] arr= {83,74,56,0,20,85};
//		int j=0;
//		for(int i=0; i<arr.length-1; i++) {
//			if(arr[i]!=arr[i+1]) {
//				arr[j]=arr[i+1];
//				j++;
//			}
//		}
//		arr[j]= arr[arr.length-1];
//		for(int i=0; i<j+1; i++) {
//			System.out.println(arr[i]+" ");
//		}
//	}
//} 

//public class Arrays{
//	public static void main(String[] args) {
//		int[] a= {10,38,94,42,38};
//		int[] b= {15,38,94,42,99};
//		
//		int a_length = a.length;
//		int b_length = b.length;
//		int c_length = a.length+b_length;
//		
//		int[] c= new int[c_length];
//		
//		for(int i=0; i<a.length; i++) {
//			c[i] = a[i];
//		}
//		for(int i=0; i<b_length; i++) {
//			c[a_length+i] = b[i];
//		}
//		for(int i=0; i<c_length; i++)
//		{
//			System.out.print(c[i]+" ");
//		}
//	}
//}

//public class Arrays{
//	public static void main(String[] args) {
//		char[] copyFrom= {'d','e','c','a','f','f','e','i','n','a','t','e','d'};
//		char[] copyTo = new char[7];
//		System.arraycopy(copyFrom,2,copyTo,0,7);
//		System.out.println(String.valueOf(copyTo));
//	}
//}

//public class Arrays{
//	public static void main(String[] args) {
//		int[][] a= {{1,1,1},{2,2,2},{3,3,3}};
//		int[][] b= {{1,1,1},{2,2,2},{3,3,3}};
//		
//		int[][] c= new int[3][3];
//		for(int i=0; i<3; i++) {
//			for(int j=0; j<3; j++) {
//				c[i][j] =0;
//				for(int k=0; k<3; k++) {
//					c[i][j]+=a[i][k]+b[k][j];
//				}
//				System.out.print(c[i][j]+" ");
//			}
//			System.out.println();
//		}
//		
//	}
//}
// Reversing an array in java.
//public class Arrays{
//	public static void reverseArray(int[] arr) {
//		int start = 0;
//		int end = arr.length-1;
//		while(start < end) {
//			int temp = arr[start];
//			arr[start] = arr[end];
//			arr[end] = temp;
//			start++;
//			end--;
//		}
//	}
//	public static void main(String[] args) {
//		int[] arr = {1,2,3,4,5};
//		reverseArray(arr);
//		for(int num:arr) {
//			System.out.print(num+" ");
//		}
//	}
//}

//missing numbers in java

//class Arrays {
//    public int missingNumber(int[] nums) {
//        int n = nums.length;
//
//        int expectedSum = n * (n + 1) / 2;
//
//        int actualSum = 0;
//        for (int num : nums) {
//            actualSum += num;
//        }
//        return expectedSum - actualSum;
//    }
//
//    public static void main(String[] args) {
//        Arrays sol = new Arrays();
//
//        int[] nums1 = { 0, 1 };
//        System.out.println(sol.missingNumber(nums1));
//        int[] nums2 = { 3, 0, 1 };
//        System.out.println(sol.missingNumber(nums2));
//        int[] nums3 = { 9, 6, 4, 2, 3, 5, 7, 0, 1 };
//        System.out.println(sol.missingNumber(nums3));
//    }
    
    
//    class Arrays {
//    	public static int missingNumber(int[] arr) {
//    	int n= arr.length+1;
//    	int expectedSum = n * (n+1)/2;
//    	int actualSum = 0;
//    	for(int num: arr) {
//    	actualSum += num;
//    	}
//    	return expectedSum - actualSum;
//    }
//    public static void main(String[] args) {
//    	int[] arr ={1,8,5,9,7,8};
//
//    	int res=missingNumber(arr);
//    	System.out.println((res));
//    	}
//}

//public class Arrays{
//	public static void main(String[] args) {
//		Scanner sc = new Scanner(System.in);
//		//read the size of the array and the number to find.
//		int N = sc.nextInt();
//		int X = sc.nextInt();
//		
//		//Read the array element
//		int[] Arr = new int[N];
//		for(int i=0; i<N; i++) {
//			Arr[i] = sc.nextInt();
//		}
//		
//		List<Integer> al = new ArrayList<>();
//		for(int i=0; i<N; i++) {
//			if(Arr[i]==X) {
//				al.add(i+1);
//			}
//		}
//		if(al.isEmpty()) {
//			System.out.println(-1);
//		} else {
//			for(int index: al) {
//			System.out.print(index +" ");
//			}
//		}		
//	}
//}

//Last occurrence in unsorted array
//public class Arrays{
//	public static void main(String[] args) {
//		Scanner sc = new Scanner(System.in);
//		int n = sc.nextInt();
//		int key = sc.nextInt();
//		
//		int[] arr = new int[n];
//		for(int i=0; i<n; i++) {
//			arr[i] = sc.nextInt();
//		}
//		
//		int lastIndex = -1;
//		
//		for(int i=0; i<n; i++) {
//			if(arr[i] == key) {
//				lastIndex=i;
//			}
//		}
//		System.out.println("The element is present: "+ lastIndex+" th position");
//	}
//}
//first occurrence in unsorted array

//public class Arrays{
//	public static void main(String[] args) {
//		Scanner sc = new Scanner(System.in);
//		int n = sc.nextInt();
//		int key = sc.nextInt();
//		
//		int[] arr = new int[n];
//		for(int i=0; i<n; i++) {
//			arr[i] = sc.nextInt();
//		}
//		
//		int firstIndex = -1;
//		
//		for(int i=0; i<n; i++) {
//			if(arr[i]==key) {
//				firstIndex = i;
//			}
//		}
//		System.out.println("The element is present: "+ firstIndex+" th position");
//	}
//}

//Sum of all the elements in the array.

//Average of all the elements in the array (Give the floor value).

//Maximum element in the array:-
	

//	public class Arrays {
//	    public static void main(String[] args) {
//	        Scanner sc = new Scanner(System.in);
//	        int n = sc.nextInt();
//
//	        int[] arr = new int[n];
//	        for(int i = 0; i < n; i++)
//	                arr[i] = sc.nextInt();
//
//	        ArrayOperations(arr, n);
//	    }
//
//	    public static void ArrayOperations(int[] arr, int n) {
//	        int sum = 0;
//	        int avg = 0;
//	        int max = Integer.MIN_VALUE;
//
//	        for(int idx=0; idx<n; idx++) {
//
//	            sum = sum+arr[idx];
//	            max = Math.max(arr[idx],max);
//	    
//	        }
//
//	        avg = sum/n;
//	        System.out.println(sum+" " + avg + " " +max);
//	    }
//	}
//find out the index of the largest element in present in the array and print the index.

//public class Arrays{
//	public static void main(String[] args) throws Throwable {
//		Scanner sc = new Scanner(System.in);
//		int n = sc.nextInt();
//		int[] arr = new int[n];
//		for(int i=0; i<n; i++) {
//			arr[i] = sc.nextInt();		
//		}
//		int ans = ArrayProblem1(n,arr);
//		System.out.println(ans);
//	}
//	public static int ArrayProblem1(int n, int[] arr) {
//		int max = Integer.MIN_VALUE;
//		int index = -1;
//		
//		for(int idx=0; idx<n; idx++) {
//			if(arr[idx] > max) {
//				max = arr[idx];
//				index = idx;
//			}
//		}
//		return index;
//	}
//}

//public class Arrays{
//	public static void main(String[] args) {
//		Scanner sc = new Scanner(System.in);
//		int n = sc.nextInt();
//		int arr[] = new int[n];
//		for(int i=0; i<n; i++) {
//			arr[i] = sc.nextInt();
//		}
//		int ans = ArrayProblem2( n,arr);
//		System.out.println(ans);
//	}
//	public static int ArrayProblem2(int n, int[] arr) {
//		int count = 0;
//		for(int i=0; i<n; i++) {
//			if(arr[i] > 35) {
//				count++;
//			}
//		}
//		return count;
//	}
//}
//find out the difference between sum of all the elements in two arrays arr1 and arr2.

//public class Arrays{
//	public static void main(String[] args) {
//		Scanner sc = new Scanner(System.in);
//		int n = sc.nextInt();
//		int[] arr1 = new int[n];
//		
//		for(int i=0; i<n; i++) {
//			arr1[i] = sc.nextInt();
//		}
//		
//		int m = sc.nextInt();
//		int[] arr2= new int[m];
//		
//		for(int i=0; i<m; i++) {
//			arr2[i] = sc.nextInt();
//		}
//		
//		int sum1=0, sum2=0;
//		for(int i=0; i<n; i++) {
//			sum1 += arr1[i];
//		}
//		for(int i=0; i<n; i++) {
//			sum2 += arr2[i];
//	    }
//		
//		if(sum1 > sum2) {
//			System.out.println("First element is largest");
//		} else if(sum2 > sum1) {
//			System.out.println("Second element is largest");
//		} else {
//			System.out.println("Both are equals");
//		}
//		sc.close();
//     }
//}



//public class Arrays {
//    public static void main(String[] args) {
//        Scanner scanner = new Scanner(System.in);
//
//        // Read the size of the array
//        int n = scanner.nextInt();
//        int[] arr = new int[n];
//
//        // Read the elements of the array
//        for (int i = 0; i < n; i++) {
//            arr[i] = scanner.nextInt();
//        }
//
//        // Find the maximum height
//        int maxHeight = 0;
//        for (int value : arr) {
//            if (value > maxHeight) {
//                maxHeight = value;
//            }
//        }
//
//        // Build the representation from the top to the bottom
//        for (int i = maxHeight; i > 0; i--) {
//            for (int j = 0; j < n; j++) {
//                // Print '*' if the current height is less than or equal to arr[j]
//                if (arr[j] >= i) {
//                    System.out.print("*\t");
//                } else {
//                    System.out.print("\t"); // Print space for lower heights
//                }
//            }
//            System.out.println(); // Move to the next line after each row
//        }
//
//        scanner.close();
//    }
//}
//find out the number of consecutive pairs of array elements whose sum will be k.

//public class Arrays{
//	public static void main(String[] args) {
//		Scanner sc = new Scanner(System.in);
//		int n = sc.nextInt();
//		int k = sc.nextInt();
//		int[] arr = new int[n];
//		for(int i=0; i<n; i++) {
//			arr[i] = sc.nextInt();
//		}
//		
//		int count = 0;
//		for(int i=0; i<n-1; i++) {
//			if(arr[i] + arr[i+1]==k) {
//				count++;
//			}
//		}
//		System.out.println(count);
//		sc.close();
//	}
//}

//Array Adding

//public class Arrays {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        
//        // Read input values
//        int n1 = sc.nextInt();
//        int[] arr1 = new int[n1];
//        for (int i = 0; i < n1; i++) arr1[i] = sc.nextInt();
//        
//        int n2 = sc.nextInt();
//        int[] arr2 = new int[n2];
//        for (int i = 0; i < n2; i++) arr2[i] = sc.nextInt();
//        
//        // Result list to store the answer
//        List<Integer> result = new ArrayList<>();
//        
//        // Start from the last index of both arrays
//        int i = n1 - 1, j = n2 - 1, carry = 0;
//        
//        while (i >= 0 || j >= 0 || carry != 0) {
//            // Add corresponding digits along with the carry
//            int sum = carry;
//            if (i >= 0) sum += arr1[i--]; // Add arr1[i] and decrement i
//            if (j >= 0) sum += arr2[j--]; // Add arr2[j] and decrement j
//            
//            carry = sum / 10;  // Calculate carry for next place
//            result.add(sum % 10);  // Add the current digit to result
//        }
//        
//        // Reverse result to get the correct order
//        Collections.reverse(result);
//        
//        // Print the result
//        for (int digit : result) System.out.print(digit + " ");
//    }
//}

////Array Subtracting


//public class Arrays {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        
//        // Read input values
//        int n1 = sc.nextInt();
//        int[] arr1 = new int[n1];
//        for (int i = 0; i < n1; i++) arr1[i] = sc.nextInt();
//        
//        int n2 = sc.nextInt();
//        int[] arr2 = new int[n2];
//        for (int i = 0; i < n2; i++) arr2[i] = sc.nextInt();
//        
//        // Result list to store the answer
//        List<Integer> result = new ArrayList<>();
//        
//        // Start from the last index of both arrays
//        int i = n1 - 1, j = n2 - 1, borrow = 0;
//        
//        // Subtract digits
//        while (i >= 0 || j >= 0 || borrow != 0) {
//            int digit1 = (i >= 0) ? arr1[i--] : 0; // Get digit from arr1
//            int digit2 = (j >= 0) ? arr2[j--] : 0; // Get digit from arr2
//            
//            // Subtract and consider the borrow
//            int diff = digit1 - digit2 - borrow;
//            
//            // If the result is negative, we need to borrow
//            if (diff < 0) {
//                diff += 10; // Add 10 to make the difference positive
//                borrow = 1; // Set borrow flag for the next iteration
//            } else {
//                borrow = 0; // No borrow needed
//            }
//            
//            result.add(diff); // Store the result of the subtraction
//        }
//        
//        // Remove leading zeros from the result
//        while (result.size() > 1 && result.get(result.size() - 1) == 0) {
//            result.remove(result.size() - 1);
//        }
//        
//        // Reverse result to get the correct order
//        Collections.reverse(result);
//        
//        // If the result is empty, it means the result is zero
//        if (result.isEmpty()) {
//            result.add(0);
//        }
//        
//        // Print the result
//        for (int digit : result) {
//            System.out.print(digit + " ");
//        }
//    }
//}

//Second largest element.

//public class Arrays{
//	
//	public static void secondLargest(int[] arr, int n) {
//		int max= Integer.MIN_VALUE;
//		int secMax= Integer.MIN_VALUE;
//		
//		for(int val: arr) {
//			if(val>max) {
//				secMax= max;
//				max = val;
//			} else if(val>secMax){
//				secMax = val;
//			}
//		}
//		System.out.println(secMax);
//	}
//	public static void main(String[] args) {
//		Scanner sc = new Scanner(System.in);
//		int n= sc.nextInt();
//		int[] arr = new int[n];
//		
//		for(int i=0; i<n; i++) {
//		arr[i]=sc.nextInt();
//		
//		secondLargest(arr,n);
//		sc.close();
//		}
//	}
//}

//Basic Problems on Array:
//============================

//Print Alternates
//Linear Search
//Largest Element
//Second Largest
//Largest Three
//Leaders in an array
//Check if Sorted
//Remove Duplicates from Sorted
//Generate all Subarrays
//Reverse an Array
//Rotate an Array
//Zeroes to End
//Min Increments to Make Equal
//Min Cost to Make Size 1


//print Alternate:


//class Arrays {
//	public static void main(String[] args) {
//		int[] arr = {1,2,3,4,5};
//		int n = arr.length;
//		
//		for(int i=0; i<n; i+=2) {
//			System.out.println(arr[i]+" ");
//		}
//	}
//}


// Linear Search:

//class Arrays {
//	 static int search(int[] arr, int target) {
//		for(int i=0; i<arr.length; i++) {
//			if(arr[i] == target) {
//				return i;
//			}
//		}
//		return -1;
//	}
//}


// Largest Element:

//class Main {
//	static int largest(int[] arr) {
//		int max = arr[0];
//		
//		for(int num : arr) {
//			if(num > max) {
//				max = num;
//			}
//		}
//		return max;
//	}
//}


// Second Largest:

//class Main {
//	static int secondLargest(int[] arr) {
//		int first = Integer.MIN_VALUE;
//		int second = Integer.MIN_VALUE;
//		
//		for(int num : arr) {
//			if(num > first) {
//				second = first;
//				first = num;
//			} else if(num > second && num !=first) {
//				second = num;
//				
//			}
//		}
//		return second;
//	}
//}

//Largest Three:

//class Main {
//	public static int findThree(int[] arr) {
//		int first = Integer.MIN_VALUE;
//		int second = Integer.MIN_VALUE;
//		int third = Integer.MIN_VALUE;
//		
//		for(int num : arr) {
//			if(num > first) {
//				third = second;
//				second = first;
//				first = num;
//			} else if(num > second && num !=first) {
//				third = second;
//				second = num;
//			} else if(num > third && num != second) {
//				third = num;
//			}
//		}
//		return third;
//	}
//}


// Leaders in an array

//class Main {
//	public static void printLeaders(int[] arr) {
//		int n = arr.length;
//		int maxRight = arr[n-1];
//		System.out.println(maxRight+" ");
//		for(int i=n-2; i>=0; i--) {
//			if(arr[i] > maxRight) {
//				maxRight = arr[i];
//				System.out.println(maxRight+" ");
//			}
//		}
//	}
//}

//Check if Sorted
//class Main {
//	static boolean isSorted(int[] arr) {
//		for(int i=1; i<arr.length; i++) {
//			if(arr[i] < arr[i-1]) return false;
//		}
//		return true;
//	}
//}


// Remove Duplicates from Sorted Array:-

//class Main {
//static int removeDuplicate(int[] arr) {
//	int j=1;
//	for(int i=1; i<arr.length; i++) {
//		if(arr[i]!= arr[i-1]) {
//			arr[j++] = arr[i];
//		}
//	}
//	return j;
//	}
//}

// Generate All Subarrays:

//class Main {
//	static void printSubarray(int[] arr) {
//		int n = arr.length;
//		for(int i=0; i<arr.length; i++) {
//			for(int j=i; j<arr.length; j++) {
//				for(int k=i; k<=j; k++) {
//					System.out.println(arr[k]+" ");
//				}
//				System.out.println();
//			}
//		}
//	}
//}

//Reverse an Array:

//class Main {
//	static void reverse(int[] arr) {
//		int left =0, right = arr.length-1;
//		while(left < right) {
//			int temp = arr[left];
//			arr[left] = arr[right];
//			arr[right] = temp;
//			left++;
//			right--;
//		}
//	}
//}

//Rotate an Array (by k positions)
	
//class Main {
//	public static void rotate(int[] arr, int k) {
//		int n= arr.length;
//		k = k %n;  // to handle larger k value.
//		reverse(arr, 0, n-1);
//		reverse(arr, 0, k-1);
//		reverse(arr, k, n-1);
//	}
//	public static void reverse(int[] arr, int l, int r) {
//		while(l<r) {
//			int temp = arr[l];
//			arr[l] = arr[r];
//			arr[r] = temp;	
//			l++;
//			r--;
//		}
//	}
//}

//Move Zeroes to End:

//class Main {
//	public static void moveZero(int[] arr) {
//		int j=0;
//		for(int i=0; i<arr.length; i++) {
//			if(arr[i] !=0) {
//				int  temp = arr[i];
//				arr[i] = arr[j];
//				arr[j++] = temp;
//			}
//		}
//	}
//}

//Min Increments to Make All Elements Equal:

//✅ So we need 3 increments to make all elements equal to 3.
//(Increment 1→2, 2→3, total 2 ops; Increment 2→3, 1 more op → total 3).

//class Main {
//	static int minIncrement(int[] arr) {
//		int n = arr.length;
//		int max=0, sum=0;
//		for(int num: arr) {
//			max = Math.max(max, num);
//			sum +=num;
//		}
//		return max * n-sum;
//	}
//}
	


//Min Cost to Make Array Size 1 (like merging stones problem):
//At each step, take two smallest numbers, merge them, add cost, and push back.

//class Main {
//	static int minCost(int[] arr) {
//		PriorityQueue<Integer> pq = new PriorityQueue<>();
//		for(int num: arr) pq.add(num);
//		
//		int cost =0;
//		while(pq.size() > 1) {
//			int first = pq.poll();
//			int second = pq.poll();
//			int sum = first+second;
//			cost+=sum;
//			pq.add(sum);
//		}
//		return cost;
//		
//	}
//}

//class Main {
//	public static void main(String[] args) {
//		int[] arr= {1,2,5,4,5};
//		for(int i=0; i<arr.length; i+=2) {
//			System.out.println(arr[i]+" ");
//		}
//	}
//}

//class Main {
//	public static void alternateposneg(int[] arr) {
//		int n = arr.length;
//		int[] res = new int[n];
//		int pos = 0, neg = 0;
//		
//		// find first positive and negative index.
//		while(pos<n && arr[pos] <0) pos++;
//		while(neg<n && arr[neg] <0) neg++; 
//		
//		int i=0;
//		while(pos <n && neg <n) {
//			res[i++] = arr[pos++];
//			while(pos<n && arr[pos] <0) pos++;
//			res[i++] = arr[neg++];
//			while(neg<n && arr[neg] >=0) neg++;
//		}
//		while(pos <n) res[i++] = arr[pos++];
//		while(neg <n) res[i++] = arr[neg++];
//		
//		System.arraycopy(res, 0, arr, 0,n);
//	}
//}

//class Main {
//	public static int linearSearch(int[] arr, int target) {
//		for(int i=0; i<arr.length; i++) {
//			if(arr[i] == target) {
//				return i;
//			}
//			return -1;
//		}
//		
//	}
//}

//class Main {
//	public static int largestElement(int[] arr) {
//		int max = arr[0];
//		for(int num: arr) {
//			if(num > max) {
//				max = num;
//			}
//		}
//		return max;
//	}
//}


//class Main {
//	public static int secondLargest(int[] arr) {
//		int first = Integer.MIN_VALUE;
//		int second = Integer.MIN_VALUE;
//		for(int num: arr) {
//			if(num > first) {
//				second = first;
//				first = num;
//			} else if(num > second && num !=first) {
//				second = num;
//			}
//		}
//		return second;
//	}
//}

//class Main {
//	public static boolean isSorted(int[] arr) {
//		for(int i=1; i<arr.length; i++) {
//			if(arr[i] < arr[i-1]) return false;
//		}
//		return true;
//	}
//}

//class Main {
//	public static int largestThree(int[] arr) {
//		int first =Integer.MIN_VALUE;
//		int second =Integer.MIN_VALUE;
//		int third =Integer.MIN_VALUE;
//		
//		for(int num: arr) {
//			if(num > first) {
//				third = second;
//				second = first;
//				first = num;
//				
//			} else if(num > second && num!=first){
//				third = second;
//				second = num;
//				
//			} else if(num > third && num!=second) {
//				third = num;
//			}
//		} 
//	}
//}


//class Main {
//	public static void leaders(int[] arr) {
//		int n = arr.length; 
//		int max = arr[n-1];
//		System.out.println(max+" ");
//		
//		for(int i=n-2; i>=0; i--) {
//			if(arr[i] > max) {
//				max = arr[i];
//				System.out.println(max+" ");
//			}
//		}
//	}
//}

//class Main {
//	public static int removeDuplicate(int[] arr) {
//		int n= arr.length;
//		int j=1;
//		for(int i=1; i<n; i++) {
//			if(arr[i] != arr[i-1]) {
//				arr[j++] = arr[i];				
//			}
//		}
//		return j;
//	}
//}


//class Main {
//	public static void subArrays(int[] arr) {
//		int n= arr.length;
//		for(int i=0; i<n; i++) {
//			for(int j=i; j<n; j++) {
//				for(int k=i; k<=j; k++) {
//					System.out.println(arr[k]+" ");
//				}
//				System.out.println();
//			}
//		}
//	}
//}

//class Main {
//	public static void reverse(int[] arr) {
//		int left =0, right = arr.length-1;
//		while(left < right) {
//			int temp = arr[left];
//			arr[left] = arr[right];
//			arr[right] = temp;
//			left++;
//			right--;
//		}
//	}
//}

//class Main {
//	public static void reverseInGroup(int[] arr, int k) {
//		for(int i=0; i<arr.length; i+=k) {
//			int left = i;
//			int right = Math.min(i+k-1, arr.length-1);
//			while(left < right) {
//				int temp = arr[left];
//				arr[left] = arr[right];
//				arr[right] = temp;
//				left++;
//				right--;
//			}
//		}
//	}
//}

//class Main {
//	public static void rotate(int[] arr, int k) {
//		int n = arr.length;
//		
//		k = k% n;
//		reverse(arr, 0, n-1);
//		reverse(arr, 0, k-1);
//		reverse(arr, k, n-1);
//		
//	}
//	private static void reverse(int[] arr, int l, int r) {
//		int temp = arr[l];
//		arr[l] = arr[r];
//		arr[r] = temp;
//		l++;
//		r--;
//	}
//}

//class Main {
//	public static int removeDuplicate(int[] arr) {
//		int n = arr.length; 
//		int j=1; 
//		for(int i=1; i<n; i++) {
//			if(arr[i]!= arr[i-1]) {
//				arr[j++] = arr[i];
//			}
//		}
//		return j;
//	}
//}

//class Main {
//	public static void moveZeros(int[] arr) {
//		int j=0;
//		for(int i=0; i<arr.length; i++) {
//			if(arr[i] !=0) {
//				int temp = arr[i];
//				arr[i] = arr[j];
//				arr[j++]= temp;
//			}
//		}
//	}
//}

//class Main {
//	public static int minIncrement(int[] arr) {
//		int n = arr.length;
//		int max =0, sum =0;
//		for(int num: arr) {
//			max = Math.max(max, num);
//			sum +=num;
//		}
//		return max*n-sum;
//	}
//}

//class Main {
//	public static int minCost(int[] arr) {		
//		PriorityQueue<Integer> pq = new PriorityQueue<>();
//		for(int num: arr) pq.add(num);
//		int cost =0;
//		while(pq.size() > 1) {
//			int first = pq.poll();
//			int second = pq.poll();
//			int sum = first + second;
//			cost +=sum;
//		}
//		return cost;
//	}
//

//class Main {
//	public static int maxConsecutive(int[] arr) {
//		int count=0;
//		int max = 0;
//		for(int val : arr) {
//			if(val == 1) {
//				count++;
//				max = Math.max(max, count);
//			} else {
//				count =0;
//			}
//		}
//		return max;
//	}
//}

//class Main {
//	public static int[] plusOnce(int[] digits) {
//		for(int i=digits.length-1; i>=0; i--) {
//			if(digits[i] <9) {
//				digits[i]++;
//				return digits;
//				
//			}
//			digits[i] =0;
//		}
//		int[] res = new int[digits.length+1];
//		return res;
//	}
//}

//class Main {
//	public static List<List<Integer>> threeSum(int[] nums) {
//		List<List<Integer>> res = new ArrayList<>();
//		Arrays.sort(nums);
//		
//		for(int i=0; i<nums.length-2; i++) {
//			if(i > 0 && nums[i] == nums[i-1]) continue;
//			int l = i+1, r = nums.length-1;
//			while(l <r) {
//				int sum = nums[i] + nums[l] + nums[r];
//				if(sum ==0) {
//					res.add(Arrays.asList(nums[i], nums[l], nums[r]));
//					while(l <r && nums[l] == nums[l+1])l++;
//					while(l <r && nums[r] == nums[r-1])r--;
//					l++;
//					r--;
//				} else if(sum <0) {
//					l++;
//				} else {
//					r--;
//				}
//			}
//		}
//		return res;
//	}
//}

//class Main {
//	public static void waveArray(int[] arr) {
//		Arrays.sort(arr);
//		for(int i=0; i<arr.length-1; i+=2) {
//			int temp = arr[i];
//			arr[i] = arr[i+1];
//			arr[i+1] = temp;
//		}
//	}
//}
//class Main{
//public static List<String> missingRanges(int[] nums, int lower, int upper) {
//	List<String> res = new ArrayList<>();
//	long prev = (long) lower-1;
//	for(int i=0; i<=nums.length; i++) {
//		long curr = (i==nums.length) ? (long)upper+1: nums[i];
//		if(curr-prev >=2) {
//			res.add(formatRange(prev+1, curr-1));
//		}
//		prev = curr;
//	}
//	return res;
//}
//
//private static String formatRange(long l, long h) {
//	// TODO Auto-generated method stub
//	return (l == h) ? String.valueOf(l) : l+"->"+h;
//}
//}









