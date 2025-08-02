package interfaceSampleGeeks;

public class InterfaceClass implements InterfaceFirst, InterfaceSecond {

	@Override
	public void methodtwoofInterfacetwo() {
		System.out.println("Method One");

	}

	@Override
	public void methodOneofInterfaceOne() {
		System.out.println("Method Two");

	}

	public static void main(String args[]) {
		InterfaceClass obj = new InterfaceClass();
		obj.methodOneofInterfaceOne();

	}

}
