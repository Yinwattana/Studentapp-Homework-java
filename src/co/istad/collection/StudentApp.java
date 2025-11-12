package co.istad.collection;

import org.nocrala.tools.texttablefmt.BorderStyle;
import org.nocrala.tools.texttablefmt.Table;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import static co.istad.collection.DeleteStudent.deleteStudent;
import static co.istad.collection.SearchStudent.searchStudent;

public class StudentApp {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        List<Student> studentList = getStudents();

        int option;
        do {
            System.out.println("\n==============================");
            System.out.println("   Student Management System");
            System.out.println("==============================");
            System.out.println("1. List students");
            System.out.println("2. Search student (ID, NAME, GENDER, SCORE)");
            System.out.println("3. Add new student");
            System.out.println("4. Update student by ID");
            System.out.println("5. Delete student by ID");
            System.out.println("0. Exit application");
            System.out.print("👉 Choose an option: ");
            option = input.nextInt();

            switch (option) {
                case 1 -> listStudents(studentList);
                case 2 -> searchStudent(studentList, input);
                case 3 -> StudentAdd.addStudent(studentList, input);
                case 4 -> updateStudent(studentList, input);
                case 5 -> deleteStudent(studentList, input);
                case 0 -> System.out.println("👋 Exiting... Goodbye!");
                default -> System.out.println("❌ Invalid option! Try again.");
            }
        } while (option != 0);
    }

    private static List<Student> getStudents() {
        List<Student> studentList = new ArrayList<>();
        studentList.add(new Student("S-001", "Samnang", "Male", 85.5, true));
        studentList.add(new Student("S-002", "Bunlong", "Male", 90.0, false));
        return studentList;
    }

    private static void listStudents(List<Student> studentList) {
        Table table = new Table(5, BorderStyle.UNICODE_ROUND_BOX_WIDE);
        table.addCell("ID");
        table.addCell("NAME");
        table.addCell("GENDER");
        table.addCell("SCORE");
        table.addCell("STATUS");

        for (Student s : studentList) {
            table.addCell(s.getId());
            table.addCell(s.getName());
            table.addCell(s.getGender());
            table.addCell(String.valueOf(s.getScore()));
            table.addCell(s.getStatus().toString());
        }

        System.out.println(table.render());
    }


    private static void updateStudent(List<Student> studentList, Scanner input) {
        input.nextLine();
        System.out.print("Enter student ID to update: ");
        String id = input.nextLine();

        for (Student s : studentList) {
            if (s.getId().equalsIgnoreCase(id)) {
                System.out.print("Enter new name: ");
                s.setName(input.nextLine());
                System.out.print("Enter new gender: ");
                s.setGender(input.nextLine());
                System.out.print("Enter new score: ");
                s.setScore(input.nextDouble());
                System.out.print("Enter new status (true/false): ");
                s.setStatus(input.nextBoolean());
                System.out.println("✅ Student updated successfully!");
                return;
            }
        }
        System.out.println("❌ Student not found!");
    }


}
