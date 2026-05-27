package main;

import java.util.Scanner;

import service.studentservice;
import users.admin;
import users.normaluser;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        studentservice service = new studentservice();

        System.out.println("===== LOGIN SYSTEM =====");
        System.out.println("1. Admin");
        System.out.println("2. Normal User");
        System.out.println("3. Exit");

        System.out.print("Enter Choice: ");

        int userChoice = sc.nextInt();

        // ================= ADMIN LOGIN =================

        if (userChoice == 1) {

            sc.nextLine();

            System.out.print("Enter Admin Username: ");
            String adminUsername = sc.nextLine();

            System.out.print("Enter Admin Password: ");
            String adminPassword = sc.nextLine();

            // Default Admin Credentials
            if (adminUsername.equals("admin") && adminPassword.equals("1234")) {

                admin a = new admin(adminUsername);

                a.role();

                int choice;

                do {

                    System.out.println("\n===== ADMIN MENU =====");
                    System.out.println("1. Add Student");
                    System.out.println("2. View Student Data");
                    System.out.println("3. Update Student");
                    System.out.println("4. Delete Student");
                    System.out.println("5. Logout");

                    System.out.print("Enter Choice: ");
                    choice = sc.nextInt();

                    switch (choice) {

                    case 1:
                        service.addStudent();
                        break;

                    case 2:
                        service.viewStudentData();
                        break;

                    case 3:
                        service.updateStudent();
                        break;

                    case 4:
                        service.deleteStudent();
                        break;

                    case 5:
                        System.out.println("Admin logged out");
                        break;

                    default:
                        System.out.println("Invalid Choice");
                    }

                } while (choice != 5);

            }

            else {

                System.out.println("Invalid Admin Username or Password");
            }
        }

        // ================= NORMAL USER LOGIN =================

        else if (userChoice == 2) {

            sc.nextLine();

            System.out.print("Enter Username: ");
            String username = sc.nextLine();

            normaluser n = new normaluser(username);

            n.role();

            int choice;

            do {

                System.out.println("\n===== USER MENU =====");
                System.out.println("1. View Student Data");
                System.out.println("2. Exit");

                System.out.print("Enter Choice: ");
                choice = sc.nextInt();

                switch (choice) {

                case 1:
                    service.viewStudentData();
                    break;

                case 2:
                    System.out.println("Thank You");
                    break;

                default:
                    System.out.println("Invalid Choice");
                }

            } while (choice != 2);
        }

        // ================= EXIT =================

        else if (userChoice == 3) {

            System.out.println("Exiting Program...");
        }

        else {

            System.out.println("Invalid User Type");
        }

        sc.close();
    }
}