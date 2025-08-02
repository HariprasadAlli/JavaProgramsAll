package LiveCoding;

import java.util.Scanner;

public class aebcbda {
	
	public static void palindromeDeletions(String str) {
		char arr[] = str.toCharArray();
		int count = 0; 
		for(int i = 0; i<arr.length;i++) {
			if(arr[i]!=arr[arr.length-i-1]) {
				count++;
			}
			
		}
		System.out.println(count);
	}

	
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the String: ");
		String value = sc.nextLine();
		System.out.println("number of deletions are: ");
		palindromeDeletions(value);
	}
}
