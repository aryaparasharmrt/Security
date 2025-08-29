package com.ds.security.Service;

//import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Test {
	public static void main(String[] args) {
		List<List<String>> nestedList = Arrays.asList(Arrays.asList("Arya", "Ankit"), Arrays.asList("Neha", "Nikhil"),
				Arrays.asList("Alok"));

		List<String> fL = nestedList.stream().flatMap(List::stream).collect(Collectors.toList());
		fL.forEach(System.out::println);
		
		String str = "abcdefgh";
		System.out.println(str.substring(3));
	}

//	private List<String> al = new ArrayList<>();

//	public void subString(String str, int n) {
//		if(n == 0) {
//			return;
//		}
//		System.out.println(str.substring(n));
//		subString(str, n - 1);
//		
//	}
}
