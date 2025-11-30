package com.javatech.io.Sorting;

import java.sql.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

//1. Bubble Sort
//Idea: if arr[i] > arr[i+1] swap them. To place the element in their respective position, we have to do the following operation N-1 times. 
//Time Complexity: O(N2) :

//public class Main {
//		public static void printArray(int[] arr) {
//			for(int i=0; i<arr.length; i++) {
//			System.out.println(arr[i]+" ");
//			}
//			System.out.println();
//	}
//	public static void main(String[] args) {
//		int[] arr = {7,8,1,3,2};
//		
//		// Bubble Sort..
//		for(int i=0; i<arr.length-1; i++) {
//			for(int j=0; i<arr.length-1-i; j++) {
//				if(arr[j] > arr[j+1]) {
//					
//					// swap it
//					int temp = arr[j];
//					arr[j] = arr[j];
//					arr[j] = temp;
//				}
//			}
//		}
//		printArray(arr);
//	}
//}

//2. Selection Sort
//Idea: The inner loop selects the minimum element in the unsorted array and places the elements in increasing order. 
//Time complexity: O(N2) :

//public class Main {
//	public static void printArray(int[] arr) {
//		for(int i=0; i<arr.length; i++) {
//			System.out.print(arr[i]+" ");
//		}
//		System.out.println();
//	}
//			
//	public static void main(String[] args) {
//		int[] arr = {7,8,1,3,2};
//		
//		for(int i=0; i<arr.length-1; i++) {
//			int smallest = i;
//			for(int j=i+1; j<arr.length; j++) {
//				if(arr[j] < arr[smallest]) {
//					smallest = j;
//				}
//			}
//			// swap
//			int temp = arr[smallest];
//			arr[smallest] = arr[i];
//			arr[i] = temp;
//		}
//		printArray(arr);
//	}
//}


//3. Insertion Sort
//Idea: Take an element from the unsorted array, place it in its corresponding position in the sorted part, and shift the elements accordingly. 
//Time Complexity: O(N2) :

//public class Main {
//	public static void printArray(int[] arr) {
//		for(int i=0; i<arr.length; i++) {
//			System.out.println();
//		}
//		System.out.println();
//	}
//	public static void main(String[] args) {
//		int[] arr= {7,8,3,1,2};
//		
//		for(int i=1; i<arr.length; i++) {
//			int current = arr[i];
//			int j=i-1;
//			while(j >=0 && arr[j] > current) {
//				// keep swap
//				arr[j+1] = arr[i];
//				j--;
//			}
//			arr[j+1] = current;
//		}
//		printArray(arr);
//	}
//}

// merge sort:-  nlogn

//public class Main {
//	public static void conquer(int[] arr, int si, int mid, int ei) {
//		int merge[] = new int[ei-si+1];
//		
//		int idx1=si;
//		int idx2=mid+1;
//		int x = 0;
//		
//		while(idx1 <=mid && idx2 <=ei) {
//			if(arr[idx1] <= arr[idx2]) {
//				merge[x++] = arr[idx1++];
//			} else {
//				merge[x++] = arr[idx2++];
//			}
//		}
//		while(idx1 <=mid) {
//			merge[x++] = arr[idx1++];
//		}
//		while(idx2 <=ei) {
//			merge[x++] = arr[idx2++];
//		}
//		
//		for(int i=0,j=si; i<merge.length; i++,j++) {
//			arr[j] = merge[i];
//		}
//	}
//	public static void divide(int[] arr, int si, int ei) {
//		if(si >= ei) {
//			return;
//		}
//		
//		int mid = si+(si-ei)/2;		
//		divide(arr, si, mid);
//		divide(arr, mid+1, ei);
//		conquer(arr, si, mid, ei);
//		
//	}
//	public static void main(String[] args) {
//		int[] arr= {6,3,9,5,2,8};
//		int n = arr.length;
//		
//		divide(arr, 0, n-1);
//		// print
//		for(int i=0; i<n; i++) {
//			System.out.print(arr[i]+" ");
//		}
//		System.out.println();
//	}
//}
		
// quick sort:-
//In average case when arr is sorted it take O(n^2) because it go till n-1
//In worst case when arr is unsorted it take O(nlogn) :
	

