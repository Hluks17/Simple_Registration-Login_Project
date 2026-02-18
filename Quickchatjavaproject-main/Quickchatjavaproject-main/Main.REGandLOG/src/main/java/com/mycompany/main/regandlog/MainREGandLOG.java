/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.main.regandlog;

import javax.swing.JOptionPane;

/**
 *
 * @author Kutlwano Mdledle
 */
public class MainREGandLOG {
    public static void main(String[] args) {
        RegisteringUser registerUser = new RegisteringUser();
        registerUser.registerUser();

        UserLogin login = new UserLogin();
        login.login(registerUser);

        // MENU AFTER LOGIN
        int totalMessages = 0;
        Message[] savedMessages = new Message[10]; // up to 10 messages
        while (true) {
            String[] options = {"Send Message", "Show Recent (Coming Soon)", "Quit"};
            int choice = JOptionPane.showOptionDialog(null, "Choose an option:", "Main Menu",
                    JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE, null, options, options[0]);

            if (choice == 0) {
                Message msg = new Message();
                msg.sendMessage();
                if (totalMessages < savedMessages.length) {
                    savedMessages[totalMessages] = msg;
                    totalMessages++;
                }
                JOptionPane.showMessageDialog(null, msg.getDetails());
                JOptionPane.showMessageDialog(null, "Total messages sent: " + totalMessages);
            } else if (choice == 1) {
                JOptionPane.showMessageDialog(null, "Feature Coming Soon.");
            } else {
                break;
            }
        }
    }
}
