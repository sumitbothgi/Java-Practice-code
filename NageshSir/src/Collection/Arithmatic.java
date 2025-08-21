package Collection;

public class Arithmatic {
	public static void main(String[] args) {
		System.out.println("programing start");
		System.out.println(1);
		System.out.println(2);
		try
		{
		System.out.println(1/0);
		}
		catch(ArithmeticException ref)
		{
			System.out.println("Handle expection");
		}
		System.out.println(4);
		System.out.println(5);
	}

}
