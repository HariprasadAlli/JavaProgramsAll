package SelfV;

import java.util.Scanner;

public class InputReader {

	public static void main(String args[]) {
		
		reading();

	}

	public static void reading() {

		Scanner sc = new Scanner(System.in);
		int a = sc.nextInt();
		int b = sc.nextInt();
		sc.nextLine();
		String s = sc.nextLine();
		System.out.println(a);
		System.out.println(b);
		System.out.println(s);

	}

}