//public class Main {
//	public static int partition(int[] arr, int low, int high) {
//		int pivot = arr[high];
//		int i = low-1;
//		
//		for(int j=low; j<high; j++) {
//			if(arr[j] < pivot) { 
//				i++;
//				//swap
//				int temp = arr[i];
//				arr[i] =arr[j];
//				arr[j] = temp;
//			}
//		}
//		i++;
//		int temp = arr[i];
//		arr[i] = pivot;
//		arr[high] = temp;
//		return i; // pivot index
//	}
//	public static void quickSort(int[] arr, int low, int high) {
//		if(low < high) {
//			int pidx = partition(arr, low, high);
//			
//			quickSort(arr, low, pidx-1);
//			quickSort(arr, pidx+1, high);
//		}
//		
//	}
//	public static void main(String[] args) {
//		int[] arr= {6,3,9,5,2,8};
//		
//		int n = arr.length;
//		quickSort(arr, 0, n-1);
//		//print
//		for(int i=0; i<n; i++) {
//			System.out.print(arr[i]+" ");
//		}
//		System.out.println();
//	}
//	
//}
	
//Linear Search : O(n)/O(1):

//public class Main {
//	public static boolean LinearSearch(int[] arr, int numberToSearch) {
//		for(int i=0; i<arr.length; i++) {
//			if(arr[i] == numberToSearch) {
//				return true;  // found
//			}
//		}
//		return false; // not found
//	}
//	public static void main(String[] args) {
//	int[] arr={15,3,7,9,12,25};   // array can be unsorted
//	
//	int numberToSerach = 9;
//
//	boolean res = LinearSearch(arr, numberToSerach);
//	if(res) {
//		System.out.println(LinearSearch+" found in the array");
//
//	}else {
//		System.out.println(LinearSearch+" no found in the array");
//	}
//    }
//}

//Binary Search: O(logn)  

//public class Main {
//static boolean binarySearch(int[] arr, int numberToSerach) {
//	int left = 0;
//	int right = arr.length-1;
//
//	while(left <= right) {
//		// find the mid index
//		int mid = (left+right) / 2;
//		// check at mid index
//		if(arr[mid] == numberToSerach)
//			return true;
//		// update the terminal index
//		if(arr[mid] < numberToSerach) {
//			left = mid +1;
//		} else {
//			right = mid-1;
//		}
//		return false;
//	}
//	
//	public static void main(String[] args) {
//		int[] arr={2,4,6,8,10,12,14};
//		
//		int numberToSearch = 10;
//
//		Boolean res = binarySearch(arr, numberToSearch);
//		if(res) {
//			System.out.println(numberToSearch+" found int the array");
//		} else {
//			System.out.println(numberToSearch+" not found int the array");
//		}
//	}
//}

//O(nlogn)
//class Main {
//	public static void conquer(int[] arr, int si, int mid, int ei) {
//		int[] merge= new int[ei-si+1];
//		
//		int idx1 = si;
//		int idx2 = mid+1;
//		int x = 0;
//		
//		while(idx1 <= mid && idx2 <= ei) {
//			if(arr[idx1] <= arr[idx2]) {
//				merge[x++] = arr[idx1++];
//			} else {
//				merge[x++] = arr[idx2++];
//			}
//		}
//		
//		while(idx1 <= mid) {
//			merge[x++] = arr[idx1++];
//		}
//		while(idx2 <= ei) {
//			merge[x++] = arr[idx2++];
//		}
//		for(int i=0, j=si; i<merge.length; i++,j++) {
//			arr[j] = merge[i];
//		}
// 	}
//	public static void divide(int[] arr, int si, int ei) {
//		if(si >= ei) {
//			return;
//		}
//		int mid = si+(si-ei) / 2;
//		divide(arr, si, mid);
//		divide(arr, mid+1, ei);
//		conquer(arr, si, mid, ei);
//		
//	}
//	public static void main(String[] args) {
//		int[] arr = {6,3,9,5,2,8};
//		int n= arr.length;
//		
//		divide(arr, 0, n-1);
//		//print
//		for(int i=0; i<n; i++) {
//			System.out.print(arr[i]+" ");
//		}
//		System.out.println();
//	}
//}
//O(logn)
//class Main {
//	public static boolean binarySerach(int[] arr, int target) {
//		int left = 0;
//		int right = arr.length-1;
//		while(left <= right);
//		int mid = (left+right)/2;
//		
//		if(arr[mid] == target) {
//			return true;
//
//		}
//		if(arr[mid] < target) {
//			left = mid+1;
//		} else {
//			right = mid-1;
//		}
//		return false;
//    }
//	public static void main(String[] args) {
//		int[] arr = {2,4,6,8,10,12,14};
//		int target = 14;
//		
//		boolean res= binarySerach(arr, target);
//		if(res) {
//			System.out.println(target+" found at index");
//		} else {
//			System.out.println(target+" not found at index");
//		}
//		
//	}
//}

