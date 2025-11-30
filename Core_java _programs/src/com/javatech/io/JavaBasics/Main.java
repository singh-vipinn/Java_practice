package com.javatech.io.JavaBasics;

import java.util.Map;

//Length of a String
//public class Main {
//	public static int getLength(String s) {
//		return s.length();
//	}
//		public static void main(String[]args) {
//			String s = "Hello World";
//			System.out.println("Length" +getLength(s));
//		}
//}


//Check if Two Strings are Same

//class Main {
//	public static boolean areSame(String s1, String s2) {
//		return s1.equals(s2);
//	}
//	public static void main(String[] args) {
//		System.out.println(areSame("abc","abc"));
//		System.out.println(areSame("abc","def"));
//	}
//}

//Search a Character

//class Main {
//	public static boolean searchChar(String s, char ch) {
//		return s.indexOf(ch)!=-1;
//	}
//	public static void main(String[] args) {
//		System.out.println(searchChar("hello", 'e'));
//		System.out.println(searchChar("hello", 'z'));
//	}
//}

//Input: s = "hello", ch = 'X', pos = 2
//h(0)  e(1)  l(2)  l(3)  o(4)
//Step 1: s.substring(0, 2) → "he" (from index 0 up to pos-1)
//Step 2: Add 'X' → "heX"
//Step 3: s.substring(2) → "llo" (from index 2 onwards)
//Final Result: "heXllo"
//Output: heXllo

//Insert a Character at a Position:
//class Main {
//	public static String intsertChar(String s, char ch, int pos) {
//	return s.substring(0,2)+ch+s.substring(2);
//				
//	}
//	public static void main(String[] args) {
//		System.out.println(intsertChar("hello",'t',2));
//	}
//}

//Input: s = "hello", pos = 1
//h(0)  e(1)  l(2)  l(3)  o(4)
//Step 1: s.substring(0, 1) → "h"
//Step 2: s.substring(2) → "llo" (everything from index 2 onwards)
//Step 3: Combine → "h" + "llo" → "hllo"
//Output: hllo

//class Main {
//	public static String removeChar(String s, int pos) {
//		return s.substring(0,pos) + s.substring(pos+1);
//	}
//	public static void main(String[] args) {
//		System.out.println(removeChar("hello", 1));
//	}
//}


//Insert a Character at Multiple Positions

//class Main {
//	public static String insertAtPos(String s, char ch, int[] position) {
//		StringBuilder sb = new StringBuilder(s);
//		int offset =0;
//		for(int pos: position) {
//			sb.insert(pos+offset, ch);
//			offset++;
//		}
//		return sb.toString();
//	}
//	public static void main(String[] args) {
//		int[] pos = {1,3};
//		System.out.println(insertAtPos("hello",'x',pos)); //hXelXlo
//	}
//}

//Remove All Occurrences of a Character

//Input  : "banana", 'a'
//Step 1 : Convert 'a' → "a"
//Step 2 : Replace all "a" → ""
//Result : "bnn"
//Output : bnn


//class Main {
//	public static String removeChar(String s, char ch) {
//		return s.replaceAll(Character.toString(ch), "");
//	}
//	public static void main(String[] args) {
//		System.out.println(removeChar("banana", 'a'));
//	}
//}

//class Main {
//	public static String concat(String s1, String s2) {
//		return s1+s2;
//	}
//	public static void main(String[] args) {
//		System.out.println(concat("hello","world"));
//	}
//}

//class Main {
//	public static String reverse(String s) {
//		return new StringBuilder(s).reverse().toString();
//	}
//	public static void main(String[] args) {
//		System.out.println(reverse("hello"));
//	}
//}

//class Main {
//	public static int main(String[] args) {
//		int no=1234, rev=0;
//		while(no!=0) {
//			int rem = no%10;
//			rev = rev*10+rem;
//			no=no/10;
//		}
//		return rev;
//	}
//}

