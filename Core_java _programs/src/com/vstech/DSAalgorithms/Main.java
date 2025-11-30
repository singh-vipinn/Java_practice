//package com.vstech.DSAalgorithms;
//
//import java.util.ArrayList;
////import java.util.Arrays;
////import java.util.List;
//import java.util.Scanner;

//An anonymous array is an array without a reference name, 
//created and used directly within a method call. 
//For example, new int[]{1, 2, 3}.

//public class Main {
//    public static void main(String[] args) {
//        System.out.println(binarySearch(new int[] {2, 3, 4, 5, 7, 7, 55, 94}, 7));
//    }
//
//    private static int binarySearch(int []arr, int x) {
//        int l = 0;
//        int r = arr.length - 1;
//        while(l <= r) {
//            int mid = (l + r) / 2; // Corrected this line
//            if(arr[mid] == x) {
//                return mid; // Element found, return the index
//            } else if(x < arr[mid]) {
//                r = mid - 1; // Search in the left half
//            } else {
//                l = mid + 1; // Search in the right half
//            }
//        }
//        return -1; // Element not found
//    }
//}

//public class Main {
//    public static void main(String[] args) {
//        int[] arr = {2, 3, 4, 5, 7, 7, 7, 55, 94};  // Sample array
//        int target = 7;  // Target value to search for
//
//        // Finding first occurrence
//        int first = findFirstOccurrence(arr, target);
//        // Finding last occurrence
//        int last = findLastOccurrence(arr, target);
//
//        // Printing the results
//        System.out.println("First occurrence of " + target + " is at index: " + first);
//        System.out.println("Last occurrence of " + target + " is at index: " + last);
//    }
//
//    // Function to find the first occurrence of a target in a sorted array
//    private static int findFirstOccurrence(int[] arr, int target) {
//        int l = 0, r = arr.length - 1;
//        int result = -1; // To store the index of the first occurrence
//
//        while (l <= r) {
//            int mid = (l + r) / 2;
//
//            if (arr[mid] == target) {
//                result = mid;  // Found the element, but continue searching to the left
//                r = mid - 1;   // Adjust the right pointer to search for first occurrence
//            } else if (arr[mid] > target) {
//                r = mid - 1;   // Search in the left half
//            } else {
//                l = mid + 1;   // Search in the right half
//            }
//        }
//
//        return result; // Return the index of the first occurrence or -1 if not found
//    }
//
//    // Function to find the last occurrence of a target in a sorted array
//    private static int findLastOccurrence(int[] arr, int target) {
//        int l = 0, r = arr.length - 1;
//        int result = -1; // To store the index of the last occurrence
//
//        while (l <= r) {
//            int mid = (l + r) / 2;
//
//            if (arr[mid] == target) {
//                result = mid;  // Found the element, but continue searching to the right
//                l = mid + 1;   // Adjust the left pointer to search for last occurrence
//            } else if (arr[mid] > target) {
//                r = mid - 1;   // Search in the left half
//            } else {
//                l = mid + 1;   // Search in the right half
//            }
//        }
//
//        return result; // Return the index of the last occurrence or -1 if not found
//    }
//}
//linear search
//public class Main{
//	
//	private static int linearSearch(int[] arr, int target) {
//		for(int i=0; i<arr.length; i++) {
//			if(arr[i]==target) {
//				return i;
//			}
//		}
//		return -1; //return -1 if target not found in the array
//	}
//	public static void main(String[] args) {
//		int[] arr= {2, 3, 4, 5, 7, 7, 7, 55, 94};
//		int target=7;
//		int result=linearSearch(arr,target);
//		if(result==-1) {
//			System.out.println("Element not found in the arr:");
//		} else {
//			System.out.println("Element "+target+" found at index: "+result);
//		}
//	}
//}

