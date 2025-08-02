package SelfV;

public class ArrayPrintLessthanK {

	
	public static void main(String args[]) {
		ArrayLess();
}
	
	public static void ArrayLess() {
		
		int[] array = {1,2,3, 4};
		int k = 3;
		for(int i = 0; i<array.length; i++) {
			if(array[i]<k) {
				System.out.println(array[i]);
			}
		}
	    
	}
}
