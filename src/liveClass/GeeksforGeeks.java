package liveClass;

public class GeeksforGeeks {
	
	public static void main(String args[]) {
		forLoopExampleSecond(0, 5);
	}
	
	public static void forLoopExampleSecond(int startPoint, int endPoint){
	    for (int i = startPoint; i <= endPoint; i++) {
	        for(int j = i; j <= endPoint; j++) {
	            for(int k = j; k <= endPoint; k++) {
	            System.out.print(0);
	        }
	    }
	}

}
}
