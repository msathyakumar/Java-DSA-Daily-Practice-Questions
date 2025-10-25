package com.java.dsa.day1_20092025;

public class BST {
	
	TreeNode node;
	
	public  TreeNode insertTree1(TreeNode node,int val) {
		if(node==null) {
			return new TreeNode(val);
		} else if(val <node.val) {
			node.left = insertTree1(node.left, val);
		}
		else {
			node.right = insertTree1(node.right,val);
		}
		return node;
	}

}
