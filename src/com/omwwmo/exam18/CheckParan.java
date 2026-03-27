package com.omwwmo.exam18;

import java.util.StringTokenizer;

public class CheckParan {
	public static void main(String[] args) {
		String expression = "[ a { b + c - ( a * 3 ) } + 4 ]";
		System.out.println(checkMatch(expression));
		
		expression = "a { b + c - ( a * 3 ) } + 4";
		System.out.println(checkMatch(expression));
		
		expression = "a { b + c - a * 3 } + 4";
		System.out.println(checkMatch(expression));
		
		expression = "[ a { b + c - ( a * 3 ) + 4 ]";
		System.out.println(checkMatch(expression));
		
		expression = "{a + b + c - ( a * 3 ) + 4 ]";
		System.out.println(checkMatch(expression));
		
		expression = "a + b + c - a * 3 + 4";
		System.out.println(checkMatch(expression));
	}
	
	public static boolean checkMatch(String expression) {
		DLLStack<String> stack = new DLLStack<String>();			// 스택 생성
		
		StringTokenizer st = new StringTokenizer(expression, " ");	// 토크나이저, 공백으로 문자 구분
		while (st.hasMoreTokens()) {
			String token = st.nextToken();
			switch(token) {
			case "[", "{", "(":										// 왼쪽 괄호면 push
				stack.push(expression);
				break;
			case "]", "}", ")":										// 오른쪽 괄호면 pop
				if (stack.empty()) return false;					// 스택이 비어있으면 false (오른쪽 괄호 개수가 더 많은 경우)
				String s = stack.pop();
				if (s != expression) return false;					// 괄호의 짝이 맞지 않으면 false
			}
		}
		if (!stack.empty()) return false;							// 문자열 조사 완료 후 스택에 괄호가 남아있으면 false (왼쪽 괄호 개수가 더 많은 경우)
		return true;												// 문자열이 비어있으면 true
	}
}
