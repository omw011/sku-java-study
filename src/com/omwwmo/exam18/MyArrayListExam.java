package com.omwwmo.exam18;

public class MyArrayListExam {
	public static void main(String[] args) {
		List<Integer> list = new ArrayList<>();
		
		list.add(1);
		list.add(2);
		list.add(3);
		list.add(4);
		list.add(5);
		list.add(6);
		list.add(7);
		list.add(8);
		list.add(9);
		list.add(10);
		list.add(11);
		list.add(12);
		System.out.println("size: " + list.size());
		System.out.println();
		
		for (Integer i : list) {
			System.out.println(i);
		}
		System.out.println();
		
		list.add(0, -1);
		list.add(1, 0);
		list.remove(13);
		list.remove(12);
		list.remove(11);
		
		for (Integer i : list) {
			System.out.println(i);
		}
		System.out.println();
		
		System.out.println("index 0: " + list.get(0));
		System.out.println("index 1: " + list.get(1));
		System.out.println("index 2: " + list.get(2));
		System.out.println("index 3: " + list.get(3));
		System.out.println();
		
		list.removeALL();
		System.out.println("size: " + list.size());
		
		
	}
	
}
