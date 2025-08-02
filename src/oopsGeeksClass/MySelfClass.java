package oopsGeeksClass;

public class MySelfClass extends FatherClass {
	public static void main(String args[]) {
		LandofFather();
		gold();
		
		GrandFatherClass Obj = new GrandFatherClass();
		Obj.gold();
		
		// OR
		
		GrandFatherClass.gold();
	}

}
