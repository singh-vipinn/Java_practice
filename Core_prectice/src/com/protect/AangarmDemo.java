package com.protect;

import java.util.Arrays;

public class AangarmDemo {
//	public static void main (String[] args) {
//		String s1="LISTEN";
//		String s2="LISTEN";
//		 
//		char c1[]= s1.toCharArray();
//		char c2[]= s1.toCharArray();
//		if( c1.length!=c2.length){
//			System.out.println("Not Anagram");
//			System.exit(0);
//		}
//		Arrays.sort(c1);
//		Arrays.sort(c1);
//		for(int i=0; i<c1.length; i++) {
//			if(c1[i]!=c2[i]) {
//				System.out.println("Not Anagram");
//				System.exit(0);	
//			}
//		}
//		System.out.println("Anagram");	
		
//==========================================================================//
public static void main(String[] args) {
	String str1="abc";
	String str2="bcaiuys";
	String str3="cab";
	   
	System.out.println(isAnagram(str1,str2));
	System.out.println(isAnagram(str1,str3));
	System.out.println(isAnagram(str2,str3));
}
private static boolean isAnagram(String str1, String str2) {
	
	boolean value=false;
	char[] arr1=str1.toCharArray();
	char[] arr2=str1.toCharArray();
	
	Arrays.sort(arr1);
	Arrays.sort(arr2);
	if(Arrays.equals(arr1,arr2))
	{
		value=true;
	}
	return value;
}
}