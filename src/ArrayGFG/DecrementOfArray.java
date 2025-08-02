package ArrayGFG;

import java.lang.reflect.Array;
import java.util.Arrays;

public class DecrementOfArray {
	
	public static int[] decrementArrayElements(int[] arr) {

		
	    for(int i = 0; i< arr.length; i++){
	        arr[i] = arr[i]-1;
	        
	    }
	    
	    return arr;
	}
	
	
	public static void main(String args[]) {
		int[] arr1 = {10, 12, 0, 13};
		int[] result = decrementArrayElements(arr1);
		
		System.out.println(Arrays.toString(result));
	}

}