//public class Main{
//	public static void main(String[] args) {
//		int[] arr= {2, 3, 4, 5, 7, 7, 7, 55, 94}; // Sample sorted array
//		int target=7;  // Target value to search for
//		
//		int result=binarySearch(arr, target);  // Call the binary search function
//		
//		if(result==-1) {
//			System.out.println("Element not found int the array.");
//		} else {
//			System.out.println("Element "+target+" found at index "+result);
//		}
//	}
//	private static int binarySearch(int[] arr, int target) {
//		int left = 0; // Starting index of the array
//		int right = arr.length-1; // Last index of the array
//		
//		while(left<=right) {
//			int mid = left + (right-left)/2;  // To avoid overflow
//			
//			if(arr[mid] == target) {
//				return mid; // Target found at index mid
//			}
//			
//			if(arr[mid] < target) {
//				left = mid + 1; // Ignore the left half
//			} else {
//				right = mid - 1; // Ignore the right half
//			}
//		}
//		return -1; // Target not found
//	}
//}
// to pointer approach:-
//------------------------
//rotated an array
// public class Main{
//	 public static void main(String[] args) {
//		 int[] arr= {1,2,3,4,5};
//		 leftRotate(arr, 5, 2);
//		 System.out.println(Arrays.toString(arr));
//	 }
//	 private static void leftRotate(int[] arr, int n, int d) {
//		 rev(arr, 0, d -1);
//		 rev(arr, d, n -1);
//		 rev(arr, 0, n -1);
//	 }
//	 private static void rev(int[] arr, int i, int j) {
//		 while(i<=j) {
//			 int temp = arr[i];
//			 arr[i] =arr[i];
//			 arr[j] =arr[j];
//			 arr[j] =temp;
//			 i++;
//			 j--;
//		 }
//	 }
// }

//public class Main{
//	public static void main(String[] args) {
//		
//		int[] arr= {4,4,5};
//		//getting the class name of java array
//		Class c=arr.getClass();
//		String name=c.getName();
//		System.out.println(name);		
//	}
//}

//public class Main{
//	public static void main(String[] args) {
//		//declaring a source array
//		char[] copyFrom = {'d','e','c','a','f','f','e','i','n','a','t','e','d'};
//		//declaring a destination array
//		char[] copyTo = new char[7];
////		copy array using System.arraycopy() method
//		System.arraycopy(copyFrom,2,copyTo,0,7);
////		printing the destination array
//		System.out.println(String.valueOf(copyTo));
//	}
//	
//}
//==========================================================================
//Cloning an Array in Java:-
//In Java, arrays implement the Cloneable interface, 
//allowing us to create clones of arrays. If we create a clone of a single-dimensional array, 
//it creates a deep copy of the Java array. It means it will copy the actual value.
//But, if we create the clone of a multidimensional array, it creates a shallow copy of the Java array, 
//which means it copies the references.
//------------------------------------------------------------------------------------------------------
//In Java, shallow copy and deep copy are two different ways of creating a copy of an object:
//Shallow Copy:-
//----------------
//Definition:-
//A shallow copy creates a new object and copies the references of the 
//original object's fields to the new object. 
//This means that both the original and the copied object will point 
//to the same memory locations for any non-primitive fields (e.g., objects, arrays).
//How to Create:-
//----------------
//Use the clone() method from the Object class (if the class implements the Cloneable interface).
//Use a copy constructor.
//Impact of Modifications:
//If you modify the non-primitive fields in the original object, 
//the changes will also be reflected in the copied object, 
//as they both share the same reference.
//Performance:
//Shallow copy is generally faster than deep copy because it only copies 
//references, not the actual data.
//Deep Copy:-
//-------------
//Definition:-
//A deep copy creates a new object and recursively copies all the fields 
//of the original object, including any nested objects. 
//This means that the original and the copied object are completely 
//independent of each other.
//How to Create:
//Implement a custom deep copy method that recursively creates copies of 
//all nested objects.
//Use serialization and deserialization to create a deep copy.
//Impact of Modifications:
//Modifying the copied object does not affect the original object,
//and vice versa.
//Performance:-
//Deep copy is generally slower than shallow copy because it requires 
//creating copies of all nested objects.
//
//Example:-
//--------
//
//class Address {
//    String street;
//
//    public Address(String street) {
//        this.street = street;
//    }
//}
//
//class Person implements Cloneable {
//    String name;
//    Address address;
//
//    public Person(String name, Address address) {
//        this.name = name;
//        this.address = address;
//    }
//
//    @Override
//    protected Object clone() throws CloneNotSupportedException {
//        return super.clone(); // This performs a shallow copy
//    }
//}
//
//public class Main {
//    public static void main(String[] args) throws CloneNotSupportedException {
//        Address address = new Address("123 Main St");
//        Person person1 = new Person("John", address);
//        Person person2 = (Person) person1.clone();
//
//        // Modify the address in person1
//        person1.address.street = "456 Elm St";
//
//        System.out.println(person1.address.street); // 456 Elm St
//        System.out.println(person2.address.street); // 456 Elm St (shallow copy)
//    }
//}
//In summary:
//Use shallow copy when you need a quick and efficient way to duplicate an object, 
//and you don't mind if changes to the original object affect the copied object.
//Use deep copy when you need a completely independent copy of an object, 
//and you don't want changes to one object to affect the other.

