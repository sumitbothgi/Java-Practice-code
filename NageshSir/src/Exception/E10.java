package Exception;

public class E10 {

	public static void sheela()
	{
		System.out.println("hi baby");
		try 
		{
			sheela();
		}
		catch(StackOverflowError ref)
		{
			System.out.println("handle the exception");
		}
		catch(Exception ref)
		{
			System.out.println("by ");
		}
	}
	
	public static void main(String[] args) 
	{
		sheela();
		
	}

}