//class Main {
//	public static int partition(int[] arr, int low, int high) {
//		int pivot = arr[high];
//		int i= low-1;
//		
//		for(int j=low; j<high; j++) {
//			if(arr[j] < pivot) {
//				i++;
//				int temp = arr[i];
//				arr[i] = arr[j];
//				arr[j] = temp;
//			}
//		}
//		i++;
//		int temp=arr[i];
//		arr[i] = pivot;
//		arr[high]= temp;
//		return i;
//	}
//	public static void quicSort(int[] arr, int low, int high) {
//		if(low < high) {
//			int pi = partition(arr, low, high);
//			
//			quicSort(arr, low, pi-1);
//			quicSort(arr, pi+1, high);			
//		}
//	}
//	public static void main(String[] args) {
//		int[] arr = {6,3,9,5,2,8};
//		int n = arr.length;
//		
//		quicSort(arr, 0, n-1);
//		
//		//print
//		for(int i=0; i<arr.length; i++) {
//			System.out.print(arr[i]+" ");
//		}
//		System.out.println();
//	}
//}


//Bubble sort..
//public class Main {
//	public static void printArrry(int[] arr) {
//		for(int i=0; i<arr.length; i++) {
//			System.out.print(arr[i]+" ");
//		}
//		System.out.println();
//	}
//	public static void main(String[] args) {
//		int[] arr= {7,8,3,1,2};
//		
//		for(int i=0; i<arr.length-1; i++) {
//			for(int j=0; j<arr.length-1-i; j++) {
//				if(arr[j] > arr[j+1]) {
//					int temp = arr[j];
//					arr[j] = arr[j+1];
//					arr[j+1] = temp;
//				}
//			}
//		}
//		printArrry(arr);
//	}
//}

//Selection sort..
//public class Main {
//	public static void printArray(int[] arr) {
//		for(int i=0; i<arr.length; i++) {
//			System.out.print(arr[i]);
//		}
//		System.out.println();
//	}
//	public static void main(String[] args) {
//		int[] arr= {7,8,3,1,2};
//		
//		for(int i=0; i<arr.length-1; i++) {
//			int smallest = arr[i];
//			for(int j=i+1; j<arr.length; j++) {
//				if(arr[j] < arr[smallest]) {
//					smallest = j;
//					
//				}
//			}
//			// sort
//			int temp=arr[smallest];
//			arr[smallest] = arr[i];
//			arr[i] = temp;
//		}
//		printArray(arr);
//	}
//}

//insertion sort..
//public class Main {
//	public static void printArray(int[] arr) {
//		for(int i=0; i<arr.length; i++) {
//			System.out.print(arr[i]+" ");
//		}
//		System.out.println();
//	}
//	public static void main(String[] args) {
//		int[] arr= {7,8,3,1,2};
//		
//		for(int i=1; i<arr.length; i++) {
//			int current = arr[i];
//			int j=i-1;
//			while(j >=0 && arr[j] > arr[current]) {
//				arr[j+1] = arr[j--];
//			}
//			arr[current] = arr[j];
//		}
//		printArray(arr);
//	}
//}

//quick sort:-

