package wipro;

public class StringExample {
	public static void main(String[] args) {
		//Creating a string object using a literal
		String s = "suma"; //string pull in heap
		//Creating a string object using new keyword
		//String s1 = new String("suma");//Heap
		//String sl=s;
		
		System.out.println(s.hashCode());
		//this gives the actual memory identity where it is stored
		System.out.println(System.identityHashCode(s));
		//System.out.println(sl.hashCode());
		//System.out.println(sl==s);
		//creating a string object using new keyword
		String sl = new String("suma");
		
		//whenever the String class overrides
		//the hashcode() method then it is computing on the basis
		//of the content not the memory location
		//System.out.println(s1.hashCode());
		System.out.println(sl.hashCode());
		System.out.println(System.identityHashCode(sl));
		System.out.println(s==sl);
		System.out.println(s.equals(sl));
		
		
		String svalue ="suma";
		String svalue2="su" + "ma";
		
		System.out.println(svalue==svalue2);//true //it is compile time
		
		String svalue3="su";
		String svalue4="ma";
		String oldvalue="suma";
		String newvalue =svalue3+svalue4;//It will be evaluated at run time//it will be a new
		System.out.println(oldvalue==newvalue);//false
		System.out.println(oldvalue.equals(newvalue));
		
		String a = "suma";
		String b = new String("suma");
		
		String c = b; 
		
		System.out.println(a==b); //false 
		System.out.println(a==c); // false
		
		
		String a1 = "suma";
		String b1 = new String("suma");
		
		String c1 = b1.intern(); // we are manually telling to the compiler to put this string into the pool 
		
		System.out.println(a1==b1); //false 
		System.out.println(a1==c1); // true
	}
}

//literal
//new keyword
//hashcode()
//identityHashcode()
//concatenation at compile time and runtime
//==(comparing the memory reference)
//.equals(comparing the content)
//.intern()(forcing manually to use it as a string pool version)