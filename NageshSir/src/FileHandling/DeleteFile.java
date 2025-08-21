package FileHandling;

import java.io.File;
import java.io.IOException;

public class DeleteFile {

	public static void main(String[] args) throws IOException {
		File f1 =new File("C:\\FileHandling\\file1.txt");
		
		if(f1.exists())
		{
			System.out.println("File Name :" +f1.getName());
			System.out.println("Path :" +f1.getAbsolutePath());
			System.out.println("Can Write :" +f1.canWrite());
			System.out.println("Can Read :" +f1.canRead());
			System.out.println("Length :" +f1.length());
			System.out.println("is Folder :" +f1.isDirectory());
			System.out.println("is file :" +f1.isFile());
			System.out.println("Parent :" +f1.getParent());
			//delete the file 
			System.out.println("Delete file :" +f1.delete());
			
		}
		else
		{
			System.out.println("already existing");
		}
	}

}
