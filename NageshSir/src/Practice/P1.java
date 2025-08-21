package Practice;


class access
{
	static int x;
	
	void a()
	{
		x++;
		
	}
}


public class P1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		access O1 = new access();
		access O2 = new access();
		O1.x=0;
		O1.a();
		O2.a();
		System.out.println(O1.x+ "," +O2.x);
	}

}
