package SelfV;

import javax.swing.plaf.basic.BasicInternalFrameTitlePane.MaximizeAction;

public class SecondLargestNumberInArray {

	public static void main(String args[]) {
		secondlargest();
	}

	public static void secondlargest() {
		int[] Array = { 1, 3, 2, 5, 4 };
		int MarxArray = Array[0];
		int secMax = Array[0];
		for (int i = 0; i < Array.length; i++) {
			if (MarxArray < Array[i]) {
				secMax = MarxArray;
				MarxArray = Array[i];
			} else if (Array[i] > secMax && Array[i] != MarxArray) {
				secMax = Array[i];
			}

		}
		System.out.println("max Array: " + MarxArray);
		System.out.println("Sec Max Array: " + secMax);
	}

}
