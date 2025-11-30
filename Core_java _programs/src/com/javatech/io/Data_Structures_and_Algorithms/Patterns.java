package com.javatech.io.Data_Structures_and_Algorithms;

public class Patterns {

//	public static void main(String[] args) {
//		int n = 4;
//		int m = 5;
//		for(int i=1; i<=n; i++) {
//			for(int j=1; j<=m; j++) {
//				System.out.print("*");
//			}
//			System.out.println();
//		}
//	}
	
//	public static void main(String[] args) {
//		int n=4;
//		int m=5;
//		for(int i=1; i<=n; i++) {
//			for(int j=1; j<=m; j++) {
//				if(i==1||j==1||i==n||j==m) {
//					System.out.print("*");
//				}else {
//					System.out.print(" ");
//				}				
//			}
//			System.out.println();
//		}
//	}
	
//	public static void main(String[] args) {
//		int n=4;
//		for(int i=n; i>=1; i--) {
//			for(int j=1; j<=i; j++) {
//				System.out.print("*");
//			}
//			System.out.println();
//		}
//	}
	
//	public static void main(String[] args) {
//		int n=4;
//		for(int i=n; i>=1; i--) {
//			for(int j=1; j<=i; j++) {
//				System.out.print(" ");
//			}
//			for(int j=0; j<=n-i; j++) {
//				System.out.print("*");
//			}
//			System.out.println();
//		}
//	}
	
//	public static void main(String[] args) {
//		int n=4;
//		for(int i=1; i<=n; i++) {
//			for(int j=1; j<=i; j++) {
//				System.out.print(j);
//			}
//			System.out.println();
//		}
//	}
	
//	public static void main(String[] args) {
//		int n =5;
//		for(int i=n; i>=1; i--) {
//			for(int j=1; j<=i; j++) {
//				System.out.print(" ");
//			}
//			for(int j=1; j<=n-i; j++) {
//				System.out.print(j);
//			}
//			System.out.println();
//		}
//	}
	
//	public static void main(String[] args) {
//		int n=5;
//		int num=1;
//		for(int i=1; i<=n; i++) {
//			for(int j=1; j<=i; j++) {
//				System.out.print(num+" ");
//				num++;
//			}
//			System.out.println();
//		}
//	}
	
//	public static void main(String[] args) {
//		int n=5; 
//		for(int i=1; i<=n; i++) {
//			for(int j=1; j<=i; j++) {
//				if((i+j) % 2==0) {
//					System.out.print(1+" ");
//				} else {
//					System.out.print(0+" ");
//				}
//			}
//			System.out.println();
//		}
//	}
	
//	print all even number till n
//	public static void main(String[] args) {
//		int n=100;
//		for(int i=1; i<=n; i++) {
//			if(i%2==1) {
//				System.out.println(i+" ");
//			}
//		}
//	}
	
//	public static void main(String[] args) {
//		int n = 5; // number of rows
//        for (int i = 1; i <= n; i++) {
//            // Print leading spaces
//            for (int j = 1; j <= n - i; j++) {
//                System.out.print(" ");
//            }
//            // Print stars and spaces inside
//            for (int j = 1; j <= n; j++) {
//                // Print * at border positions
//                if (i == 1 || i == n || j == 1 || j == n) {
//                    System.out.print("*");
//                } else {
//                    System.out.print(" ");
//                }
//            }
//            System.out.println();
//		}
//	}
	
//	public static void main(String[] args) {
//		int n=5;
//		for(int i=1; i<=n; i++) {
//			for(int j=1; j<=n-i; j++) {
//				System.out.print(" ");
//			}
//			for(int j=1; j<=i; j++) {
//				System.out.print(i+" ");
//			}
//			System.out.println();
//		}
//	}
	
//	public static void main(String[] args) {
//		int n = 5; // number of rows
//        for (int i = 1; i <= n; i++) {
//            // Print spaces
//            for (int j = 1; j <= n - i; j++) {
//                System.out.print(" ");
//            }
//            // Print descending numbers
//            for (int j = i; j >= 1; j--) {
//                System.out.print(j);
//            }
//            // Print ascending numbers
//            for (int j = 2; j <= i; j++) {
//                System.out.print(j);
//            }
//            System.out.println();
//		}
//	}
	
//	public static void main(String[] args) {
//		int n=5;
////		int number=1;
//		for(int i=1; i<=n; i++) {
//			for(int j=1; j<=i; j++) {
//				if((i+j)%2==0) {
//					System.out.print(1+"");
//				} else {
//					System.out.print(0+"");
//				}
//			}
//			System.out.println();
//		}
//	}
}