//class Main {
//	public static int partition(int[] arr, int low, int high) {
//		int pivot = arr[high];
//		int i = low-1;
//		
//		for(int j=low; j<high; j++) {
//			if(arr[j] < pivot) {
//				i++;
//				//swap
//				int temp = arr[i];
//				arr[i] = arr[j];
//				arr[j] = temp;			
//			}		
//		}
//		int temp=arr[i];
//		arr[i]= pivot;
//		arr[high] = temp;
//		return i;
//	}
//	public static void quickSort(int[] arr, int low, int high) {
//		if(low < high) {
//			int pi = partition(arr, low, high);
//			quickSort(arr, low, pi-1);
//			quickSort(arr, pi+1, high);
//			
//		}
//	}
//	public static void main(String[] args) {
//		int[] arr = {7,8,3,1,2};
//		
//		int n= arr.length;
//		quickSort(arr, 0, n-1);
//		for(int i=0; i<n; i++) {
//			System.out.print(arr[i]+" ");
//		}
//		System.out.println();
//	}
//}

//Linear search:-

//class Main {
//	public static boolean LinearSearch(int[] arr, int target) {
//		for(int i=0; i<arr.length; i++) {
//			if(arr[i] == target) {
//				return true;  // found
//			}
//		}
//		return false; // not found
//	}
//	public static void main(String[] args) {
//	int[] arr={15,3,7,9,12,25};   // array can be unsorted
//	
//	int target = 9;
//
//	boolean res = LinearSearch(arr, target);
//	if(res) {
//		System.out.println(res+" found in the array");
//
//	}else {
//		System.out.println(res+" no found in the array");
//	}
//    }
//}

//Merge sort:- O(nlogn):

//class Main {
//	public static void conquer(int[] arr, int si, int mid, int ei) {
//		int[] merge = new int[ei-si+1];
//		
//		int idx1=si;
//		int idx2=mid+1;
//		int x=0;
//		
//		while(idx1 <=mid && idx2 <=ei) {
//			if(arr[idx1] <= arr[idx2]) {
//				merge[x++] = arr[idx1++];
//			} else {
//				merge[x++] = arr[idx2++];
//			}
//		}
//		while(idx1 <= mid) {
//			merge[x++] = arr[idx1++];
//		}
//		while(idx2 <= ei) {
//			merge[x++] = arr[idx2++];
//		}
//		for(int i=0, j=si; i<merge.length; i++,j++) {
//			arr[j] = merge[i];
//		}
//	}
//	public static void divide(int[] arr, int si, int ei) {
//		if(si >= ei) {
//			return;
//		}
//		int mid = si+(ei-si) /2;
//		divide(arr, si, mid);
//		divide(arr, mid+1, ei);
//		conquer(arr, si, mid, ei);
//	}
//	public static void main(String[] args) {
//		int[] arr= {6, 3, 9, 5, 2, 8};
//		
//		int n= arr.length;
//		divide(arr, 0, n-1);
//		for(int i=0; i<arr.length; i++) {
//			System.out.println(arr[i]+" ");
//		}
//		System.out.println();
//	}
//}

//Binary search :- O(logn):

//class Main {
//	 static boolean binarySearch(int[] arr, int target) {
//		int left = 0;
//		int right = arr.length-1;
//		while(left <= right) {
//			int mid =(left+right)/2;
//			if(arr[mid] == target) {
//				return true;
//			}
//			if(arr[mid] < target) {
//				left = mid+1;
//			}else {
//				right = mid-1;
//			}			
//		}
//		return false;
//	}
//	public static void main(String[] args) {
//		int[] arr = {2,4,6,8,10,12,14};
//		
//		int target = 10;
//		
//	 boolean res= binarySearch(arr, target);
//	 if(res) {
//		 System.out.println(res+" found in the array");
//	 } else {
//		 System.out.println(res+" Not found in the array");
//	 }
//		
//	}
//}

//class Main {
//	public static void main(String[] args) {
//		int[] arr= {4,3,2,1};
//		
//		for(int i=0; i<arr.length; i++) {
//			for(int j=i+1; j<arr.length; j++) {
//				int temp=0;
//				if(arr[j] < arr[i]) {
//					//swaping
//					temp = arr[i];
//					arr[i] = arr[j];
//					arr[j] = temp;
//				}
//			}
//			System.out.print(arr[i]+" ");
//		}
//	}
//}

