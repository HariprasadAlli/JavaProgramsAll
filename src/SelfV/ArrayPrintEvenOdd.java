package SelfV;

public class ArrayPrintEvenOdd {
	
	public static void main(String args[]) {
		ArrayEvenOdd();
}
	
	public static void ArrayEvenOdd() {
		
		int[] array = {1,2,3,4};
		int k = 3;
		for(int i = 0; i<array.length; i++) {
			if(array[i]%2==0) {
				System.out.println(array[i]);
			}
		}
		for(int i = 0; i<array.length; i++) {
			if(array[i]%2!=0) {
				System.out.println(array[i]);
			}
		}
	    
	}

}
