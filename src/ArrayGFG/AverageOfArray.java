package ArrayGFG;

public class AverageOfArray {
	public static void AverageArray() {
		int[] array = { 40, 30, 30, 20 };
		int sum =0;

		for (int i = 0; i < array.length; i++)  {
				sum = sum + array[i];
			}

		
		System.out.println(sum);
		
		int avg = sum/array.length;
		System.out.println(avg);

	}

	public static void main(String[] args) {
		AverageArray();
	}

}
