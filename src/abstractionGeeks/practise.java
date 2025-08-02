package abstractionGeeks;

public class practise {

	public static void main(String args[]) {
		int[] array = { 1, 2, 3, 2, 4, 1 };
		int count;
		int N = 6;

		for (int i = 0; i < N; i++) {
			count = 0;
			for (int j = 0; j < N; j++) {
				if (array[j] == array[i]) {
					count++;
				}
			}

			if (count == 1) {
				System.out.println(array[i]);

			}
		}
	}

}
