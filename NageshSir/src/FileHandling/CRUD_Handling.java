package FileHandling;

import java.io.File;
import java.io.FileWriter;
import java.io.FileReader;
import java.io.BufferedReader;
import java.io.IOException;
import java.util.Scanner;

public class CRUD_Handling {
    
    public static void createOrUpdateFile() throws IOException {
        File f1 = new File("D:\\File Handling\\File_One.txt");

        if (f1.createNewFile()) {
            System.out.println("File created successfully");
        } else {
            System.out.println("File already exists, updating it");
        }

        FileWriter f2 = new FileWriter(f1, true); // true for appending data
        f2.write("Java programmer \n");
        f2.close();
        System.out.println("Data inserted/updated.");
    }

    // Read file content
    public static void readFile() throws IOException {
        File f1 = new File("C:\\FileHandling\\CRUD.txt");

        if (f1.exists()) {
            System.out.println("Reading file content:");
            BufferedReader br = new BufferedReader(new FileReader(f1));
            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
            br.close();
        } else {
            System.out.println("File does not exist.");
        }
    }

    // Delete the file
    public static void deleteFile() {
        File f1 = new File("C:\\FileHandling\\CRUD.txt");

        if (f1.delete()) {
            System.out.println("File deleted successfully.");
        } else {
            System.out.println("Failed to delete the file or file doesn't exist.");
        }
    }

    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\nChoose an operation:");
            System.out.println("1. Create/Update File");
            System.out.println("2. Read File");
            System.out.println("3. Delete File");
            System.out.println("4. Exit");

            int choice = sc.nextInt();
            sc.nextLine(); // consume the newline character

            switch (choice) {
                case 1:
                    createOrUpdateFile();
                    break;
                case 2:
                    readFile();
                    break;
                case 3:
                    deleteFile();
                    break;
                case 4:
                    System.out.println("Exiting program.");
                    sc.close();
                    System.exit(0);
                    break;
                default:
                    System.out.println("Invalid option, please try again.");
            }
        }
    }
}
