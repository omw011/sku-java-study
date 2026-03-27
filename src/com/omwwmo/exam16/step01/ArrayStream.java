package com.omwwmo.exam16.step01;

import java.util.Arrays;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class ArrayStream {
	public static int sum;
	public static void main(String[] args) {
		String [] singers = {"아이유", "로제", "BTS"};
		Stream<String> singerStream = Arrays.stream(singers);
		singerStream.forEach(s -> System.out.println(s));
		
		System.out.println();
		
		IntStream stream = IntStream.rangeClosed(1, 100);
		stream.forEach(n -> sum += n);
//		int sum = IntStream.rangeClosed(1, 100).reduce(0, Integer::sum);
//		int sum = IntStream.rangeClosed(1, 100).sum();
		System.out.println("총합: " + sum);
	}
}
