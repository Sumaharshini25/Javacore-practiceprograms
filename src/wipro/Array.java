package wipro;
import java.util.Arrays;

class employee{
	int id;
	String name;
	int[] feedback;
	
	employee(int id,String name,int[] feedback){//constructor
		this.id=id;
		this.name=name;
		this.feedback=feedback;
		
	}

	@Override
	public String toString() {
		return "employee [id=" + id + ", name=" + name + ", feedback=" + Arrays.toString(feedback) + "]";
	}
}
public class Array {
	public static void main(String args[]) {
		employee e1 = new employee(1,"Suma",new int[] {5,5,5});
		employee e2 = new employee(2,"harshini",new int[] {5,4,5});
		
		System.out.println(e2);
	}
	
}
