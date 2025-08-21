package Practice;

public class RecursionNum 
{
	public static void num(int x)
	{
		if(x<=100)
		{
			System.out.println(x+" ");
			num(x+1);
		}
	}
	public static void main(String[] args) 
	{
		num(1);
	}

}
