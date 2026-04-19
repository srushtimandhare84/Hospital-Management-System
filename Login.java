package main;

import java.util.Scanner;

public class Login {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== HOSPITAL LOGIN =====");

        System.out.print("Username: ");
        String user = sc.nextLine();

        System.out.print("Password: ");
        String pass = sc.nextLine();

        // Simple hardcoded login
        if (user.equals("admin") && pass.equals("admin123")) {

            System.out.println("\nLogin Successful!\n");

            // Open Dashboard
            Dashboard.showMenu();

        } else {

            System.out.println("\nInvalid Credentials! Try again.");
        }
        
        // After logout, loop comes back here
        System.out.println("\n--- Back to Login Screen ---");
        sc.close();
    }
}