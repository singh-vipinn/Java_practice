package com.vstech.DSA150LeetCode;

// TwoSum (BrutForce):-
//public class Main {
//	public int[] twoSum(int[] nums, int target) {
//		int[] solution = new int[2];
//		
//		for(int i=0; i<nums.length; i++) {
//			for(int j=i+1; j<nums.length; j++) {
//				if(nums[i] + nums[j] == target) {
//					solution[0] = i;
//					solution[1] = j;
//					return solution;
//				}
//			}
//		}
//		return solution;
//	}
//
//}
//T.C:-O(n^2):
//S.C:-O(1)

//Merge Sorted Array:- without extra space:

//public class Main {
//	public void merge(int[] nums1, int m, int[] nums2, int n) {
//		int p1 = m-1;
//		int p2 = n-1;
//		int p3 = nums1.length-1; 
//		while(p3 >= 0) {
//			int element1, element2;
//			element1 = (p1 >= 0) ? nums1[p1] : Integer.MIN_VALUE;
//			element2 = (p2 >= 0) ? nums2[p2] : Integer.MIN_VALUE;
//			if(element1 > element2) {
//				nums1[p3] = element1;
//				p3--;
//				p1--;
//			} else {
//				nums1[p3] = element2;
//				p3--;
//				p2--;
//			}
//		}
//	}	
//}

//T.C:-O(m+n):
//S.C:-O(1)

//Remove Element:-

//public class Main {
//	public int removeElement(int[] nums, int val) {
//		int len = nums.length;
//		int i = 0;
//		while(i < len) {
//			if(nums[i] == val) {
//				nums[i] = nums[len-1];
//				len--;
//			} else {
//				i++;
//			}
//		}
//		return len;
//	}
//}

//T.C:-O(n):
//S.C:-O(1)
