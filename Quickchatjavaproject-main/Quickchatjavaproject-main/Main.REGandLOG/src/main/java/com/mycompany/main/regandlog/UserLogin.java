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
public class UserLogin {
//linking them together (login and reg)
    
    public void login(RegisteringUser user) {
        JOptionPane.showMessageDialog(null, "Login Process");
        
// What is asked of you

        String enteredUsername = JOptionPane.showInputDialog("Enter username:");
        String enteredPassword = JOptionPane.showInputDialog("Enter password:");
        String enteredCell = JOptionPane.showInputDialog("Enter cell number:");

        //checking if the details match
        boolean isMatch = enteredUsername.equals(user.username) &&
                          enteredPassword.equals(user.password) &&
                          enteredCell.equals(user.cellNumber);

        if (isMatch) {
            JOptionPane.showMessageDialog(null, "Login Successful!\nWelcome " + user.Name + " " + user.Surname + " its great to see You"
                    + " ");
        } else {
            JOptionPane.showMessageDialog(null, "Login Failed. Incorrect details....fix it ");
        }
}
   }
