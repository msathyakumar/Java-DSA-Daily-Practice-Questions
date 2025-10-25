package com.java.dsa.day1_06092025;

public class RecursionPrintNNum {
	
	public static void main(String[] args) {
//		printNnum(5);
		var res = factorialNum(5);
		System.out.println(res);
	
	}
	
	public static void printNnum(int n) {
		// base case
		if(n<=0) {
			return;
		}
		
		// recursion case
		System.out.println(n);
		printNnum(n-1);
		
	}
	
	public static int factorialNum(int n) {
		//base case
		if(n==1) { // if(n<1)
			return 1;
		}
		
		// rec case 
		return n*factorialNum(n-1);
	}

}
