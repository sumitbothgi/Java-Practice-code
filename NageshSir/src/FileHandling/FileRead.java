package FileHandling;
import java.io.FileReader;
import java.io.IOException;

public class FileRead {
	public static void main(String[] args){
		try {
			FileReader f1 = new FileReader("C:\\FileHandling\\file1.txt");
			int i;
			while ((i = f1.read()) != -1) {
				System.out.print((char) i);
			}
			f1.close();
		} catch (IOException i) {
			System.out.println("File does not exists ...");
		}
	}
}
