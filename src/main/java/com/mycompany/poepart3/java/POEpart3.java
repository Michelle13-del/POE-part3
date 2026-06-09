/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.poepart3;
/**
 *
 * @author Michelle
 */
import java.util.ArrayList;
import java.util.Scanner;
public class POEpart3 {

    static ArrayList<Message> sentMessages = new ArrayList<>();
    static ArrayList<Message> storedMessages = new ArrayList<>();
    static ArrayList<Message> disregardedMessages = new ArrayList<>();
    static ArrayList<String> messageHashes = new ArrayList<>();
    static ArrayList<String> messageIDs = new ArrayList<>();

    public static void main(String[] args) {

        populateTestData();

        Scanner input = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== QUICKCHAT MENU =====");
            System.out.println("1. View Sent Messages");
            System.out.println("2. View Disregarded Messages");
            System.out.println("3. Stored Messages");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            choice = input.nextInt();
            input.nextLine();

            switch (choice) {

                case 1 -> displaySentMessages();

                case 2 -> displayDisregardedMessages();

                case 3 -> storedMessagesMenu(input);

                case 4 -> System.out.println("Goodbye!");

                default -> System.out.println("Invalid choice.");
            }

        } while (choice != 4);
    }

    public static void populateTestData() {

        Message m1 = new Message(
                "MSG001",
                "HASH001",
                "Developer",
                "+27834557896",
                "Did you get the cake?",
                "Sent");

        Message m2 = new Message(
                "MSG002",
                "HASH002",
                "Developer",
                "+27838884567",
                "Where are you? You are late! I have asked you to be on time.",
                "Stored");

        Message m3 = new Message(
                "MSG003",
                "HASH003",
                "Developer",
                "+27834484567",
                "Yohoooo, I am at your gate.",
                "Disregard");

        Message m4 = new Message(
                "MSG004",
                "HASH004",
                "Developer",
                "0838884567",
                "It is dinner time !",
                "Sent");

        Message m5 = new Message(
                "MSG005",
                "HASH005",
                "Developer",
                "+27838884567",
                "Ok, I am leaving without you.",
                "Stored");

        
    }

    public static void addmessage(Message msg) {

        messageIDs.add(msg.getMessageID());
        messageHashes.add(msg.getMessageHash());

        if (msg.getFlag().equalsIgnoreCase("Sent")) {
            sentMessages.add(msg);
        }

        else if (msg.getFlag().equalsIgnoreCase("Stored")) {
            storedMessages.add(msg);
        }

        else if (msg.getFlag().equalsIgnoreCase("Disregard")) {
            disregardedMessages.add(msg);
        }
    }

    public static void displaySentMessages() {

        System.out.println("\nSENT MESSAGES");

        for (Message msg : sentMessages) {
            System.out.println(msg);
        }
    }

    public static void displayDisregardedMessages() {

        System.out.println("\nDISREGARDED MESSAGES");

        for (Message msg : disregardedMessages) {
            System.out.println(msg);
        }
    }

    public static void storedMessagesMenu(Scanner input) {

        int option;

        do {

            System.out.println("\n===== STORED MESSAGES =====");
            System.out.println("1. Display Sender and Recipient");
            System.out.println("2. Display Longest Message");
            System.out.println("3. Search by Message ID");
            System.out.println("4. Search by Recipient");
            System.out.println("5. Delete by Hash");
            System.out.println("6. Full Report");
            System.out.println("7. Back");

            System.out.print("Choose: ");
            option = input.nextInt();
            input.nextLine();

            switch (option) {

                case 1 -> displaySenderRecipient();

                case 2 -> displayLongestStoredMessage();

                case 3 -> {
                    System.out.print("Enter Message ID: ");
                    String id = input.nextLine();
                    searchMessageID(id);
                }

                case 4 -> {
                    System.out.print("Enter Recipient: ");
                    String recipient = input.nextLine();
                    searchByRecipient(recipient);
                }

                case 5 -> {
                    System.out.print("Enter Hash: ");
                    String hash = input.nextLine();
                    deleteMessageByHash(hash);
                }

                case 6 -> displayReport();

                case 7 -> {
                }

                default -> System.out.println("Invalid option");
            }

        } while (option != 7);
    }

    public static void displaySenderRecipient() {

        for (Message msg : storedMessages) {

            System.out.println("Sender: " + msg.getSender());
            System.out.println("Recipient: " + msg.getRecipient());
            System.out.println();
        }
    }

    public static void displayLongestStoredMessage() {

        Message longest = storedMessages.get(0);

        for (Message msg : storedMessages) {

            if (msg.getMessage().length() >
                    longest.getMessage().length()) {

                longest = msg;
            }
        }

        System.out.println("\nLongest Message:");
        System.out.println(longest.getMessage());
    }

    public static void searchMessageID(String id) {

        for (Message msg : storedMessages) {

            if (msg.getMessageID().equalsIgnoreCase(id)) {

                System.out.println("Recipient: " + msg.getRecipient());
                System.out.println("Message: " + msg.getMessage());
                return;
            }
        }

        System.out.println("Message ID not found.");
    }

    public static void searchByRecipient(String recipient) {

        boolean found = false;

        for (Message msg : storedMessages) {

            if (msg.getRecipient().equalsIgnoreCase(recipient)) {

                System.out.println(msg.getMessage());
                found = true;
            }
        }

        if (!found) {
            System.out.println("No messages found.");
        }
    }

    public static void deleteMessageByHash(String hash) {

        for (int i = 0; i < storedMessages.size(); i++) {

            if (storedMessages.get(i)
                    .getMessageHash()
                    .equalsIgnoreCase(hash)) {

                storedMessages.remove(i);

                System.out.println("Message deleted.");
                return;
            }
        }

        System.out.println("Hash not found.");
    }

    public static void displayReport() {

        System.out.println("\n===== STORED MESSAGE REPORT =====");

        for (Message msg : storedMessages) {

            System.out.println("Message ID: " + msg.getMessageID());
            System.out.println("Hash: " + msg.getMessageHash());
            System.out.println("Sender: " + msg.getSender());
            System.out.println("Recipient: " + msg.getRecipient());
            System.out.println("Message: " + msg.getMessage());

            System.out.println("--------------------------------");
        }
    }
}

class Message {

    public String messageID;
    public String messageHash;
    public String sender;
    public String recipient;
    public String message;
    public String flag;

    public Message(String messageID, String messageHash,
                   String sender, String recipient,
                   String message, String flag) {

        this.messageID = messageID;
        this.messageHash = messageHash;
        this.sender = sender;
        this.recipient = recipient;
        this.message = message;
        this.flag = flag;
    }

    public String getMessageID() {
        return messageID;
    }

    public String getMessageHash() {
        return messageHash;
    }

    public String getSender() {
        return sender;
    }

    public String getRecipient() {
        return recipient;
    }

    public String getMessage() {
        return message;
    }

    public String getFlag() {
        return flag;
    }

    @Override
    public String toString() {

        return "Message ID: " + messageID +
                "\nHash: " + messageHash +
                "\nSender: " + sender +
                "\nRecipient: " + recipient +
                "\nMessage: " + message +
                "\nFlag: " + flag +
                "\n";
    }
}

    public static void main(String[] args) {
        System.out.println("Hello World!");
    }

