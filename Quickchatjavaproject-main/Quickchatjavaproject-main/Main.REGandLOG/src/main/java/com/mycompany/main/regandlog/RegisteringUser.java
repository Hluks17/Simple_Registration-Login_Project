/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.main.regandlog;

import javax.swing.JOptionPane;

/**
 *
 * @author Kutlwano Mdledle 
 */
public class RegisteringUser {
    
    // variables i used 
    public String Name;
    public String Surname;
    public String cellNumber;
    public String username;
    public String password;
    
//method i used 
    public void registerUser() {
        JOptionPane.showMessageDialog(null, "Registering the user ");

        Name = JOptionPane.showInputDialog("Please enter your name:");
        Surname = JOptionPane.showInputDialog("Please enter your  surname:");

        while (true) {
            username = JOptionPane.showInputDialog("Create a username (must contain '_' and be max 5 characters):");
            if (validateUsername(username)) break;
        }

        while (true) {
            password = JOptionPane.showInputDialog("Create a password (min 8 characters, 1 capital letter, 1 digit, 1 special character):");
            if (validatePassword(password)) break;
        }

        while (true) {
            cellNumber = JOptionPane.showInputDialog("Enter your SA cell number (e.g., 0821234567 or +27821234567):");
            if (validateCellNumber(cellNumber)) break;
        }
//it should display the following
        JOptionPane.showMessageDialog(null, "Account Created Successfully!\n"
                + "Firstname: " + Name + "\n"
                + "Lastname: " + Surname + "\n"
                + "Username: " + username + "\n"
                + "Password: " + password + "\n"
                + "Cell Number: " + cellNumber);
    }

    private boolean validateUsername(String username) {
        if (username.contains("_") && username.length() <= 5) {
            JOptionPane.showMessageDialog(null, "Username successfully captured.");
            return true;
        } else {
            JOptionPane.showMessageDialog(null, "Invalid username. username must contain '_' and be no more than 5 characters.");
            return false;
        }
    }

    private boolean validatePassword(String password) {
        boolean hasUppercase = password.matches(".*[A-Z].*");
        boolean hasDigit = password.matches(".*\\d.*");
        boolean hasSpecial = password.matches(".*[!@#$%^&*()_+\\-=\\[\\]{};':\"\\\\|,.<>\\/?].*");

        if (password.length() >= 8 && hasUppercase && hasDigit && hasSpecial) {
            JOptionPane.showMessageDialog(null, "Password successfully captured.");
            return true;
        } else {
            JOptionPane.showMessageDialog(null, "Password does not meet requirements....fix it");
            return false;
        }
    }

    private boolean validateCellNumber(String number) {
        number = number.replaceAll("[\\s\\-]", "");
        if ((number.startsWith("0") && number.length() == 10 && number.matches("\\d{10}")) ||
            (number.startsWith("+27") && number.length() == 13 && number.matches("\\+27\\d{9}"))) {
            JOptionPane.showMessageDialog(null, "Cell number successfully captured.");
            return true;
        } else {
            JOptionPane.showMessageDialog(null, "Invalid SA cell number. insert a proper SA number");
            return false;
        }
    }
}
