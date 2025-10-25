package com.java.dsa.day1_06092025;

public class Prob_2_FibonacciSeries {
	
	public static void main(String[] args) {
		// print n fibonacci num
//		int num=10;
//		for(int i = 0;i<num;i++) {
//			System.out.println(fibinacciSeries(i));
//		}
		
		// print nth fibonacci num
		var res = fibinacciSeries(10);
		System.out.println(res);
	}
	
	public static int fibinacciSeries(int n) {
		// current values = sub of last 2 values. 0 1 1 2 3 5 8 13 21 34 55
		
		// base case if i==n break, 
		if(n<=1) {
			return n;
		}
		return fibinacciSeries(n-1)+fibinacciSeries(n-2);
//		return fibinacciSeries(n-1)+fibinacciSeries(n-2);
		
	}

}
