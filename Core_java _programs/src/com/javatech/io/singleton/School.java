package com.javatech.io.singleton;
// singleton design pattern is pattern which has only one object has created.

//public class School {
//	private static final School s= new School();
//	
//	private School() {
//		
//	}	
//	public static School getInstance(){
//		return s;
//		
//	}
//}
//
//public class Test{
//	public static void main(String[] args) {
//		School s1 = School.getInstance();
//		School s2 = School.getInstance();
//		
//		if(s1.equals(s2)) {  //object class ke references compare hongi
//			System.out.println("Equal");
//		} else {
//			System.out.println("Not Equal");
//		}
//	}
//}

// output:- Equal because dono s1 and s2 reference variable ek hi object ko represent ker rahi hai.
