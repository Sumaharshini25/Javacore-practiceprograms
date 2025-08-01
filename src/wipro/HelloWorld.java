package wipro;

import java.util.Scanner;

public class HelloWorld {
	//Entry point of your java program
	//static is a keyword which can be called by the compiler without any object
	//void : this is method does not return any value
	//main : the name of methods recognized by the JVM as an entry point
	//String[] args :String is a class and[]means an array so it's an array of strings that can receive command line aurguments 
	public static void main(String args[]) {
		//is used to print output to the console then followed by a new line character.
		//System is a class,out is a reference variable,println is a method of printStream class
		//another reference variable of a system class is in err
		System.out.println("Hello java");
		
		Scanner sc = new Scanner(System.in);
		String var =sc.next();
		System.err.print("Error in your program");
	}

}
