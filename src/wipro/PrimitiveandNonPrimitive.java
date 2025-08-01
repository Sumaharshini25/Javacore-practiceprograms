package wipro;

public class PrimitiveandNonPrimitive {
	public static void main(String args[]) {
		//Primitive data types -- Basic built in types that stores values directly in memory
		
		String firstName = "Niti Dwivedi"; 	 // String is immutable
		int[]  arr = {3,4,5};
		//Any noun -- Class is a blueprint or a template which is a non-primitive data type which 
		// declares the different types of data 
		class Employee {String name ;int age; int empId;}
		{
		//To access the class we use object of a class
		Employee e = new Employee();
		System.out.println(e.name);
		}
		//Interface is also a blueprint of all abstract methods to declare it 
		interface Swiggy {void order();}
		
		//Enum is a special class that represents a group  of named constants (unchangeable, predefined value)
		enum Day
		{
			Monday , Tuesday , Wednesday , Thurday , Friday ,Saturday , Sunday
		}
	     // To access these values 
		Day today =  Day.Monday;
		
		//It's introduced in Java 16
		// Record - It is a compact, immutable data class that automatically provides getter, toString(),
		//equals(), hashCode(), constructor
		
		 record User(String name ,  int age) {}
		 //How to acces
		  User user = new User("Niti" , 34);
		}
	}


