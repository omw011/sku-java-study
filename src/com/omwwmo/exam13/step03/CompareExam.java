package com.omwwmo.exam13.step03;

public class CompareExam {
	public static void main(String[] args) {
		int result1 = Util2.compare(10, 20.0);
		System.out.println(result1);
		
		int result2 = Util2.compare(30.33, 20.22);
		System.out.println(result2);
		
//		int result3 = Util2.compare("a", "b");
	}
}
