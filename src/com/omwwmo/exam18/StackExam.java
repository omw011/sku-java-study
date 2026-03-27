package com.omwwmo.exam18;

public class StackExam {
	public static void main(String[] args) {
		try {
			DLLStack<String> stack = new DLLStack<String>();
			
			stack.push("Hello");
			stack.push("World");
			stack.push("!!!");
			stack.push("Java");
			stack.push(".");
			
			while (!stack.empty()) {
				String s = stack.pop();
				System.out.println(s);
			}
			System.out.println("============================");
			
			stack = new DLLStack<String>();
			stack.push("Hello");
			
			System.out.println(stack.pop());
			System.out.println(stack.pop());
		} catch (StackException ex) {
			// TODO: handle exception
			System.out.println(ex.getMessage());
		}
		
	}
}
