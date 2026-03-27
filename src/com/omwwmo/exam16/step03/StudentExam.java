package com.omwwmo.exam16.step03;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.IntStream;

public class StudentExam {
	public static void main(String[] args) {
		IntStream intstream = Arrays.stream(new int[] {5, 2, 3, 1, 4});
		intstream.sorted().forEach(n -> System.out.println(n + " "));
		System.out.println();
		System.out.println("----------------------------------------------");
		
		List<Student> students = List.of(
				new Student("홍길동", 90),
				new Student("이순신", 95),
				new Student("박문수", 70)
				);
		students.stream()
		.sorted()
		.forEach(s -> System.out.println(s.getName() + ": " + s.getScore()));
		System.out.println("----------------------------------------------");
		
		students.stream()
		.sorted(Comparator.reverseOrder())
		.forEach(s -> System.out.println(s.getName() + ": " + s.getScore()));
		System.out.println("----------------------------------------------");
	}
}
