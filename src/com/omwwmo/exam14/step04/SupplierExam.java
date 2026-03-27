package com.omwwmo.exam14.step04;

import java.util.function.Supplier;

public class SupplierExam {
	public static void main(String[] args) {
		Supplier<String> lotto = () -> {
			int[] numbers = new int[6];
			StringBuilder builder = new StringBuilder();
			int index = 0, temp;
			while (index < 6) {
				temp = (int)(Math.random() * 45) + 1;
				if (isExist(temp, index, numbers)) {
					continue;
				}
				else {
					numbers[index] = temp;
					index++;
				}
			}
			for (int i = 0; i < numbers.length; i++) {
				builder.append(numbers[i] + " ");
			}
			return builder.toString();
		};
		
		System.out.println("로또 번호: " + lotto.get());
	}
	
	private static boolean isExist(int num, int index, int[] array) {
		boolean checked = false;
		for(int i = 0; i < index; i++) {
			if(array[i] == num) {
				checked = true;
				break;
			}
		}
		return checked;
	}
}
