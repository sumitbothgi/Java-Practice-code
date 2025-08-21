//package Collection;
//
//class Mango1
//{
//	
//}
//class Driver3
//{
//	public static void main(String[] args)
//	{
//		Mango1 ref1 =new Mango1();
//		Mango1 ref2 = new Mango1();
//		System.out.println(ref1);
//		System.out.println(ref2);
//		System.out.println();
//		
//		System.out.println("Hexa Decimal code: "+ref1.hashCode());
//		System.out.println("Hexa Decimal code: "+ref2.hashCode());
//	}
//}

package Collection;
class Mango2
{
	@Override
	public int hashCode()
	{
		return 10;
		
	}
}

class Driver3
{
	/**
	 * @param args
	 */
	public static void main(String[] args)
	{
		Mango2 M1= new Mango2();
		
		System.out.println(M1);
		
		System.out.println(" Hexadecimal code : " +M1.hashCode());
		
	}
}
