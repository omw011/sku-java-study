package com.omwwmo.exam02;

public class ArrayTest04_1 {
	public static void main(String[] args) {
		int sales[] = { 52, 62, 30, 95, 77, 0, 100 };
		char graph[][] = new char[10][7];
		
		int row = 10;
		int column = 7;
		
		// create graph2
		char graph2[][] = new char[column][row];
		
		// insert result in graph2
		for (int i = 0; i < column; i++) {
			int num = sales[i] / 10;
			
			for (int j = 0; j < num; j++) {
				graph2[i][j] = '0';
			}
			for (int k = num; k < row; k++) {
				graph2[i][k] = '.';
			}
		}
		
		// insert result in graph
		for (int i = 0; i < row; i++) {
			for (int j = 0; j < column; j++) {
				graph[i][j] = graph2[j][row - i - 1];
			}
		}
		
		// print
		for(char[] rowOfGraph: graph) {
			for(char result: rowOfGraph) {
				System.out.print(result + " ");
			}
			System.out.println("\n");
		}
		
	}
}
