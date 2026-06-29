package contactmanagement;

import java.util.List;
import java.util.Scanner;

/**
 * Entry point for the Contact Management Application.
 * Provides a text-based menu for managing contacts.
 */
public class ContactApp {

    private static final ContactManager manager = new ContactManager();
    private static final Scanner scanner = new Scanner(System.in);

    // ════════════════════════════════════════════════════════════════════════════
    //  MAIN
    // ════════════════════════════════════════════════════════════════════════════
    public static void main(String[] args) {
        printBanner();

        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1 -> addContact();
                case 2 -> viewContacts();
                case 3 -> searchContact();
                case 4 -> updateContact();
                case 5 -> deleteContact();
                case 6 -> running = exitProgram();
                default -> printError("Invalid choice. Please enter a number between 1 and 6.");
            }
        }

        scanner.close();
    }

    // ════════════════════════════════════════════════════════════════════════════
    //  MENU OPERATIONS
    // ════════════════════════════════════════════════════════════════════════════

    /** Algorithm: Add Contact */
    private static void addContact() {
        printSectionHeader("ADD CONTACT");

        String name  = readNonEmpty("Enter Name         : ");
        String phone = readNonEmpty("Enter Phone Number : ");
        String email = readNonEmpty("Enter Email Address: ");

        boolean added = manager.addContact(name, phone, email);
        if (added) {
            printSuccess("Contact Added Successfully.");
        } else {
            printError("A contact with the name \"" + name + "\" already exists.");
        }
        pause();
    }

    /** Algorithm: View All Contacts */
    private static void viewContacts() {
        printSectionHeader("ALL CONTACTS  (" + manager.getContactCount() + " total)");

        if (manager.isEmpty()) {
            printInfo("No Contacts Found.");
        } else {
            List<Contact> all = manager.getAllContacts();
            for (int i = 0; i < all.size(); i++) {
                System.out.println("  [" + (i + 1) + "]");
                System.out.println(all.get(i));
                System.out.println();
            }
        }
        pause();
    }

    /** Algorithm: Search Contact */
    private static void searchContact() {
        printSectionHeader("SEARCH CONTACT");

        String name    = readNonEmpty("Enter Name to Search: ");
        Contact found  = manager.findContact(name);

        if (found != null) {
            System.out.println();
            System.out.println(found);
            System.out.println();
        } else {
            printError("Contact Not Found.");
        }
        pause();
    }

    /** Algorithm: Update Contact */
    private static void updateContact() {
        printSectionHeader("UPDATE CONTACT");

        String name   = readNonEmpty("Enter Name to Update: ");
        Contact found = manager.findContact(name);

        if (found == null) {
            printError("Contact Not Found.");
            pause();
            return;
        }

        System.out.println("\n  Current details:");
        System.out.println(found);
        System.out.println("\n  (Press ENTER to keep the current value)\n");

        System.out.print("  New Phone Number  [" + found.getPhoneNumber() + "]: ");
        String newPhone = scanner.nextLine().trim();

        System.out.print("  New Email Address [" + found.getEmailAddress() + "]: ");
        String newEmail = scanner.nextLine().trim();

        manager.updateContact(name, newPhone, newEmail);
        printSuccess("Contact Updated Successfully.");
        pause();
    }

    /** Algorithm: Delete Contact */
    private static void deleteContact() {
        printSectionHeader("DELETE CONTACT");

        String name  = readNonEmpty("Enter Name to Delete: ");
        boolean deleted = manager.deleteContact(name);

        if (deleted) {
            printSuccess("Contact Deleted Successfully.");
        } else {
            printError("Contact Not Found.");
        }
        pause();
    }

    /** Algorithm: Exit Program */
    private static boolean exitProgram() {
        System.out.println();
        System.out.println("  Thank You for Using Contact Management System!");
        System.out.println("  Goodbye.");
        System.out.println();
        return false; // signals the main loop to stop
    }

    // ════════════════════════════════════════════════════════════════════════════
    //  UI HELPERS
    // ════════════════════════════════════════════════════════════════════════════

    private static void printBanner() {
        System.out.println();
        System.out.println("  ╔══════════════════════════════════════╗");
        System.out.println("  ║   CONTACT MANAGEMENT SYSTEM  v1.0   ║");
        System.out.println("  ╚══════════════════════════════════════╝");
        System.out.println();
    }

    private static void printMenu() {
        System.out.println("  ┌──────────────────────────┐");
        System.out.println("  │         MAIN MENU        │");
        System.out.println("  ├──────────────────────────┤");
        System.out.println("  │  1. Add Contact          │");
        System.out.println("  │  2. View Contacts        │");
        System.out.println("  │  3. Search Contact       │");
        System.out.println("  │  4. Update Contact       │");
        System.out.println("  │  5. Delete Contact       │");
        System.out.println("  │  6. Exit                 │");
        System.out.println("  └──────────────────────────┘");
    }

    private static void printSectionHeader(String title) {
        System.out.println();
        System.out.println("  ── " + title + " " + "─".repeat(Math.max(0, 34 - title.length())));
        System.out.println();
    }

    private static void printSuccess(String msg) {
        System.out.println("\n  ✔  " + msg);
    }

    private static void printError(String msg) {
        System.out.println("\n  ✘  " + msg);
    }

    private static void printInfo(String msg) {
        System.out.println("  ℹ  " + msg);
    }

    private static void pause() {
        System.out.println();
        System.out.print("  Press ENTER to return to the menu...");
        scanner.nextLine();
        System.out.println();
    }

    // ════════════════════════════════════════════════════════════════════════════
    //  INPUT HELPERS
    // ════════════════════════════════════════════════════════════════════════════

    /** Reads a non-blank line, re-prompting until the user enters something. */
    private static String readNonEmpty(String prompt) {
        String input;
        do {
            System.out.print("  " + prompt);
            input = scanner.nextLine().trim();
            if (input.isEmpty()) {
                System.out.println("  ⚠  This field cannot be empty. Please try again.");
            }
        } while (input.isEmpty());
        return input;
    }

    /** Reads an integer, re-prompting on invalid input. */
    private static int readInt(String prompt) {
        while (true) {
            System.out.print("\n  " + prompt);
            String line = scanner.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                printError("Please enter a valid number.");
            }
        }
    }
}
