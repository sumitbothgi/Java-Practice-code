package Collection;
import java.util.*;

public class StudentDetails 
{
	public static void main(String[] args) 
	{
		// object for map interface 
		HashMap Score = new HashMap();
		Scanner sc =new Scanner(System.in);
			
		System.out.println("Enter the name and marks:");
		System.out.println("==========================");
		//take a 5 input for user
		for(int i=1;i<=5;i++)
		{
			System.out.print("Enter the name of Student:");
			String name = sc.nextLine();
			System.out.print("Enter the  marks of Student:");
			int marks = sc.nextInt();
			
			Score.put(name, marks);
			
			Set s = Score.entrySet();
			
			for(Object obj:s)
			{
				System.out.println(obj);
			}
			
		}
		
		
	}

}



