package co.istad.collection;

import java.util.List;
import java.util.Scanner;

public class DeleteStudent {
    static void deleteStudent(List<Student> studentList, Scanner input) {
        input.nextLine();
        System.out.print("Enter student ID to delete: ");
        String id = input.nextLine();

        boolean removed = studentList.removeIf(s -> s.getId().equalsIgnoreCase(id));

        if (removed) {
            System.out.println("🗑️ Student deleted successfully!");
        } else {
            System.out.println("❌ Student not found!");
        }
    }
}
