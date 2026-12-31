package org.example;

import java.util.*;

public class Main {
    static Scanner obj = new Scanner(System.in);
    static ArrayList<String> contactNames = new ArrayList<>();
    static ArrayList<String> contactNumber = new ArrayList<>();

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n===========================");
            System.out.println("Contact Manager Menu:");
            System.out.println("1. Add a contact");
            System.out.println("2. View Contacts");
            System.out.println("3. Search a contact");
            System.out.println("4. Update a contact");
            System.out.println("5. Delete a contact");
            System.out.println("6. Exit");
            System.out.println("\nChoose an option (1-6:)");
            String choice = obj.nextLine();
            handleChoice(choice);
        }
    }

    private static void handleChoice(String choice) {
        switch (choice) {
            case "1":
                addContact();
                break;
            case "2":
                viewContacts();
                break;
            case "3":
                searchContact();
                break;
            case "4":
                updateContact();
                break;
            case "5":
                deleteContact();
                break;
            case "6":
                System.out.println("Exiting...Goodbye!");
                System.exit(0);
            default:
                System.out.println("Invalid choice! Please enter a number between 1 to 6.");
                break;
        }
    }

    private static void deleteContact() {
        System.out.println("Enter the name to delete: ");
        String name = obj.nextLine().trim();
        if (!contactNames.contains(name)) {
            System.out.println("Contact not found!");
            return;
        }
        int index = contactNames.indexOf(name);
        contactNames.remove(index);
        contactNumber.remove(index);
        System.out.println("Contact " + name + " removed successfully!");
    }

    private static void updateContact() {
        System.out.println("Enter the contact name to update: ");
        String name = obj.nextLine().trim();
        if(!contactNames.contains(name)) {
            System.out.println("Contact not found!");
            return;
        }
        System.out.println("Enter the new name (press Enter to keep the same");
        String newName = obj.nextLine().trim();
        System.out.println("Enter the new phone number (10 digits, press Enter to keep the same");
        String newNumber = obj.nextLine().trim();
        int index = contactNames.indexOf(name);
        if(!newName.isEmpty()) {
            contactNames.set(index, newName);
        }
        if(!newNumber.isEmpty()) {
            if(newNumber.matches("\\d{10}")) {
                contactNumber.set(index, newNumber);
            } else {
                System.out.println("Invalid phone number! Must be 10 digits");
                return;
            }
        }
        System.out.println("Contact " + name + " updated successfully!");
    }

    private static void searchContact() {
        System.out.println("Enter the name to search: ");
        String name = obj.nextLine();
        if (contactNames.contains(name)) {
            int contactNumberIndex = contactNames.indexOf(name);
            System.out.println(name + " : " + contactNumber.get(contactNumberIndex));
        } else {
            System.out.println("Contact Not Found!");
        }
    }

    private static void viewContacts() {
        if (contactNames.isEmpty() || contactNumber.isEmpty()) {
            System.out.println("No contacts available!");
            return;
        }
        System.out.println("Contact List:");
        for (int i = 0; i < contactNumber.size(); i++) {
            System.out.println(contactNames.get(i) + " : " + contactNumber.get(i));
        }
    }

    private static void addContact() {
        System.out.println("Enter contact name: ");
        String name = obj.nextLine().trim();
        System.out.println("Enter phone number (10 digits) :");
        String number = obj.nextLine().trim();
        int addNameResult = addContactName(name);
        int addNumberResult = addContactNumber(number);
        if (addNameResult == 1) {
            System.out.println("Contact already exists!");
        } else if (addNameResult == 2 || addNumberResult == 1) {
            System.out.println("Invalid input! Please enter a valid name and 10-digit phone number.");
        } else if(addNameResult==0 && addNumberResult==0) {
            contactNumber.add(number);
            contactNames.add(name);
            System.out.printf("Contact '%s' added successfully!\n", name);
        } else {
            System.out.println("Internal Error!");
        }
    }

    private static int addContactNumber(String number) {
        if (number.matches("\\d{10}")){
                return 0;
        } else{
            return 1;
        }
    }

    private static int addContactName(String name) {
        if (!name.isEmpty())  {
            if(!contactNames.contains(name)) {
                return 0;
            } else {
                return 1;
            }
        } else {
            return 2;
        }
    }
}