//Java Program to Reverse a String Character by Character
//class Main {
//	public static void main(String[] args) {
//		String name ="the sky is blue";
//		int length = name.length();
//		String rev="";
//		for(int i=length-1; i>=0; i--) {
//			rev = rev + name.charAt(i);
//		}
//		System.out.println("reverse of" +name+ "is: "+rev);
//	}
//}
//Java Program to Reverse a String Using StringBuilder
//class Main {
//	public static void main(String[] args) {
//		String str ="The sky is blue";
//		StringBuilder sb = new StringBuilder();
//		sb.append(str);
//		sb=sb.reverse();
//		for(int i=0; i<str.length(); i++) {
//			System.out.print(sb.charAt(i));
//		}
//	}
//}

//class Main {
//	public static String reverseWords(String s) {
//		StringBuilder sb = new StringBuilder();
//		int i = s.length()-1;
//		
//		while (i >= 0) {
//            while (i >= 0 && s.charAt(i) == ' ') i--; // skip spaces
//            int j = i;
//            if (i < 0) break;
//            while (i >= 0 && s.charAt(i) != ' ') i--; // find word start
//            sb.append(s.substring(i + 1, j + 1)).append(" ");
//        }
//        
//        return sb.toString().trim();
//    }
//	public static void main(String[] args) {
//		System.out.println(reverseWords("The sky is blue"));  // blue is sky The
//	}
//}

//a ab abc
//b bc
//c
//class Main {
//	public static void generateSubstring(String s) {
//		int n= s.length();
//		for(int i=0; i<n; i++) {
//			for(int j=i+1; j<=n; j++) {
//				System.out.println(s.substring(i,j));
//			}
//		}
//	}
//	public static void main(String[] args) {
//		generateSubstring("abc");
//	}
//}\


//class Main {
//	public static boolean isPalindrome(String s) {
//	int l=0, r=s.length()-1;
//	while(l < r) {
//		if(s.charAt(l++) != s.charAt(r--)) return false;
//	}
//	return true;
//}
//	public static void main(String[] args) {
//		System.out.println(isPalindrome("madam"));
//	}
//}

//class Main {
//	public static boolean isRotation(String s1, String s2) {
//		return s1.length() == s2.length() && (s1+s2).contains(s2);
//	}
//	public static void main(String[] args) {
//		System.out.println(isRotation("abcd","cdab"));
//	}
//}

//class Main {
//	public static char firstNRepeat(String s) {
//		int[] freq = new int[256];
//		for(char c: s.toCharArray()) freq[c]++;
//		for(char c: s.toCharArray()) if(freq[c] == 1) return c;
//		return '_';
//	}
//	public static void main(String[] args) {
//		System.out.println(firstNRepeat("swiss"));
//	}
//}

//class Main {
//	public static String lcp(String[] str) {
//		if(str.length == 0) return "";
//		String prefix = str[0];
//		for(int i=1; i<str.length; i++) {
//			while(str[i].indexOf(prefix) !=0) {
//				prefix = prefix.substring(0, prefix.length()-1);
//			}
//		}
//		return prefix;
//	}
//	public static void main(String[] args) {
//		String[] arr = {"flower","flow","flight"};
//		System.out.println(lcp(arr));
//	}
//}
//Roman to Integer

//class Main {
//	public static int romanToInt(String s) {
//		Map<Character, Integer> map = Map.of('I', 1, 'V', 5, 'X', 10, 'L', 50,
//	            'C', 100, 'D', 500, 'M', 1000);
//		int sum = 0;
//		for(int i=0; i<s.length(); i++) {
//			if(i+1 < s.length() && map.get(s.charAt(i)) < map.get(s.charAt(i+1))) {
//				sum -=map.get(s.charAt(i));
//			} else {
//				sum +=map.get(s.charAt(i));
//			}
//		}
//		return sum;
//	}
//	public static void main(String[] args) {
//		System.out.println(romanToInt("MCMIV"));
//	}
//}

//Check if Two Strings are K-Anagrams

//class Main {
//public static boolean areKAnagrams(String s1, String s2, int k) {
//    if (s1.length() != s2.length()) return false;
//
//    int[] freq = new int[26];
//    for (char c : s1.toCharArray()) {
//    	freq[c - 'a']++;
//    }
//    for (char c : s2.toCharArray()) {
//    	freq[c - 'a']--;
//    }
//
//    int diff = 0;
//    for (int val : freq) {
//    	if (val > 0) {
//    		diff += val;
//    	}
//    }
//
//    return diff <= k;
//}
//
//public static void main(String[] args) {
//    System.out.println(areKAnagrams("anagram", "grammar", 3)); // true
//}
//}

