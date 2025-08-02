package abstractionGeeks;

public class RegularJavaClassOne extends AbstractClassExample {

	@Override
	public void methodTwo() {
		System.out.println("Method Two in abstract class implemented in classone");
		
	}
	
	public static void main(String args[]) {
		RegularJavaClassOne Obj = new RegularJavaClassOne();
		Obj.methodOne();
		Obj.methodTwo();
		
		RegularJavaClassTwo Obj1 = new RegularJavaClassTwo();
		Obj1.methodOne();
		Obj1.methodTwo();
	}
	
	

}
