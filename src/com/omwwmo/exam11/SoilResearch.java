package com.omwwmo.exam11;

import java.util.StringTokenizer;

public class SoilResearch {
	public static void main(String[] args) {
		String data1 = args[0];
		String[] elements = getElements(data1);
		printElement(elements);	// 각 성분을 콘솔에 출력
		
		String data2 = args[1];
		double[][] samples = getSamples(data2);
		printSamples(samples);	// 2차원 배열 형태로 성분 함량을 출력
		
	}
	
	public static String[] getElements(String inputElementString) {
		String[] elements = inputElementString.split(",");
		return elements;
	}
	
	public static double[][] getSamples(String inputElementString) {
		String[] samples1 = inputElementString.split("<>");
		String[] samples2 = samples1[0].split(",");
		double[][] samples = new double[samples1.length][samples2.length];
		for (int i = 0; i < samples1.length; i++) {
			String[] temp = samples1[i].split(",");
			for (int j = 0; j < samples2.length; j++) {
				samples[i][j] = Double.parseDouble(temp[j]);
			}
		}
		return samples;
	}
	
	public static void printElement(String[] array) {
		for (int i = 0; i < array.length; i++) {
			System.out.print(array[i] + " ");
		}
		System.out.println();
	}
	
	public static void printSamples(double[][] samples) {
		for (int i = 0; i < samples.length; i++) {
			for (int j = 0; j < samples[0].length; j++) {
				System.out.printf("%2.1f  ", samples[i][j]);
			}
			System.out.println();
		}
	}
}
