package javaQsp;

public class Fibnocci {
	public static void main(String args[]) {
		FibinocciMethod(13);
	}

	public static void FibinocciMethod(int n) {
		int i = 0;
		int j = 1;
		System.out.println(i + " " + j);
		for (int k = 0; k <= n; k++) {
			k = i + j;
			System.out.println(k);
			i = j;
			j = k;
		}

	}

}
