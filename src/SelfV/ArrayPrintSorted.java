package SelfV;

public class ArrayPrintSorted {

	public static void main(String args[]) {
		ArraySorted();
	}

	public static void ArraySorted() {
		int arr[] = { 1, 2, 3, 4};
		boolean isSorted = false;
		for (int i = 0; i < arr.length-1; i++) {
			if(arr[i] < arr[i + 1]) {
				isSorted = true;
				break;
			}
			
		}

		if (isSorted) {
			System.out.println("sorted");
		} else {
			System.out.println("not sorted");
		}

	}
}