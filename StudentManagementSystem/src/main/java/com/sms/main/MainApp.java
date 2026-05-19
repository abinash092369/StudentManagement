package com.sms.main;

import java.util.Scanner;

import com.sms.dao.StudentDAO;
import com.sms.model.Student;

public class MainApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter ID:");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter Name:");
        String name = sc.nextLine();

        System.out.println("Enter Course:");
        String course = sc.nextLine();

        Student s = new Student(id, name, course);

        StudentDAO dao = new StudentDAO();

        dao.addStudent(s);

        sc.close();
    }
}