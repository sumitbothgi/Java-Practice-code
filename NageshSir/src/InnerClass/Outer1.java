package InnerClass;

public class Outer1 
{
	
	int x=100;
	
	//non static inner class
	class InnerCls
	{
		public void m2() 
		{
			System.out.println("hello for non static inner class");
		}
	}

	public static void main(String[] args) 
	{
		Outer1 ref1 = new Outer1();
		System.out.println(ref1.x);
		
        // Create an instance of the non-static inner class
		Outer1.InnerCls ref2 = ref1.new InnerCls();
		ref2.m2();
	}

}
