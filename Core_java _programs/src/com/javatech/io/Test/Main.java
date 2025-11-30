package com.javatech.io.Test;


import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Main {
	public static void main(String[] args) {
		List<Integer> orig = Arrays.asList(1,2,1,3,2);
		Set<Integer> list = new HashSet<>();
				for(Integer num: orig) {
					if(!orig.contains(num)) {
						list.add(num);
					}
				}
				System.out.println(list);
	}

}


