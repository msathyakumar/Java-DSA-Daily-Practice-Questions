package com.java.dsa.day1_06092025;

public class ReverseAString {
	
	public static void main(String[] args) {
		var res = reverseStr("eye");
		System.out.println(res);
	}
	
	public static String reverseStr(String s) {
		
		if(s==null || s.length()==1) {
			return s;
		}
		
		return reverseStr(s.substring(1))+s.charAt(0);
	}

}
