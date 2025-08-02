package stringsGFG;

public class PalindromeString {
	
	public static void main(String args[]) {
		palindrome("hari");
	}
	
	public static void palindrome(String org) {
		String dup = org;
		String reverse = "";
		for(char i = 0; i< org.length(); i++) {
			 reverse = org.charAt(i) + reverse;
		}
		
		System.out.println(reverse);
	}

}
