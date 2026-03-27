package com.omwwmo.exam18;

import java.util.Iterator;
import java.util.NoSuchElementException;

public class DLinkedList<E> implements List<E>{
	private int size;
	private Node<E> head;
	private Node<E> tail;
	
	private class Node<E> {
		private Node<E> next;
		private Node<E> prev;
		private E data;
		
		private Node(E element) {
			this.data = element;
			this.next = null;
			this.prev = null;
		}
	}

	@Override
	public void add(E element) {
		// TODO Auto-generated method stub
		Node<E> newNode = new Node<E>(element);
		
		if(head == null) {
			head = tail = newNode;
		}else {
			tail.next = newNode;
			newNode.prev = tail;
			tail = newNode;
		}
		size++;
	}

	@Override
	public void add(int index, E element) {
		// TODO Auto-generated method stub
		checkBoundInclusive(index);
		if(index == size) {
			add(element);
			return;
		}
		
		Node<E> newNode = new Node<E>(element);
		
		Node<E> x = head;
		for(int i=0; i < index; i++) {
			x = x.next;
		}
		
		if(index == 0) {
			newNode.prev = x.prev;
			x.prev = newNode;
			newNode.next = x;
			head = newNode;
		}else {
			x.prev.next = newNode;
			newNode.prev = x.prev;
			newNode.next = x;
			x.prev = newNode;
		}
		
		size++;
	}

	@Override
	public E get(int index) {
		// TODO Auto-generated method stub
		checkBoundExclusive(index);
		
		Node<E> x = head;
		for (int i = 0; i < index; i++) {
			x = x.next;
		}
		return x.data;
	}

	@Override
	public E remove(int index) {
		// TODO Auto-generated method stub
		checkBoundExclusive(index);
		Node<E> x = head;
		for(int i=0; i < index; i++) {
			x = x.next;
		}
		
		if(index == 0) {
			if(size == 1) {
				head = null;
				tail = null;
			}else {
				x.next.prev = x.prev;
				head = x.next;
			}
		}else if(x == tail) {
			x.prev.next = x.next;
			tail = x.prev;
		}else {
			x.prev.next = x.next;
			x.next.prev = x.prev;
		}
		size--;
		return x.data;
	}

	@Override
	public void removeALL() {
		// TODO Auto-generated method stub
		Node<E> x = head;
		
	    while( x != null ){
	       Node<E> next = x.next;
	       x.next = null;
	       x.prev = null;
	       x = next;
	    }
	    head = null;
	    tail = null;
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
			private Node<E> pos = head;
			
			@Override
			public boolean hasNext() {
				// TODO Auto-generated method stub
				return (pos != null);
			}
			@Override
			public E next() {
				// TODO Auto-generated method stub
				if(pos == null)
					throw new NoSuchElementException();
				E data = pos.data;
				pos = pos.next;
				return data;
			}
			
		};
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
}
