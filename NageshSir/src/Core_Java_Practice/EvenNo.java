package Core_Java_Practice;

public class EvenNo 
{
	public static void main(String[] args) 
	{
		int count = 0;
		int num = 0;
		while(count<=100)
		{
			if(num%2==0) 
			{
				System.out.println("given number are Even number:"+num);
				count++;
			}
			num++;
		}
	}
}
