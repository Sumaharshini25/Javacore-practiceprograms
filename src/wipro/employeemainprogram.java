package wipro;
import java.util.Scanner;
public class employeemainprogram {
	public static void main(String[] args) 
	{
		//Creating array for Employee1
		Scanner sc= new Scanner(System.in);
		while(true)
		{
			System.out.println(" 1: add");
			System.out.println("Enter 2: view");
			System.out.println("Enter 3: update");
			System.out.println("Enter 4: search");
			System.out.println("Enter 5: delete");
			System.out.println("Enter 6: exit");
			System.out.println("Enter your choice");
			int choice=sc.nextInt();
			switch(choice)
			{
				case 1:
					Employee1.Add();
					break;
				case 2:
					Employee1.View();
					break;
				case 3:
					Employee1.Update();
					break;
				case 4:
					Employee1.Search();
					break;
				case 5:
					Employee1.Delete();
					break;
				case 6:
					Employee1.Exit();
					break;
				default:
					System.out.println("Invalid Choice");
			}
		}
	}

}
