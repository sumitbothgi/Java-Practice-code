package InnerClass;

class OuterCls
{
	int x=100;
	
	// Statc Inner class
	public static class InnerCls
	{
		public void m1()
		{
			System.out.println("Hello! this is a satic inner class...");
		}
		
	}
	public static void main(String[] args) 
	{
		OuterCls ref1 = new OuterCls();
		System.out.println(ref1.x);
		OuterCls.InnerCls ref2 = new OuterCls.InnerCls();
		ref2.m1();
	}
}


