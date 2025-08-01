package wipro;
import java.util.Scanner;
public class StringFunctions {
	public static void main(String args[]) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the string");
		String email = sc.nextLine().trim().toLowerCase();
		if(email.contains("@"))
		{
			System.out.println("valid email format");
		}
		else
		{
			System.out.println("Valis email formate is required");
		}
		
		//password
		System.out.println("Enter the password");
		String password = sc.next();
		if(password.equalsIgnoreCase("Admin@123"))
		{
			System.out.println("Password is correct");
		}
		else
		{
			System.out.println("Password is incorrect\n Tryagain");
		}
		
		String text = "sdfa adsfads fadff";
		String[] afterSplitting = text.split(" ");
		String value = afterSplitting[0];
		
		String values = "Java Class";
		
		String newvalue = new StringBuilder(values).reverse().toString();
		System.out.println("The new value after reversing is:" + newvalue);
		StringBuilder sb = new StringBuilder("Suma");
	}

}
