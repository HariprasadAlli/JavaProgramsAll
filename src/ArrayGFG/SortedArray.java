package ArrayGFG;

public class SortedArray {

	public static void isSortedArray() {
		int[] array = { 4, 3, 3, 5 };

		for (int i = 0; i < array.length - 1; i++) {
			if (array[i] < array[i+1]) {
				System.out.println("Not Sorted");// 1, 2, 5, 4 in this case 5>4 so if executes -not sorted
				return;
			}

		}
		System.out.println("Sorted");

	}

	public static void main(String[] args) {
		isSortedArray();
	}

}
