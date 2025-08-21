package FileHandling;

import java.io.File;
import java.io.IOException;

public class createFile {

	public static void main(String[] args) throws IOException {
		File f1 =new File("D:\\File Handling\\File_One.txt");
		
		if(f1.createNewFile())
		{
			System.out.println("File created successfully");
		}
		else
		{
			System.out.println("already existing");
		}
	}
}