//class Main {
//	public static void main(String[] args) {
//		// Custom input array
//		int[] arr= {13, 7, 6, 45, 21, 9, 101, 102};
//		Arrays.sort(arr);
//		System.out.printf("Modified arr[] :", //		Arrays.toString(arr));
//	}
//}

//class Main {
//	public static void main(String[] args) {
//		Integer[] arr= {13, 7, 6, 45, 21, 9, 2, 100};
//		
//		Arrays.sort(arr, Collections.reverseOrder());
//		System.out.printf("Modified arr[] : %s", Arrays.toString(arr));
//	}
//}

//class Main {
//	public static void main(String[] args) {
//		ArrayList<String> list = new ArrayList<>();
//		list.add("vipin");
//		list.add("amin");
//		list.add("cat");
//		list.add("zerox");
//		
//		Collections.sort(list);
//		System.out.println("Modifed arr[]: " +list);
//	}
//}

//class Main {
//	public static void main(String[] args) {
//		ArrayList<String> list = new ArrayList<>();
//		
//		list.add("vipin");
//		list.add("friends");
//		list.add("Amit");
//		list.add("traffic");
//		
//		Collections.sort(list, Collections.reverseOrder());
//		System.out.println("Modified arr[]: %s"+list);
//	}
//}

//class Main {
//	public static void main(String[] args) {
//		int[] arr = {13, 7, 6, 45, 21, 9, 2, 100};
//		Arrays.sort(arr,1,5);
//		System.out.printf("Modified arr[]: %s", Arrays.toString(arr));
//	}
//}

//import java.util.Arrays;
//
//class GfG {
//    static void mergeArrays(int[] arr1, int[] arr2) {
//        int n = arr1.length;
//        int m = arr2.length;
//
//        // temporary array to store all elements 
//        // from arr1 and arr2
//        int[] merged = new int[n + m];
//
//        // copy elements from arr1 and arr2 into merged array
//        for (int i = 0; i < n; ++i) {
//            merged[i] = arr1[i];
//        
//        for (int j = 0; j < m; ++j) {
//            merged[n + j] = arr2[j];
//        }
//
//        // sort the merged array
//        Arrays.sort(merged);
//
//        // distribute first n elements to arr1
//        for (int i = 0; i < n; ++i) {
//            arr1[i] = merged[i];
//        }
//
//        // distribute remaining m elements to arr2
//        for (int j = 0; j < m; ++j) {
//            arr2[j] = merged[n + j];
//        }
//    }
//
//    public static void main(String[] args) {
//        int[] arr1 = {1, 3, 5, 7};
//        int[] arr2 = {2, 4, 6, 8};
//
//        mergeArrays(arr1, arr2);
//
//        for (int num : arr1) {
//            System.out.print(num + " ");
//        }
//        System.out.println();
//
//        for (int num : arr2) {
//            System.out.print(num + " ");
//        }
//        System.out.println();
//    }
//}


//class Main {
//    static void mergeArrays(int[] arr1, int[] arr2) {
//        int n = arr1.length, m = arr2.length;
//        int i = 0, j = 0;
//        int[] merged = new int[n + m];
//
//        // merge elements in sorted order
//        int k = 0;
//        while (i < n && j < m) {
//            if (arr1[i] <= arr2[j]) {
//                merged[k++] = arr1[i++];
//            } else {
//                merged[k++] = arr2[j++];
//            }
//        }
//
//        // copy remaining elements from arr1
//        while (i < n) merged[k++] = arr1[i++];
//
//        // copy remaining elements from arr2
//        while (j < m) merged[k++] = arr2[j++];
//
//        // copy first n to arr1
//        for (i = 0; i < n; ++i) 
//                arr1[i] = merged[i];
//
//        // copy remaining m to arr2
//        for (j = 0; j < m; ++j) 
//                arr2[j] = merged[n + j];
//    }
//
//    public static void main(String[] args) {
//        int[] arr1 = {1, 3, 5, 7};
//        int[] arr2 = {2, 4, 6, 8};
//
//        mergeArrays(arr1, arr2);
//
//        for (int num : arr1) System.out.print(num + " ");
//        System.out.println();
//
//        for (int num : arr2) System.out.print(num + " ");
//        System.out.println();
//    }
//}









