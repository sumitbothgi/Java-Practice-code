package Collection;
import java.util.ArrayList;

public class C02
{
	public static void main(String[] args) 
	{
		ArrayList south = new ArrayList();
		south.add("Dosa");
		south.add("Idli");
		south.add("vada");
		south.add("Utappa");
		
		System.out.println("South Indian dice :"+south);
		System.out.println("=======================================");
		
		ArrayList Mah = new ArrayList();
		Mah.add("Puran-Poli");
		Mah.add("vada-Pav");
		Mah.add("Aam-ras");
		Mah.add("tambda-rass");
		
		
		System.out.println("Maharastra dice: " +Mah);
		System.out.println("=============================================");
		
		//add default means last add 
		south.add("dum-biriyani");
		System.out.println("South dice add last: "+south);
		System.out.println("========================================================");
		
		//add first
		south.add(0,"dum-biriyani");
		System.out.println("add first"+south);
		System.out.println("=========================================================");
		
		//concatinat 
		south.add(Mah);
		System.out.println("add both"+south);
		System.out.println("==========================================================");
		
		Mah.addAll(south);
		System.out.println("add both1"+Mah);
		System.out.println("==========================================================");
		//index
		Mah.addAll(2,south);
		System.out.println(Mah);
		System.out.println("=============================================================");
		
		//search Maharsta dice
		System.out.println("Search object Idli: " +Mah.contains("Idli"));
		System.out.println("======================================================");
		
		System.out.println("Search Object vada-pav: " +south.contains("vada-pav"));
		System.out.println("======================================================");
		
		System.out.println("Searching all object: " +Mah.containsAll(south));
		System.out.println("============================");
		
		Mah.remove("dum-biriyani");
		System.out.println("Dum-biriyani removed successfuly:"+Mah);
		System.out.println("============================");
		
		Mah.clear();
		System.out.println(Mah);
		
	}
}
