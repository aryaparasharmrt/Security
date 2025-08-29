package com.ds.security;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.*;

public class Test {

	public static void main(String[] args) {
		List<List<String>> nestedList = Arrays.asList(Arrays.asList("Arya", "Ankit"), Arrays.asList("Neha", "Nikhil"),
				Arrays.asList("Alok"));

		List<String> fL = nestedList.stream().flatMap(List::stream).collect(Collectors.toList());
//		fL.forEach(System.out::println);
		
//		String str = "abcdefgh";
		Test.subString("abcd", "");
//		System.out.println(str.substring(18));
	}
	
	private List<String> al = new ArrayList<>();

	public static void subString(String str, String ans) {
		if(str.length() == 0) {
			System.out.println(ans);
			return;
		}
        
        subString(str.substring(1), ans + str.charAt(0));
        subString(str.substring(1), ans);		
	}
	
	public void sortStack() {
		
	}
}
