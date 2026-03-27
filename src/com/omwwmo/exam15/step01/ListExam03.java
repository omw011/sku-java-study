package com.omwwmo.exam15.step01;

import java.util.Arrays;
import java.util.List;

public class ListExam03 {
	public static void main(String[] args) {
		List<String> cities = Arrays.asList("서울", "대전", "대구", "부산");
		for (String city : cities) {
			System.out.println(city);
		}
//		cities.add("광주");
		
		List<String> colors = List.of("Red", "Green", "Blue");
		for (String s : colors) {
			System.out.println(s);
		}
//		colors.add("Pink");
	}
}
