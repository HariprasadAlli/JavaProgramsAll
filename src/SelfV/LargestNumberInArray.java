package SelfV;

import javax.swing.plaf.basic.BasicInternalFrameTitlePane.MaximizeAction;

public class LargestNumberInArray {
	
	public static void main(String args[]) {
		secondlargest();
	}
	
	public static void secondlargest() {
		int[] Array = {1, 3, 2, 5, 4};
		int MarxArray = Array[0];
		for(int i = 0; i< Array.length; i++) {
			if(MarxArray < Array[i] ) {
				MarxArray = Array[i];
			}
			
		}
		System.out.println(MarxArray);
	}

}
