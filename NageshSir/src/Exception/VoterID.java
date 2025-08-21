//package Exception;
//
//import java.util.Scanner;
//
////create a class for castume excetion
//class MachhaGrowUpException extend ArithmeticException
//{
//	MachhaGrowUpException(String s)
//	{
//	super (msg);
//	}
//}
//
//
//public class VoterID 
//{
//	int age;
//	VoterID(int age)
//	{
//		this.age=age;
//		
//	}
//	if(age>=18)
//	{
//		this.age = age;
//		System.out.println("Congrats, you're eligible for voting");
//	}
//	else
//	{
//		throw new MachhaGrowUpException("you're not eligible");
//	}
//	
//}
//	
//}
//	
//	class VoterID{
//	public static void main(String[] args) 
//	{
//		Scanner sc = new Scanner(System.in);
//		System.out.println("Web starts");
//		System.out.println("please enter your age!");
//		int age = sc.nextInt();
//		
//		VoterID v = new VoterID(15);
//		System.out.println("Web Ends");
//
//	}
//
//}




package Exception;

import java.util.Scanner;

// Create a class for custom exception
class MachhaGrowUpException extends Exception {
    MachhaGrowUpException(String msg) {
        super(msg);
    }
}

public class VoterID {
    int age;

    // Constructor
    VoterID(int age) throws MachhaGrowUpException 
    {
        if (age >= 18) 
        {
            this.age = age;
            System.out.println("Congrats, you're eligible for voting");
        } 
        else 
        {
            throw new MachhaGrowUpException("You're not eligible to vote. Grow up, Machha!");
        }
    }

    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Web starts");
        System.out.println("Please enter your age!");

        int age = sc.nextInt();
        
        try {
            VoterID v = new VoterID(age);
        } catch (MachhaGrowUpException e) {
            System.out.println(e.getMessage());
        } 
        finally 
        {
            System.out.println("Thank you! ");
        }

        System.out.println("Web Ends");
    }
}


