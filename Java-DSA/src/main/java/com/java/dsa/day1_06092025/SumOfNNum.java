package com.java.dsa.day1_06092025;

public class SumOfNNum {
	
	public static void main(String[] args) {
		System.out.println(sum(5));
	}
	
	public static int sum(int n) {
		if(n<=0) {
			return 0;
		}
		return n+sum(n-1);
	}

}
