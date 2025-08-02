package SelfV;

public class firstDigit {

	public static void main(String args[]) {
		firstDigit(123);
	}

	public static int firstDigit(int n) {
		while (n > 0) {
			int num = n % 10;
			n = num / 10;
			if (n <= 9 && n > 0) {
				System.out.println(n);
			}

		}
		return n;
	}

}