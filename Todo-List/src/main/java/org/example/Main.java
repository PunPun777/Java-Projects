package org.example;
import java.text.SimpleDateFormat;
import java.util.*;

public class Main {

    public static void main(String[] args) {
    Scanner obj = new Scanner(System.in);
    ArrayList<String> taskNames = new ArrayList<>();
    ArrayList<Date> taskDeadlines = new ArrayList<>();

    while(true){
        System.out.println("Welcome to the TO-DO application!");
        System.out.println("Choose one operation:");
        System.out.println("1. Add Task");
        System.out.println("2. Delete Task");
        System.out.println("3. Display Tasks");
        System.out.println("4. Exit");
        System.out.println("Enter your choice:");

        int choice = Integer.parseInt(obj.nextLine());

        userChoice(choice, taskNames, taskDeadlines, obj);
    }
    }

    private static void userChoice(int choice, ArrayList<String> taskNames, ArrayList<Date> taskDeadlines, Scanner obj) {
        if(choice==1) {
            System.out.println("Enter the task name: ");
            String taskName = obj.nextLine();
            System.out.println("Enter task deadline: ");
            String deadline = obj.nextLine();

            addTask(taskNames, taskDeadlines, taskName, deadline);
        } else if(choice==2) {
            if(taskNames.isEmpty()) {
                System.out.println("No tasks available");
                return;
            }
            displayTasks(taskNames, taskDeadlines);

            System.out.println("Enter the task number to delete: ");
            int taskNumber = Integer.parseInt(obj.nextLine());
            deleteTask(taskNames, taskDeadlines, taskNumber);
        } else if(choice==3) {
            displayTasks(taskNames, taskDeadlines);
        } else if(choice==4) {
            System.out.println("Exiting...Goodbye");
            System.exit(0);
        } else {
            System.out.println("Invalid input");
        }
    }

    private static void deleteTask(ArrayList<String> taskNames, ArrayList<Date> taskDeadlines, int taskNumber) {
        int taskIndex = taskNumber-1;
        if(taskNumber>0 && taskNumber<=taskNames.size()) {
            String removedTask = taskNames.remove(taskIndex);
            taskDeadlines.remove(taskIndex);
            System.out.println("Task '" + removedTask + "' deleted successfully!\n");
        } else {
            System.out.println("Invalid task number!\n");
        }
    }

    private static void displayTasks(ArrayList<String> taskNames, ArrayList<Date> taskDeadlines) {
        if (taskNames.isEmpty()) {
            System.out.println("No tasks available");
            return;
        }
        System.out.println("\nYour Tasks:");

        for (int i = 0; i < taskNames.size() ; i++) { // Complete the code
            String formattedDeadline =  formatDate(taskDeadlines.get(i));
            System.out.println((i + 1) + ". " + taskNames.get(i) + " - Deadline: " + formattedDeadline);
        }

        System.out.println();
    }

    private static String formatDate(Date date) {
        SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy");
        return dateFormat.format(date);
    }

    private static void addTask(ArrayList<String> taskNames, ArrayList<Date> taskDeadlines, String taskName, String deadline) {
        Date date = validateDate(deadline);
        if(date!=null) {
            taskNames.add(taskName);
            taskDeadlines.add(date);
            System.out.println("Task added successfully!");
        }
    }

    private static Date validateDate(String deadline) {
        SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy");
        dateFormat.setLenient(false);
        try{
            return dateFormat.parse(deadline);
        } catch (Exception e) {
            System.out.println("Invalid date format! Please enter the deadline in DD-MM-YYYY format.");
            return null;
        }
    }
}