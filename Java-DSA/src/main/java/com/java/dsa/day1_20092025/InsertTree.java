package com.java.dsa.day1_20092025;

public class InsertTree {
	
	public static void main(String[] args) {
		
		BST bst = new BST();
		bst.node = bst.insertTree1(bst.node, 10);
		bst.insertTree1(bst.node, 20);
		bst.insertTree1(bst.node, 30);
		bst.insertTree1(bst.node, 40);
		
		InsertTree in = new InsertTree();
		in.inOrder(bst.node);
	}
	
//	public  TreeNode insertTree1(TreeNode node,int val) {
//		if(node==null) {
//			return new TreeNode(val);
//		} else if(val <node.val) {
//			node.left = insertTree1(node.left, val);
//		}
//		else {
//			node.right = insertTree1(node.right,val);
//		}
//		return node;
//	}
	
	public void inOrder(TreeNode node) {
		if(node !=null) {
		inOrder(node.left);
		System.out.println(node.val);
		inOrder(node.right);
		}
		
	}

}
