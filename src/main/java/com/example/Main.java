package com.example;

import com.example.dao.StudentDAO;
import com.example.dao.impl.StudentDAOImpl;
import com.example.model.Student;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        StudentDAO dao = new StudentDAOImpl();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1.Add 2.View 3.Update 4.Delete 5.Exit");
            int choice = sc.nextInt();

            switch (choice) {
                case 1 -> {
                    System.out.print("Name: ");
                    String name = sc.next();
                    System.out.print("Age: ");
                    int age = sc.nextInt();
                    System.out.print("Email: ");
                    String email = sc.next();

                    dao.addStudent(new Student(name, age, email));
                }
                case 2 -> dao.getAllStudents()
                        .forEach(s -> System.out.println(
                                s.getId() + " " +
                                        s.getName() + " " +
                                        s.getAge() + " " +
                                        s.getEmail()
                        ));
                case 3 -> {
                    System.out.print("ID: ");
                    int id = sc.nextInt();
                    System.out.print("Name: ");
                    String name = sc.next();
                    System.out.print("Age: ");
                    int age = sc.nextInt();
                    System.out.print("Email: ");
                    String email = sc.next();

                    dao.updateStudent(new Student(id, name, age, email));
                }
                case 4 -> {
                    System.out.print("ID: ");
                    dao.deleteStudent(sc.nextInt());
                }
                case 5 -> System.exit(0);
            }
        }
    }
}
