package com.java.dsa.day1_06092025;

public class PalindromeCheck {
	
	public static void main(String[] args) {
		var res = isPalindrome("sykmkys",0,6);
		System.out.println(res);
//		
//		String s = "eye";
//		String res = reverse(s);
//		if(res.equals(s)) {
//			System.out.println("Palindrome "+s+" "+res);
//		} else {
//			System.out.println("Not a palindrome "+s+" "+res);
//		}
	}
	
	public static boolean isPalindrome(String s, int i, int j) {
		if(i==j) {
			return true;
		}
		
		if(s.charAt(i)!=s.charAt(j)) {
			return false;
		}
		return isPalindrome(s, i+1, j-1);
	}
	
	public static String reverse(String s) {
		// if str len is 1 or str is null break
		
		if(s==null||s.length()==1) {
			return s;
		}
		
		return reverse(s.substring(1))+s.charAt(0);
	}

}
