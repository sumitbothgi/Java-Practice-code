/**write a java program to create LinkedList to add at Least 2 IPL teams such as MI and CSK
 * 1)Add all the players into thier respective teams
 *2)if Dhoni is playing then print 
 *			"Thala is back again"
 *else print
 *			" Oh sad news,Dhoni is not playing anymore"
 *3)Check Hardik Pandya is playing for Mi
 *if yes print "Managment decision is not appropriate"
 *	else
 *"Wow amazing Good to hear for MI fans"
 *4)Remove Hardik Pandya form MI and print "Rohit is back..."
 *5)add all the players of MI and CSK
 *6)Print all the players ONE BY ONE in forward and reversed order
 *7) Take input from user for all the players names
 *8) print MI teams players in Descending order
 * 
 */

package Collection;

import java.util.Collections;
import java.util.LinkedList;
import java.util.Scanner;

public class IPL 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        LinkedList<String> CSK = new LinkedList<>();
        LinkedList<String> MI = new LinkedList<>();

        // Adding players to CSK
        System.out.println("Enter the CSK Players (11 players): ");
        for (int i = 1; i <=11; i++) 
        {
        	System.out.print("Index wise players nama : " +i+ " : ");
            String name = sc.nextLine();
            CSK.add(name);
        }
       
        System.out.println("CSK Players: " + CSK);
        System.out.println("-----------------------------------------------");
        
        // Check if Dhoni is playing
        if (CSK.contains("Ms Dhoni")) 
        {
            System.out.println("Thala is Back");
        } 
        else
        {
            System.out.println("Oh sad news, Dhoni is not playing anymore!!!");
        }

        // Adding players to MI
        System.err.println("Enter the MI Players (11 players): ");
        for (int i = 0; i < 11; i++) 
        {
        	System.out.print("Mi players  "+i+ ": ");
            String name = sc.nextLine();
            MI.add(name);
        }
        System.out.println("MI Players: " + MI);
        System.out.println("-----------------------------------------------");
        // Check if Hardik Pandya is playing
        if (MI.contains("Hardik Pandya")) 
        {
            System.out.println("Management decision is appropriate");
        }
        else 
        {
            System.out.println("Wow Amazing, good to hear for MI Fans");
        }

        // Remove Hardik and add Rohit in MI
        if (MI.contains("Hardik Pandya")) 
        {
            MI.remove("Hardik Pandya");
            MI.add("Rohit Sharma");
            System.out.println("Rohit is Back");
            System.out.println("Updated MI Players: " + MI);
        }

        // Adding all MI players to CSK
        CSK.addAll(MI);
        System.out.println("Combined Players (CSK + MI): " + CSK);
        System.out.println("-----------------------------------------------");
        // Sorting in ascending order
        Collections.sort(CSK);
        System.out.println("Players in Ascending Order: " + CSK);

        // Sorting in descending order
        Collections.reverse(CSK);
        System.out.println("Players in Descending Order: " + CSK);

        sc.close();
    }
}






//
