package com.omwwmo.exam18;

import java.util.StringTokenizer;

public class InToPostExam {
	public static void main(String[] args) {
		String ex1 = "2 * 1 + 3 / 2";
		String ex2 = "( 1 + 2 ) * ( 3 / 4 ) + ( 5 + ( 6 - 7 ) )";
		
		System.out.println(infixToPostfix(ex1));
//		System.out.println(calculate(infixToPostfix(ex1)));
		System.out.println();
		System.out.println(infixToPostfix(ex2));
//		System.out.println(calculate(infixToPostfix(ex2)));
		
	}
	private static String infixToPostfix(String expression) {
		DLLStack<String> stack = new DLLStack<String>();
		StringBuilder sb = new StringBuilder();
		
		StringTokenizer st = new StringTokenizer(expression, " ");
		while (st.hasMoreTokens()) {
			String token = st.nextToken();
			switch(token) {
			case "+", "-", "*", "/":
				if (!stack.empty()) {	// 스택이 비어있지 않다면
					if ((token.equals("*") || token.equals("/")) && (stack.peek().equals("+") || stack.peek().equals("-")))	// top 연산자보다 우선순위가 높으면 push
						stack.push(token);
					else {	// top 연산자보다 우선순위가 낮거나 같으면
						while (!stack.empty() && !((token.equals("*") || token.equals("/")) && (stack.peek().equals("+") || stack.peek().equals("-")))) {
							sb.append(stack.peek());
							stack.pop();
						}
						stack.push(token);
					}
				}
				else {
					stack.push(token);
				}
				break;
			case "(":
				stack.push(token);
				break;
			case ")":
				while (!stack.peek().equals("(")) {
					sb.append(stack.peek());
					stack.pop();
				}
				stack.pop();
				break;
			default:
				sb.append(token);
				break;
			}
		}
		while (!stack.empty()) {
			sb.append(stack.peek());
			stack.pop();
		}
		return sb.toString();
	}
	
	private static int calculate(String postfix) {
		
		return 0;
	}
}
