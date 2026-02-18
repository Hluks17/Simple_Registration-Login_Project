/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.main.regandlog;

import javax.swing.JOptionPane;

public class Message {
    private String messageID;
    private String recipientCell;
    private String messageText;
    private String hash;

    public boolean checkMessageID(String id) {
        return id.length() <= 10;
    }

    public boolean checkRecipientCell(String cell) {
        return cell.startsWith("+") && cell.length() <= 10;
    }

    public String createMessageHash(String id, String message) {
        return id.substring(0, 2) + ":" + message.length();
    }

    public void sendMessage() {
        while (true) {
            messageID = JOptionPane.showInputDialog("Enter message ID (max 10 characters):");
            if (checkMessageID(messageID)) break;
            JOptionPane.showMessageDialog(null, "Invalid ID. Max 10 characters.");
        }

        while (true) {
            recipientCell = JOptionPane.showInputDialog("Enter recipient cell (+ format):");
            if (checkRecipientCell(recipientCell)) break;
            JOptionPane.showMessageDialog(null, "Invalid number. Must start with '+' and be max 10 characters.");
        }

        messageText = JOptionPane.showInputDialog("Enter your message (max 250 characters):");
        while (messageText.length() > 250) {
            messageText = JOptionPane.showInputDialog("Too long. Re-enter (max 250 characters):");
        }

        hash = createMessageHash(messageID, messageText);
        JOptionPane.showMessageDialog(null, "Message sent successfully.");
    }

    public String getDetails() {
        return "Message ID: " + messageID + "\nHash: " + hash + "\nRecipient: " + recipientCell + "\nMessage: " + messageText;
    }
}
