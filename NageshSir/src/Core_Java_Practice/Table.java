package Core_Java_Practice;

import java.util.Scanner;

public class Table 
{
    public static void main(String[] args) 
    {
    	int i = 1;
    	System.out.print("Enter the number : ");
    	Scanner sc = new Scanner(System.in);
    	int num = sc.nextInt();
        do 
        {
            System.out.println(num + " * " + i + " = " + (num * i));
            i++; 
        } while (i <= 10);  
    }
}
