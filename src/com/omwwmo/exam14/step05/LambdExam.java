package com.omwwmo.exam14.step05;

import java.util.function.ToIntBiFunction;

public class LambdExam {
	public static void main(String[] args) {
		ToIntBiFunction<String, String> function;
		
		function = (a, b) -> a.compareToIgnoreCase(b);
		print(function.applyAsInt("Hello World", "hello world"));
		System.out.println("Hello World".compareToIgnoreCase("hello world"));
		System.out.println();

		function = String::compareToIgnoreCase;	// 메서드의 매개변수 참조법
		print(function.applyAsInt("Hello World", "hello world"));
	}
	
	public static void print(int order) {
		if (order == 0)
			System.out.println("동일한 문자열입니다.");
	}
}
