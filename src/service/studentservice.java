package service;

import java.util.ArrayList;
import java.util.Scanner;

import model.Student;

public class studentservice {

    ArrayList<Student> list = new ArrayList<>();

    Scanner sc = new Scanner(System.in);

    // Add Student
    public void addStudent() {

        System.out.println("Enter ID:");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter Name:");
        String name = sc.nextLine();

        System.out.println("Enter Age:");
        int age = sc.nextInt();

        Student s = new Student(id, name, age);

        list.add(s);

        System.out.println("Student Added Successfully");
    }

    // View Student Data
    public void viewStudentData() {

        if (list.isEmpty()) {
            System.out.println("No Students Found");
        } else {

            for (Student s : list) {
                s.display();
            }
        }
    }
    //update student
    public void updateStudent() {

        System.out.println("Enter Student ID to Update:");
        int updateId = sc.nextInt();

        boolean found = false;

        for (Student s : list) {

            if (s.getId() == updateId) {

                sc.nextLine();

                System.out.println("Enter New Name:");
                String newName = sc.nextLine();

                System.out.println("Enter New Age:");
                int newAge = sc.nextInt();

                s.setName(newName);
                s.setAge(newAge);

                System.out.println("Student Updated Successfully");

                found = true;

                break;
            }
        }
        if(!found) {
        	System.out.println("Student not found");
        }
    }
    // Delete Student
    public void deleteStudent() {

        System.out.println("Enter Student ID to Delete:");
        int deleteId = sc.nextInt();

        boolean found = false;

        for (Student s : list) {

            if (s.getId() == deleteId) {

                list.remove(s);

                System.out.println("Student Deleted Successfully");

                found = true;

                break;
            }
        }

        if (!found) {

            System.out.println("Student Not Found");
        }
    }
}