//Integer to Roman

//class Main {
//public static String intToRoman(int num) {
//    int[] values = {1000, 900, 500, 400, 100, 90, 50, 40, 10, 9, 5, 4, 1};
//    String[] symbols = {"M","CM","D","CD","C","XC","L","XL","X","IX","V","IV","I"};
//
//    StringBuilder sb = new StringBuilder();
//    for (int i = 0; i < values.length; i++) {
//        while (num >= values[i]) {
//            num -= values[i];
//            sb.append(symbols[i]);
//        }
//    }
//    return sb.toString();
//}
//
//public static void main(String[] args) {
//    System.out.println(intToRoman(1904)); // MCMIV
//}
//}


//class Main {
//    public static boolean isPangram(String s) {
//        s = s.toLowerCase();
//        boolean[] seen = new boolean[26];
//        for (char c : s.toCharArray()) {
//            if (c >= 'a' && c <= 'z') {
//            	seen[c - 'a'] = true;
//            }
//        }
//        for (boolean b : seen) {
//        	if(!b) {
//        		return false;
//        	}
//        }
//        return true;
//    }
//
//    public static void main(String[] args) {
//        System.out.println(isPangram("The quick brown fox jumps over the lazy dog")); // true
//    }
//}
//import java.util.*;
//class Main {
//	public static void main(String[] args) {
//		Scanner sc = new Scanner(System.in);
//		int n = sc.nextInt();
//		int a=0, b=1;
//		for(int i=0; i<n; i++) {
//			int c = a+b;
//			System.out.println(c);
//			a=b; 
//			b=c;
//			
//		}
//	}
//}


//class Main {
//	public static void main(String[] args) {	
//		Scanner sc = new Scanner(System.in);
//		int n = sc.nextInt();
//		int fact = 1;
//		for(int i=1; i<=n; i++) {
//			fact = fact*i;
//		}
//		System.out.println(fact+" ");
//	}
//}

//class Main {
//	public static void main(String[] args) {
//		Scanner sc = new Scanner(System.in);
//		int n = sc.nextInt();
//		int temp=0;
//		for(int i=2; i<=n-1; i++) {
//			if(n % i==0) {
//				temp++;
//				
//			}
//		}
//		if(temp==0) {
//			System.out.println(n+" is prime number");
//		}else {
//			System.out.println(n+" is not a prime number");
//		}
//	}
//}
//class Main {
//	public static void main(String[] args) {
//		for(int no=1; no<=100; no++) {
//			int temp=0;
//			
//			for(int i=2; i<=no-1; i++) {
//				if(no%i==0) {
//					temp++;
//					
//				}
//			}
//			if(temp==0) {
//				System.out.println(no+" ");
//			}
//		}
//	}
//}




//class Main {
//	public static boolean isArmstrong(int n) {
//		int sum =0;
//		int dup =n;
//		while(n>0) {
//			int ld = n %10;
//			sum = sum+(ld*ld*ld);
//			n = n/10;
//		}
//		if(sum == dup) {
//			return true;
//		} else {
//			return false;
//		}
//	}
//}

//class Main {
//	public static boolean isPalindrome(int n) {
//		int rev=0;
//		int dup = n;
//		while(n >0) {
//			int ld = n %10;
//			rev = rev*10+ld;
//			n = n /10;
//		}
//		if(rev == dup) {
//			return true;
//		} else {
//			return false;
//		}
//	}
//}

//class Main {
//	public static int reverse(int n) {
//		int rev = 0;
//		while(n >0) {
//			int ld = n %10;
//			rev = (rev*10)+ld;
//			 n= n/10;
//		}
//		return rev;
//	}
//}

//class Main {
//	public void countDigit(int n) {
//		int count =0;
//		while(n >0) {
//			int ld = n%10;
//			count++;
//			n=n/10;			
//		}
//	}
//}

//class Main {
////	public static int GCD(int a, int b) {
//		while(a>0 && b>0) {
//			if(a>b && b>a) {
//				a=a%b;
//			} else {
//				b=b%a;
//			}
//			if(a==0) {
//				return b;
//			} else {
//				return a;
//			}
//		}
//	}
//}
































