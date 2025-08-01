package wipro;

public class StaticNonstatic {
	static int studentCount=0;
	String name;
	int age;
	
	StaticNonstatic(){
		studentCount++;
	}
	void show()
	{
		System.out.println(studentCount);
	}
	public static void main(String args[]) {
		StaticNonstatic staticobject = new StaticNonstatic();
		staticobject.show();
		
		StaticNonstatic staticobject1 = new StaticNonstatic();
		staticobject.show();
		
		StaticNonstatic staticobject2 = new StaticNonstatic();
		staticobject.show();
	}
}
