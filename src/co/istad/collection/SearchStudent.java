package co.istad.collection;

import org.nocrala.tools.texttablefmt.BorderStyle;
import org.nocrala.tools.texttablefmt.Table;

import java.util.List;
import java.util.Scanner;

public class SearchStudent {
    static void searchStudent(List<Student> studentList, Scanner input) {
        input.nextLine();
        System.out.print("Enter keyword (ID/NAME/GENDER/SCORE): ");
        String keyword = input.nextLine().toLowerCase();

        Table table = new Table(5, BorderStyle.UNICODE_ROUND_BOX_WIDE);
        table.addCell("ID");
        table.addCell("NAME");
        table.addCell("GENDER");
        table.addCell("SCORE");
        table.addCell("STATUS");

        for (Student s : studentList) {
            if (s.getId().toLowerCase().contains(keyword)
                    || s.getName().toLowerCase().contains(keyword)
                    || s.getGender().toLowerCase().contains(keyword)
                    || String.valueOf(s.getScore()).contains(keyword)) {
                table.addCell(s.getId());
                table.addCell(s.getName());
                table.addCell(s.getGender());
                table.addCell(String.valueOf(s.getScore()));
                table.addCell(s.getStatus().toString());
            }
        }

        System.out.println(table.render());
    }
}
