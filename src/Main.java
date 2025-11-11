import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    private static ArrayList<String> list = new ArrayList<>();
    private static Scanner in = new Scanner(System.in);

    public static void main(String[] args) {
        boolean done = false;
        String cmd;

        System.out.println("Welcome to ListMaker!");
        do {
            displayList();
            displayMenu();

            cmd = getMenuChoice("Enter your command [A/D/I/P/Q]: ");

            switch (cmd.toUpperCase()) {
                case "A":
                    addItem();
                    break;
                case "D":
                    deleteItem();
                    break;
                case "I":
                    insertItem();
                    break;
                case "P":
                    printList();
                    break;
                case "Q":
                    if (getYNConfirm("Are you sure you want to quit?"))
                        done = true;
                    break;
            }
        } while (!done);

        System.out.println("\nExiting ListMaker... Goodbye!");
    }

    // ---------- Menu + Display ----------

    private static void displayMenu() {
        System.out.println("\n=== MENU OPTIONS ===");
        System.out.println("A – Add an item to the list");
        System.out.println("D – Delete an item from the list");
        System.out.println("I – Insert an item into the list");
        System.out.println("P – Print the list");
        System.out.println("Q – Quit the program");
        System.out.println("=====================");
    }

    private static void displayList() {
        System.out.println("\nCurrent List:");
        if (list.isEmpty()) {
            System.out.println("[The list is currently empty]");
        } else {
            for (int i = 0; i < list.size(); i++) {
                System.out.printf("%3d: %s%n", i + 1, list.get(i));
            }
        }
    }

    // ---------- Menu Actions ----------

    private static void addItem() {
        System.out.print("Enter the item to add: ");
        String item = in.nextLine().trim();
        while (item.isEmpty()) {
            System.out.print("Item cannot be empty. Try again: ");
            item = in.nextLine().trim();
        }
        list.add(item);
        System.out.println("Item added successfully!");
    }

    private static void deleteItem() {
        if (list.isEmpty()) {
            System.out.println("List is empty. Nothing to delete!");
            return;
        }

        int itemNum = getRangedInt("Enter item number to delete: ", 1, list.size());
        String removed = list.remove(itemNum - 1);
        System.out.println("Deleted item: \"" + removed + "\"");
    }

    private static void insertItem() {
        if (list.isEmpty()) {
            System.out.println("List is empty, item will be added as the first element.");
            addItem();
            return;
        }

        int pos = getRangedInt("Enter the position to insert at (1–" + (list.size() + 1) + "): ",
                1, list.size() + 1);

        System.out.print("Enter the item to insert: ");
        String item = in.nextLine().trim();
        while (item.isEmpty()) {
            System.out.print("Item cannot be empty. Try again: ");
            item = in.nextLine().trim();
        }

        list.add(pos - 1, item);
        System.out.println("Item inserted successfully!");
    }

    private static void printList() {
        System.out.println("\n====== LIST CONTENTS ======");
        if (list.isEmpty()) {
            System.out.println("[No items in list]");
        } else {
            for (int i = 0; i < list.size(); i++) {
                System.out.printf("%3d: %s%n", i + 1, list.get(i));
            }
        }
        System.out.println("============================");
    }

    // ---------- Input Helper Methods ----------

    private static String getMenuChoice(String prompt) {
        String input;
        while (true) {
            System.out.print(prompt);
            input = in.nextLine().trim();
            if (input.matches("[AaDdIiPpQq]")) {
                return input;
            } else {
                System.out.println("Invalid choice. Please enter A, D, I, P, or Q.");
            }
        }
    }

    private static int getRangedInt(String prompt, int low, int high) {
        int value;
        while (true) {
            System.out.print(prompt);
            if (in.hasNextInt()) {
                value = in.nextInt();
                in.nextLine(); // clear buffer
                if (value >= low && value <= high)
                    return value;
                else
                    System.out.println("Value must be between " + low + " and " + high + ".");
            } else {
                System.out.println("Invalid number. Try again.");
                in.nextLine(); // discard invalid input
            }
        }
    }

    private static boolean getYNConfirm(String prompt) {
        String input;
        while (true) {
            System.out.print(prompt + " [Y/N]: ");
            input = in.nextLine().trim().toUpperCase();
            if (input.equals("Y")) return true;
            if (input.equals("N")) return false;
            System.out.println("Please enter Y or N.");
        }
    }
}
