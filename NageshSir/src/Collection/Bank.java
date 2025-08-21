package Collection;

interface ATM
{
	public static void withdraw() 
	{
			
	}
}

public abstract class Bank implements ATM 
{
	public static void main(String[] args) {
		
		
		System.out.println("program start");
		
	
		System.out.println("progam ends ");
		
	}

	abstract void withdraw();
	
	
}
