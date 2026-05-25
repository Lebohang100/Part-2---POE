/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.login1;

/**
 *
 * @author Student
 */

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Reader;
import java.io.Writer;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Random;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;

class Message1 {

    private static int messageCount = 0;

    private String messageID;
    private int messageNumber;
    private String recipient;
    private String message;
    private String messageHash;

    // JSON File Name
    private static final String FILE_NAME = "messages.json";

    // Constructor
    public Message1(String recipient, String message) {

        this.messageID = generateMessageID();
        this.messageNumber = ++messageCount;
        this.recipient = recipient;
        this.message = message;
        this.messageHash = createMessageHash();
    }

    // Generate random 10-digit ID
    private String generateMessageID() {

        Random random = new Random();

        long number = 1000000000L +
                (long)(random.nextDouble() * 9000000000L);

        return String.valueOf(number);
    }

    // Check recipient cell number
    public boolean checkRecipientCell() {

        return recipient.matches("^\\+\\d{10,13}$");
    }

    // Check message length
    public boolean checkMessageLength() {

        return message.length() <= 250;
    }

    // Create Message Hash
    private String createMessageHash() {

        String[] words = message.split(" ");

        String firstWord = words[0];
        String lastWord = words[words.length - 1];

        return (messageID.substring(0, 2) + ":" +
                messageNumber + ":" +
                firstWord + lastWord).toUpperCase();
    }

    // Send Message
    public String sentMessage() {

        if (!checkRecipientCell()) {

            return "Cell phone number incorrectly formatted.";
        }

        if (!checkMessageLength()) {

            return "Please enter a message of less than 250 characters.";
        }

        // Save to JSON file
        saveMessageToJson();

        return "Message sent and saved to JSON file.";
    }

    // Print Message
    public String printMessage() {

        return """
                ------------------------------
                Message ID: %s
                Message Hash: %s
                Recipient: %s
                Message: %s
                ------------------------------
                """.formatted(messageID, messageHash, recipient, message);
    }

    // Return total messages
    public static int returnTotalMessages() {

        return messageCount;
    }

    // SAVE MESSAGE TO JSON FILE
    private void saveMessageToJson() {

        Gson gson = new GsonBuilder()
                .setPrettyPrinting()
                .create();

        List<Message1> messages = loadMessages();

        // Add current message
        messages.add(this);

        // Sort by message number
        messages.sort(Comparator.comparingInt(
                m -> m.messageNumber));

        try (Writer writer = new FileWriter(FILE_NAME)) {

            gson.toJson(messages, writer);

            System.out.println("Message saved to JSON file.");

        } catch (IOException e) {

            System.out.println("Error saving JSON file: "
                    + e.getMessage());
        }
    }

    // LOAD MESSAGES FROM JSON FILE
    public static List<Message1> loadMessages() {

        Gson gson = new Gson();

        try (Reader reader = new FileReader(FILE_NAME)) {

            List<Message1> messages = gson.fromJson(
                    reader,
                    new TypeToken<List<Message1>>() {}.getType()
            );

            return messages != null
                    ? messages
                    : new ArrayList<>();

        } catch (Exception e) {

            return new ArrayList<>();
        }
    }

    // DISPLAY ALL MESSAGES
    public static void displayAllMessages() {

        List<Message1> messages = loadMessages();

        if (messages.isEmpty()) {

            System.out.println("No messages found.");
            return;
        }

        // Sort messages
        messages.sort(Comparator.comparingInt(
                m -> m.messageNumber));

        // Print messages
        for (Message1 msg : messages) {

            System.out.println(msg.printMessage());
        }
    }
}