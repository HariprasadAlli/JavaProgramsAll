package javaQsp;

public class PrimeNumber {
	
	public static void main(String args[]) {
		PrimeNumberMethod(31);
	}
	
	public static void PrimeNumberMethod(int n) {
		int count=0;
		int sum = 0;
		for(int i = 1; i<=31; i++) {
			if(n%i==0) {
				count++;
			}			
		}
		sum += count;
		System.out.println(sum);
		if(count ==2) {
			System.out.println("Prime Number "+ n);
		}
		else {
			System.out.println("Not a Prime Number " + n);
		}
	}

}
