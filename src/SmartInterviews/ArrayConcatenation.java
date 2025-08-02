package SmartInterviews;

public class ArrayConcatenation {
	
	public static void main(String args[]) {
		int N = 3;
		int[] A = {1, 2, 3};
		int[] B = new int[2 * N];
		for(int i = 0; i<N; i++) {
			B[i]= A[i];
		}
		for(int i = 0; i<N; i++) {
			B[i+N]= A[i];
		}
		for(int i = 0; i<2*N; i++) {
			System.out.print(B[i]+ " ");
		}
		
	}

}
