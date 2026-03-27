package com.omwwmo.exam18;

public class InToPostExam_1 {
	public static void main(String[] args) {
		String ex1 = "3 + 2 * 4";
//		2 * 4 + 3
//		2 * 1 + 3 / 2
//		2 * 2 / 3
		String ex2 = "(1 * 2  + 3 ) / 4";
//		(1 + 2  * 3 ) / 4
//		2 * 3 * ( 2 + 4 ) + 10
//		(1+2)*(3/4)+(5+(6-7))

		System.out.println(calculate(infixToPostfix(ex1)));
		System.out.println();
		System.out.println(calculate(infixToPostfix(ex2)));
	}
	private static String infixToPostfix(String expression) {
		StringBuilder builder = new StringBuilder();

		DLLStack<Character> stack = new DLLStack<Character>();
		char[] arrayExpression = expression.toCharArray();

		for (int i = 0; i < arrayExpression.length; i++) {
			if (arrayExpression[i] == '(') {
				stack.push(arrayExpression[i]);
			} else if (arrayExpression[i] >= '0' && arrayExpression[i] <= '9') {
				builder.append(arrayExpression[i]);
			} else if (arrayExpression[i] == ')') {
				while (stack.peek() != '(') {
					builder.append(stack.pop());
				}
				stack.pop();
			} else {
				if (stack.empty() || stack.peek() == '(') {
					stack.push(arrayExpression[i]);
				} else if (comparePriority(arrayExpression[i], stack.peek()) > 0) {
					stack.push(arrayExpression[i]);
				} else {
					while (stack.size() != 0 && stack.peek() != '(') {
						builder.append(stack.pop());
					}
					stack.push(arrayExpression[i]);
				}
			}
		}
		while (stack.size() != 0) {
			builder.append(stack.pop());
		}
		return builder.toString();
	}

	private static int comparePriority(char a, char b) {
		if (a == '*' || a == '/') {
			if (b == '*' || b == '/') {
				return 0;
			} else {
				return 1;
			}
		} else {
			if (b == '*' || b == '/') {
				return -1;
			} else {
				return 0;
			}
		}
	}
	
	private static int calculate(String infix) {
		DLLStack<Integer> intStack = new DLLStack<Integer>();
		char[] postfixExpression = infix.toCharArray();
		int a, b;
		
		for(int i=0; i < postfixExpression.length; i++) {
			switch(postfixExpression[i]) {
			case '*':
				b = intStack.pop();
				a = intStack.pop();
				intStack.push(a*b);
				break;
			case '/':
				b = intStack.pop();
				a = intStack.pop();
				intStack.push(a/b);
				break;
			case '+':
				b = intStack.pop();
				a = intStack.pop();
				intStack.push(a+b);
				break;
			case '-':
				b = intStack.pop();
				a = intStack.pop();
				intStack.push(a-b);
				break;
			default:
				intStack.push(Character.digit(postfixExpression[i], 10));
			}
		}
		return intStack.pop();
	}
}
