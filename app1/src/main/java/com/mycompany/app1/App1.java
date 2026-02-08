/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.app1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author sofia
 */
public class App1 {

    public static void main(String[] args) {

        UserService userService = new UserService();
        try {
            userService.createUser("Jhon Doe", "jhon.dow@example.com");

            UserDTO user = userService.getUserById(1);
            if (user != null) {
                System.out.println("User ID: " + user.getId());
                System.out.println("User name: " + user.getName());
                System.out.println("User Email: " + user.getEmail());
            } else {

                System.out.println("User not found.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } catch (InvalidUserDataException e) {
            System.err.println(e.getMessage());
        }

    }
}
