package SelfV;

public class UniqueElementsPrint {

	public static void main(String args[]) {
		UniqueElements();
	}

	public static void UniqueElements() {
		int[] A = { 1, 2, 3, 3, 2, 4 };
		int N = 6;
		int count;
		for (int Array : A) {
			count = 0;
			for (int i = 0; i < N; i++) {
				if (Array == A[i]) {
					count++;
				}
			}

			if (count <= 1) {
				System.out.println(Array);
			}
		}

	}
}
