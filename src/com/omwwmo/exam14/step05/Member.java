package com.omwwmo.exam14.step05;

public class Member {
	private String name;
	private String id;
	
	public Member() {
		System.out.println("Member() 실행");
	}
	
	public Member(String id) {
		this.id = id;
		System.out.println("Member(String id) 실행");
	}
	
	public Member(String name, String id) {
		this.name = name;
		this.id = id;
		System.out.println("Member(String name, String id) 실행");
	}
}
