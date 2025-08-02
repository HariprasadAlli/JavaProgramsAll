package LiveCoding;

import java.util.Scanner;

public class aebcbda_Charsaswell {
	
		
		public static void palindromeDeletions(String str) {
			char arr[] = str.toCharArray();
			int count = 0, j=0;
			char deletedWords[]= new char[arr.length];
			for(int i = 0; i<arr.length;i++) {
				if(arr[i]!=arr[arr.length-i-1]) {
					count++;
					deletedWords[j]=arr[i];
					j++;
				}
				
			}
			System.out.println(count);
			System.out.print("Characters to be deleted: ");
			for(char b: deletedWords) {
				System.out.print(b + " ");
				
			}
		}

		
		public static void main(String args[]) {
			Scanner sc = new Scanner(System.in);
			System.out.println("Enter the String: ");
			String value = sc.nextLine();
			System.out.println("number of deletions are: ");
			palindromeDeletions(value);
		}
	}



