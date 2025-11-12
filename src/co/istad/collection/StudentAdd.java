package co.istad.collection;

import java.util.List;
import java.util.Scanner;

public class StudentAdd {
    public static void addStudent(List<Student> studentList, Scanner input) {
        System.out.println("+++++++++[ Add new Student ]+++++++++");
        input.nextLine();
        System.out.print("Enter ID: ");
        String id = input.nextLine();
        System.out.print("Enter Name: ");
        String name = input.nextLine();
        System.out.print("Enter Gender: ");
        String gender = input.nextLine();
        System.out.print("Enter Score: ");
        double score = input.nextDouble();
        System.out.print("Enter Status (true/false): ");
        boolean status = input.nextBoolean();

        studentList.add(new Student(id, name, gender, score, status));
        System.out.println("✅ Student added successfully!");
    }
}