//------------------------------------------------------------------------------------------
//public class Main {
//    public static void main(String[] args) {
//        int arr[] = {33, 3, 4, 5};
//        
//        // Printing the original array
//        System.out.println("Printing original array:");
//        for (int i : arr) {
//            System.out.println(i);
//        }
//
//        // Cloning the array
//        System.out.println("Printing clone of the array:");
//        int carr[] = arr.clone();
//        
//        // Printing the cloned array
//        for (int i : carr) {
//            System.out.println(i);
//        }
//
//        // Checking if both arrays are the same object in memory
//        System.out.println("Are both arrays equal?");
//        System.out.println(arr == carr);  // This checks if they are the same reference
//
//        // Checking if both arrays have the same content
//        System.out.println("Are both arrays equal in content?");
//        System.out.println(java.util.Arrays.equals(arr, carr));  // This checks if they have the same content
//    }
//}

//Addition of Two Matrices in Java
//public class Main{
//	public static void main(String[] args) {
//		//creating two matrices  
//		int[][] a= {{1,3,4},{3,4,5}};
//		int[][] b= {{1,3,4},{3,4,5}};
//		
//		//creating another matrix to store the sum of two matrices  
//		int[][] c=new int[2][3];
//		
//		//adding and printing addition of 2 matrices  
//		for(int i=0; i<2; i++) {
//			for(int j=0; j<3; j++) {
//				c[i][j]=a[i][j]+b[i][j];
//				System.out.print(c[i][j]+" ");
//			}
//			System.out.println();
//		}
//	}
//}

//Multiplication of Two Matrices in Java

//public class Main{
//	public static void main(String[] args) {
//		//creating two matrices  
//		int[][] a= {{1,1,1},{2,2,2},{3,3,3}};
//		int[][] b= {{1,1,1},{2,2,2},{3,3,3}};
//		
//		//creating another matrix to store the multiplication of two matrices   
//		int[][] c=new int[3][3];
//		
//		//multiplying and printing multiplication of 2 matrices   
//		for(int i=0; i<3; i++) {
//			for(int j=0; j<3; j++) {
//				c[i][j]=0;
//				for(int k=0; k<3; k++) {
//					c[i][j]+=a[i][k]*b[k][j];
//				} //end of k loop  
//				System.out.print(c[i][j]+" "); //printing matrix element  
//			} //end of j loop
//			System.out.println(); //new line
//		}
//	}
//}

