package com.omwwmo.exam18;

public interface List<E> extends Iterable<E> {
	void add(E element);				// 맨 뒤에 element 추가
	void add(int index, E element);	// index 의 element 추가
	E get(int index);			// index 의 element 가져오기
	E remove(int index);		// index 의 element 제거
	void removeALL();			// element 전부 제거
	int size();					// 크기 구하기
}
