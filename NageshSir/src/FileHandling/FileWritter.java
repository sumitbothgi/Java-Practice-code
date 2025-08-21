package FileHandling;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class FileWritter {
	public static void main(String[] args) throws IOException {
		FileWriter f1 =new FileWriter("D:\\File Handling\\File_One.txt");
		f1.write("Java programming \n");
		f1.write("hello programmer \n");
		f1.write(100 +"\n");
		f1.write('S' +"\n");
		f1.write("my name is sumit"+" Bothgi"+"\n");
		System.out.println("Data inserted succesful...");
		f1.close();
	}
}



