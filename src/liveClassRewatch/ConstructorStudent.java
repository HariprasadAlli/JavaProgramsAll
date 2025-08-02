package liveClassRewatch;

public class ConstructorStudent {

	public ConstructorStudent() {
		System.out.println("Contructor Student I am");
	}
	public ConstructorStudent(int rollno) {
		System.out.println("Contructor Student for roll number");
	}
	

	public void studentDetails(String name, int age) {
		System.out.println("Name is - " + name);
		System.out.println("Age is - " + age);
	}

	public static void main(String[] args) {
		ConstructorStudent s1 = new ConstructorStudent();
		s1.studentDetails("Hari", 27);
		
		s1.studentDetails("Venu", 25);
		ConstructorStudent s2 = new ConstructorStudent(25);

	}

}
