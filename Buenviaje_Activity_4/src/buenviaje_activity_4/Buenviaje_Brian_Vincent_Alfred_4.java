/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package buenviaje_activity_4;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Buenviaje_Brian_Vincent_Alfred_4 {

    public static void main(String[] args) throws FileNotFoundException {
        IntSLList list = new IntSLList(); // Create an instance of IntSLList
        String fileName = "numbers.txt"; // File containing the commands
        
        
        readCommandsFromFile(list, fileName); // Read commands from the file
        
        // Print current numbers in the list
        System.out.println("+=+=+=+=+=+=+=+=+=+=+=+=+=+=+=+=+=+=+=+=+");
        System.out.print("Numbers currently in List: "); 
        list.printAll(); // Print all the numbers in the list
    }

    // Method to read commands from a file
    private static void readCommandsFromFile(IntSLList list, String fileName) throws FileNotFoundException {
        Scanner scanner = new Scanner(new File(fileName)); // Reads input from the file
        
        while (scanner.hasNextLine()) {
            String command = scanner.nextLine().trim(); // Retrieves the letter for the commands
            executeCommand(list, command, scanner);
        }

        scanner.close(); // Close the scanner
    }

    // Method to execute a command
    private static void executeCommand(IntSLList list, String command, Scanner scanner) {
        switch (command) {
            case "a": // Add to head                    
                addToHead(list, scanner);
                break;

            case "b": // Add to tail                    
                addToTail(list, scanner);
                break;

            case "c": // Delete from head
                deleteFromHead(list);
                break;

            case "d": // Delete from tail
                deleteFromTail(list);
                break;

            case "e": // Delete a specific integer
                deleteInteger(list, scanner);
                break;

            default:
                System.out.println("Invalid command: " + command);
        }
    }

    // Method to add an integer to the head of the list
    private static void addToHead(IntSLList list, Scanner scanner) {
        if (scanner.hasNextLine()) {
            int number = Integer.parseInt(scanner.nextLine().trim());
            list.addToHead(number);
            //System.out.println(number + " added to the head.");
        }
    }

    // Method to add an integer to the tail of the list
    private static void addToTail(IntSLList list, Scanner scanner) {
        if (scanner.hasNextLine()) {
            int number = Integer.parseInt(scanner.nextLine().trim());
            list.addToTail(number);
            //System.out.println(number + " added to the tail.");
        }
    }

    // Method to delete from the head of the list
    private static void deleteFromHead(IntSLList list) {
        if (!list.isEmpty()) {
            int deleted = list.deleteFromHead();
            System.out.println(deleted + " was deleted from the head.");
        } else {
            System.out.println("Linked list is empty.");
        }
    }

    // Method to delete from the tail of the list
    private static void deleteFromTail(IntSLList list) {
        if (!list.isEmpty()) {
            int deleted = list.deleteFromTail();
            System.out.println(deleted + " was deleted from the tail.");
        } else {
            System.out.println("Linked list is empty.");
        }
    }

    // Method to delete a specific integer from the list
    private static void deleteInteger(IntSLList list, Scanner scanner) {
        if (scanner.hasNextLine()) {
            int number = Integer.parseInt(scanner.nextLine().trim());
            if (list.isInList(number)) {
                list.delete(number);
                System.out.println(number + " was deleted.");
            } else {
                if (list.isEmpty())
                    System.out.println("Linked list is empty.");
                else 
                    System.out.println(number + " was not in the list.");
            }
        }
    }
}
