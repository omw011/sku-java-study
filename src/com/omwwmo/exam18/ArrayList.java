package com.omwwmo.exam18;

import java.util.Iterator;
import java.util.NoSuchElementException;

public class ArrayList<E> implements List<E> {
	private int size;	// 현재 저장하고 있는 데이터의 개수
	private E[] data;	// 배열
	
	public ArrayList() {
		this.size = 0;
		resize();
	}
	private void resize() {	// 최초의 배열 생성 또는 배열 사이즈 변경
		if (size == 0) {
			data = (E[])new Object[10];
		} else {
			E[] newData = (E[])new Object[size + 10];
			System.arraycopy(data, 0, newData, 0, size);	// 배열 카피
			data = newData;
		}
	}

	@Override
	public void add(E element) {
		// TODO Auto-generated method stub
		if (data.length == size) {
			resize();
		}
		data[size++] = element;
	}

	@Override
	public void add(int index, E element) {
		// TODO Auto-generated method stub
		checkBoundInclusive(index);
		if (data.length == size) {
			resize();
		}
		if (index != size)
			System.arraycopy(data, index, data, index + 1, size - index);
		data[index] = element;
		size++;
	}

	@Override
	public E get(int index) {
		// TODO Auto-generated method stub
		checkBoundExclusive(index);
		return data[index];
	}
	
	private void checkBoundExclusive(int index) {	// 인덱스 범위 체크
		if (index < 0 || index >= size) {
			throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
		}
	}
	
	private void checkBoundInclusive(int index) {	// 인덱스 범위 체크
		if (index < 0 || index > size) {
			throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
		}
	}

	@Override
	public E remove(int index) {
		// TODO Auto-generated method stub
		checkBoundExclusive(index);
		E r = data[index];
		if (index != --size)
			System.arraycopy(data, index + 1, data, index, size - index);
		return r;
	}

	@Override
	public void removeALL() {
		// TODO Auto-generated method stub
		size = 0;
	}

	@Override
	public int size() {
		// TODO Auto-generated method stub
		return size;
	}
	
	@Override
	public Iterator<E> iterator() {
		// TODO Auto-generated method stub
		return new Iterator<E>() {
			private int pos = 0;
			private int size = size();

			@Override
			public boolean hasNext() {
				// TODO Auto-generated method stub
				return pos < size;
			}

			@Override
			public E next() {
				// TODO Auto-generated method stub
				if (pos >= size) {
					throw new NoSuchElementException();
				}
				return data[pos++];
			}
			
		};
	}

}
