package com.zen;

public class BinaryDemo<T> {
	Node<T> root;
	public void insert(T t) {
		Node<T> newNode =new Node<>(t);
		if(root==null) {
			root=newNode;
		}else {
			left(root,root,newNode);
		}
	}
	public void left(Node<T> root,Node<T> current,Node<T> newNode) {
		if(current.left==null) {
			current.left=newNode;
			return;
			
		}else {
			right(root,root,newNode);
		}
		left(root,current.left,newNode);
	}
	public void right(Node<T> root,Node<T> current,Node<T> newNode) {
		if(current.right==null) {
			current.right=newNode;
			return;
		}

		right(root,current.right,newNode);
	}
}
