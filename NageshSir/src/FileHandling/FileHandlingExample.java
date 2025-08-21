package FileHandling;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class FileHandlingExample 
{
	public static void main(String[] args) {
		File file = new File("C:\\FileHandling\\Example.txt");
		// Check if file exists
		if (file.exists()) {
			System.out.println("File exists.");
		} else {
			System.out.println("File does not exist. Creating file...");
			try {
				if (file.createNewFile()) {
					System.out.println("File created successfully.");
				}
			} catch (IOException e) {
				e.printStackTrace();
			}
		}
		
		// Write to file
		try (FileWriter writer = new FileWriter(file, true)) {
			writer.write("Hello, World!\n");
			System.out.println("Data written to file.");
		} catch (IOException e) {
			e.printStackTrace();
		}

		// Get file information
		System.out.println("File name: " + file.getName());
		System.out.println("Absolute path: " + file.getAbsolutePath());
		System.out.println("Is file writable? " + file.canWrite());
		System.out.println("Is file readable? " + file.canRead());
		System.out.println("File size in bytes: " + file.length());
	}
}
