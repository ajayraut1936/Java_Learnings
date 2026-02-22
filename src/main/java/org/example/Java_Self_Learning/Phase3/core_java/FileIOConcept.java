package org.example.Java_Self_Learning.Phase3.core_java;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

// Definition: File I/O (Input/Output) involves reading data from a file (Input) and writing data to a file (Output).
// In simple words: It's like reading a book (Input) or writing a letter (Output).

public class FileIOConcept {
    public static void main(String[] args) {
        // --- Creating a File ---
        try {
            File myFile = new File("example.txt");
            if (myFile.createNewFile()) {
                System.out.println("File created: " + myFile.getName());
            } else {
                System.out.println("File already exists.");
            }
        } catch (IOException e) {
            System.out.println("An error occurred while creating the file.");
            e.printStackTrace();
        }

        // --- Writing to a File ---
        try {
            FileWriter myWriter = new FileWriter("example.txt");
            myWriter.write("Hello, this is a test file!\n");
            myWriter.write("We are learning Java File I/O.\n");
            myWriter.close();
            System.out.println("Successfully wrote to the file.");
        } catch (IOException e) {
            System.out.println("An error occurred while writing to the file.");
            e.printStackTrace();
        }

        // --- Reading from a File ---
        try {
            File myFile = new File("example.txt");
            Scanner myReader = new Scanner(myFile);
            while (myReader.hasNextLine()) {
                String data = myReader.nextLine();
                System.out.println(data);
            }
            myReader.close();
        } catch (IOException e) { // FileNotFoundException is a subclass of IOException
            System.out.println("An error occurred while reading the file.");
            e.printStackTrace();
        }

        // --- Deleting a File ---
        /*
        File myFile = new File("example.txt");
        if (myFile.delete()) {
            System.out.println("Deleted the file: " + myFile.getName());
        } else {
            System.out.println("Failed to delete the file.");
        }
        */
    }
}
