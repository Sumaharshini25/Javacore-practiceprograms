package wipro;

public class ArraysExample {
	public static void main(String args[]) {
		//int[] student;
		//student=new int[4];
		int size=4;
		int[]student=new int[size];
		
		System.out.println(student.length);
		student[0] =101;
		student[1] =102;
		student[2] =103;
		student[3] =104;
		
		System.out.println("The array element at a paticular index no i.e.3:"+student[2] );
		//for(int i=0;i<student.length;i++)
		//{
			//System.out.println(student[i]);
		//}
		for(int itr : student)
		{
			System.out.println(itr);
		}
	}
}
