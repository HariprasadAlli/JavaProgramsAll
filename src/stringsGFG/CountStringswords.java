package stringsGFG;

public class CountStringswords {

	public static void main(String args[]) {
		countString();
	}

	public static void countString() {

		String str = "Hello";
		System.out.println(str.length());

		String[] words = str.split(" ");
		System.out.println(words.length);
	}

}
