package com.omwwmo.exam11.book02p500;

public class Member {
	private String id;
	
	public Member(String id) {
		this.id = id;
	}

	public String getId() {
		return id;
	}

	@Override
	public boolean equals(Object obj) {
		// TODO Auto-generated method stub
		if (obj instanceof Member target) {
			if (id.equals(target.getId())) {
				return true;
			}
		}
		return false;
	}
	
	
}
