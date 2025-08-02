package SelfV;

public class MissingNumberinArray {
	
	public static void main(String args[]) {
		MissingNumber();
	}
	
	public static void MissingNumber() {
		int[] numbers = {1, 2, 4, 3, 6, 7, 8, 5, 10};
		int n =10;
		int sum = n * (n+1)/2;
		int actualsum = 0;
		for(int num : numbers) {
			actualsum = actualsum + num;
		}
		System.out.println(sum-actualsum);
	}

}
