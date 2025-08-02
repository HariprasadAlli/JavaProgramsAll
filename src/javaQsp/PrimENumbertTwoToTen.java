package javaQsp;

public class PrimENumbertTwoToTen {
	public static void main(String args[]) {
		PrimeNumberTwoToTenMethod();
	}

	public static void PrimeNumberTwoToTenMethod() {
		
		for(int num =2; num<=10; num++) {
			int count = 0;
		for (int i = 1; i <= num; i++) {
			if (num % i == 0) {
				count++;
			}
		}
		if (count == 2) {
			System.out.println("Prime Number " + num);
		}
		
	}

}
}