//public class Main{
//	public static void main(String[] args) {
//		Scanner sc = new Scanner(System.in);
//		
//		int N = sc.nextInt();
//		int x = sc.nextInt();
//		
//		int[] Arr= new int[N];
//		for(int i=0; i<N; i++) {
//			Arr[i]= sc.nextInt();
//		}
//		
//		List<Integer> indices = new ArrayList<>();
//		
//		for(int i=0; i<N; i++) {
//			if(Arr[i]==x) {
//				indices.add(i+1);
//			}
//		}
//		if(indices.isEmpty()) {
//			System.out.println(-1);
//			
//		} else {
//			for(int index: indices) {
//				System.out.println(index+ " ");
//			}
//		}
//	}
//}

// Find the last occurrence of the key.

//public class Main{
//	public static void main(String[] args) {
//		Scanner  sc = new Scanner(System.in);
//      Read the size of the array and the key
//		int n = sc.nextInt();
//		int key = sc.nextInt();
//		
// 		Read the array elements
//		int[] arr= new int[n];
//		for(int i=0; i<n; i++) {
//			arr[i]=sc.nextInt();
//		}
//		Variable to store the first occurrence index
//		int lastIndex = -1;
//      Find the first occurrence of the key
//		for(int i=0; i<n; i++) {
//			if(arr[i] == key) {
//				lastIndex = i; //Update firstIndex with the current index
//			}
//		}
//		System.out.println(lastIndex);
//	}
//	
//}
//Find the first occurrence of the key

//public class Main{
//	public static void main(String[] args) {
//		Scanner sc = new Scanner(System.in);
//		
//		int n = sc.nextInt();
//		int key = sc.nextInt();
//		
//		int[] arr= new int[n];
//		for(int i=0; i<n; i++) {
//			arr[i] = sc.nextInt();
//		}
//		
//		int firstIndex = -1;
//		
//		for(int i=0; i<n; i++){
//			if(arr[i] == key) {
//				firstIndex = i;
//				break;
//			}
//		}
//		System.out.println(firstIndex);
//	}
//}

//Bubble Sort

//public class Main{
//	
//	public static void printArray(int[] arr) {
//		for(int i=0; i<arr.length; i++) {
//			System.out.println(arr[i]+" ");
//		}
//		System.out.println();
//	}
//	public static void main(String[] args) {
//		int arr[] = {8,7,5,8,6,9};
//		
//		for(int i=0; i<arr.length-1; i++) {
//			for(int j=0; j<arr.length-i-1; j++) {
//				if(arr[j]>arr[j+1]) {
//					// swap
//					int temp=arr[j];
//					arr[j]=arr[j+1];
//					arr[j+1] =temp;
//				}
//			}
//		}
//		printArray(arr);
//	}
//}

//selection sort

//public class Main{
//	public static void main(int[] arr) {
//		for(int i=0; i<arr.length; i++) {
//			System.out.println(arr[i]+" ");
//		}
//		System.out.println();
//	}
//}
//	public static void main(String[] args) {
//		int arr[] = {9,8,2,3,7,4,5,6};	
//		for(int i=0; i<arr.length-1;i++) {
//			int smallest=i;
//			for(int j=i+1; j<arr.length; j++) {
//				if(arr[smallest] > arr[j]) {
//					smallest=j;
//				}
//			}
//			//swap
//			int temp=arr[smallest];
//			arr[smallest]=arr[i];
//			arr[i]=temp;
//		}
//		printArray(arr);
//}
	
//Insertion sort
//public class Main{
//	public static void printArray(int arr[]) {
//		for(int i=0; i<arr.length; i++) {
//			System.out.println(arr[i]+" ");
//		}
//		System.out.println();
//	}
//	public static void main(String[] args) {
//		int arr[] = {9,3,4,8,6,7,8};
//		for(int i=0; i<arr.length; i++) {
//			int current=i;
//			int j=i-1;
//			while(j>=0 && current<arr[j] ) {
//				arr[j+1]=arr[j];
//				j--;
//			}
//			arr[j+1]=current;
//		}
//		printArray(arr);
//	}
//}








