package Exception;

import java.util.ArrayList;

public class E11 {

	public static void main(String[] args) 
	{
		System.out.println("programs start");
		ArrayList a = new ArrayList();
		
		a.add(10);
		a.add("sheela");
		
		//int i=1;
//		while(i<=3) 
//		{
//			a.add(25);
//		}
		while(true)
		{
			try {
			a.add(25);
			}
			catch(Error ref)
			{
				System.out.println("handle ");
			}
			//System.out.println("program ends");
			
		}
		
		
	}
	

}
