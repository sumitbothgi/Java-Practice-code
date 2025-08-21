package InnerClass;

abstract class AnonymousOuterCls
{
	//abstract method 
	abstract public int M1(int a, int b);
		
	public static void main(String[] args)
	{
		AnonymousOuterCls ref = new AnonymousOuterCls()
				//anonymous class
				{
					@Override
					public int M1(int a, int b) 
					{
						return a+b;
					}
					
				};
				System.out.println(ref.M1(100,250));
	}
}
