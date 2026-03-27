package com.omwwmo.exam18;

public class CheckParan_1 {
	public static void main(String[] args) {
		String expression = "[ a { b + c - ( a * 3 ) } + 4 ]";
		System.out.println(checkMatch(expression));
		
		expression = "[ a { b + c - ( a * 3 ) + 4 ]";
		System.out.println(checkMatch(expression));
	}
	
	public static boolean checkMatch(String expression) {

		boolean retVal = true;
		DLLStack<Character> stack = new DLLStack<Character>();

		char[] arr = expression.toCharArray();
		for (int i = 0; i < arr.length; i++) {
			if (arr[i] == '[' || arr[i] == '{' || arr[i] == '(')
				stack.push(arr[i]);
			else {
				switch (arr[i]) {
				case '}':
					if (stack.empty() || stack.pop() != '{')
						retVal = false;
					break;
				case ']':
					if (stack.empty() || stack.pop() != '[')
						retVal = false;
					break;
				case ')':
					if (stack.empty() || stack.pop() != '(')
						retVal = false;
					break;
				}
				if (!retVal)
					return retVal;

			}
		}
		if (!stack.empty())
			retVal = false;

		return retVal;
	}
}
