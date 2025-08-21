package FileHandling;
import java.io.File;
import java.io.FileWriter;
import java.io.FileReader;
import java.io.BufferedReader;
import java.io.IOException;
import java.util.Scanner;

public class CRUD_Handling_pro {
	private static final String FILE_PATH = "D:\\File Handling\\File_One.txt"; // File path declared as constant
	// Method to create or update a file with content
	public static void createOrUpdateFile(String content) {
		try {
			File file = new File(FILE_PATH);

			if (file.createNewFile()) {
				System.out.println("File created successfully.");
			} else {
				System.out.println("File already exists. Appending data.");
			}

			// insert a data for user
			FileWriter writer = new FileWriter(file, true); // Appends to the file
			writer.write(content + "\n");
			writer.close();
			System.out.println("Data written/updated successfully.");
		} catch (IOException e) {
			System.out.println("An error occurred during file write operation: " + e.getMessage());
		}
	}

	// Method to read and display the contents of the file
	public static void readFile() {
		try {
			File file = new File(FILE_PATH);
			if (file.exists()) {
				BufferedReader reader = new BufferedReader(new FileReader(file));
				String line;
				System.out.println("Reading file content:");
				while ((line = reader.readLine()) != null) {
					System.out.println(line);
				}
				reader.close();
			} else {
				System.out.println("File does not exist.");
			}
		} catch (IOException e) {
			System.out.println("An error occurred while reading the file: " + e.getMessage());
		}
	}

	// Method to delete a file
	public static void deleteFile() {
		File file = new File(FILE_PATH);

		if (file.exists()) {
			if (file.delete()) {
				System.out.println("File deleted successfully.");
			} else {
				System.out.println("Failed to delete the file.");
			}
		} else {
			System.out.println("File does not exist.");
		}
	}

	// Method to check if a file exists
	public static void checkFileExists() {
		File file = new File(FILE_PATH);
		if (file.exists()) {
			System.out.println("File exists: " + FILE_PATH);
		} else {
			System.out.println("File does not exist.");
		}
	}

	// Method to clear the content of a file (i.e., empty the file)
	public static void clearFileContent() {
		try {
			File file = new File(FILE_PATH);

			if (file.exists()) {
				new FileWriter(file, false).close(); // Overwrite the file with empty content
				System.out.println("File content cleared.");
			} else {
				System.out.println("File does not exist.");
			}
		} catch (IOException e) {
			System.out.println("An error occurred while clearing the file: " + e.getMessage());
		}
	}

	// Method to get the name of the file
	public static void getFileName() {
		File file = new File(FILE_PATH);
		if (file.exists()) {
			System.out.println("File name: " + file.getName());
		} else {
			System.out.println("File does not exist.");
		}
	}

	// Method to get the absolute path of the file
	public static void getFileAbsolutePath() {
		File file = new File(FILE_PATH);
		if (file.exists()) {
			System.out.println("File absolute path: " + file.getAbsolutePath());
		} else {
			System.out.println("File does not exist.");
		}
	}

	// Method to check if the file is writable
	public static void canWriteFile() {
		File file = new File(FILE_PATH);
		if (file.exists()) {
			System.out.println("File is writable: " + file.canWrite());
		} else {
			System.out.println("File does not exist.");
		}
	}

	// Method to check if the file is readable
	public static void canReadFile() {
		File file = new File(FILE_PATH);
		if (file.exists()) {
			System.out.println("File is readable: " + file.canRead());
		} else {
			System.out.println("File does not exist.");
		}
	}

	// Method to check if it's a directory
	public static void isDirectory() {
		File file = new File(FILE_PATH);
		if (file.exists()) {
			if (file.isDirectory()) {
				System.out.println("This is a directory.");
			} else {
				System.out.println("This is not a directory.");
			}
		} else {
			System.out.println("File does not exist.");
		}
	}

	// Method to check if it's a file
	public static void isFile() {
		File file = new File(FILE_PATH);
		if (file.exists()) {
			if (file.isFile()) {
				System.out.println("This is a file.");
			} else {
				System.out.println("This is not a file.");
			}
		} else {
			System.out.println("File does not exist.");
		}
	}

	// Method to get the parent directory of the file
	public static void getParentDirectory() {
		File file = new File(FILE_PATH);
		if (file.exists()) {
			System.out.println("Parent directory: " + file.getParent());
		} else {
			System.out.println("File does not exist.");
		}
	}

	// Method to get the length of the file
	public static void getFileLength() {
		File file = new File(FILE_PATH);
		if (file.exists()) {
			System.out.println("File length (in bytes): " + file.length());
		} else {
			System.out.println("File does not exist.");
		}
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		while (true) {
			System.out.println("\nChoose an operation:");
			System.out.println("1. Create/Update File");
			System.out.println("2. Read File");
			System.out.println("3. Delete File");
			System.out.println("4. Check File Existence");
			System.out.println("5. Clear File Content");
			System.out.println("6. Get File Name");
			System.out.println("7. Get Absolute Path");
			System.out.println("8. Check if File is Writable");
			System.out.println("9. Check if File is Readable");
			System.out.println("10. Check if it's a Directory");
			System.out.println("11. Check if it's a File");
			System.out.println("12. Get Parent Directory");
			System.out.println("13. Get File Length");
			System.out.println("14. Exit");

			int choice = sc.nextInt();
			sc.nextLine(); // Consume the newline character

			switch (choice) {
			case 1:
				System.out.println("Enter content to write in the file:");
				String content = sc.nextLine();
				createOrUpdateFile(content);
				break;
			case 2:
				readFile();
				break;
			case 3:
				deleteFile();
				break;
			case 4:
				checkFileExists();
				break;
			case 5:
				clearFileContent();
				break;
			case 6:
				getFileName();
				break;
			case 7:
				getFileAbsolutePath();
				break;
			case 8:
				canWriteFile();
				break;
			case 9:
				canReadFile();
				break;
			case 10:
				isDirectory();
				break;
			case 11:
				isFile();
				break;
			case 12:
				getParentDirectory();
				break;
			case 13:
				getFileLength();
				break;
			case 14:
				System.out.println("Exiting program.");
				sc.close();
				System.exit(0);
			default:
				System.out.println("Invalid option, please try again.");
			}
		}
	}
}
