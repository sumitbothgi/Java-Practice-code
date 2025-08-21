package Practice;

public class Recursion 
{
	public static void alpha(char ch)
	{
		if(ch<='Z')
		{
			System.out.println(ch +" ");
			alpha((char) (ch+1));
		}
	}
	public static void main(String[] args) 
	{
		alpha('A');
	}
	
	
}