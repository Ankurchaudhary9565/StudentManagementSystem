import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class StudentManagementSystem {
    private static final Path DATA_FILE = Path.of("students.txt");
    private final List<Student> students = new ArrayList<>();
    private final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        new StudentManagementSystem().run();
    }

    private void run() {
        if (!load()) return;
        while (true) {
            System.out.println("\n1.Add  2.View all  3.Search  4.Update  5.Delete  6.Exit");
            switch (readInt("Choice: ", 1, 6)) {
                case 1 -> add();
                case 2 -> viewAll();
                case 3 -> search();
                case 4 -> update();
                case 5 -> delete();
                default -> { System.out.println("Goodbye!"); return; }
            }
        }
    }

    private void add() {
        int id = readInt("ID: ", 1, Integer.MAX_VALUE);
        if (find(id) != null) {
            System.out.println("A student with this ID already exists.");
            return;
        }
        students.add(new Student(id, readText("Name: "), readInt("Age: ", 3, 120), readText("Course: ")));
        save();
    }

    private void viewAll() {
        if (students.isEmpty()) System.out.println("No records found.");
        else students.forEach(System.out::println);
    }

    private void search() {
        Student s = askForStudent();
        if (s != null) System.out.println(s);
    }

    private void update() {
        Student s = askForStudent();
        if (s == null) return;
        s.setName(readText("New name: "));
        s.setAge(readInt("New age: ", 3, 120));
        s.setCourse(readText("New course: "));
        save();
    }

    private void delete() {
        Student s = askForStudent();
        if (s == null) return;
        students.remove(s);
        save();
    }

    private Student askForStudent() {
        Student s = find(readInt("Student ID: ", 1, Integer.MAX_VALUE));
        if (s == null) System.out.println("Student not found.");
        return s;
    }

    private Student find(int id) {
        for (Student s : students) {
            if (s.getId() == id) return s;
        }
        return null;
    }

    private String nextLine() {
        if (!scanner.hasNextLine()) System.exit(0);
        return scanner.nextLine().trim();
    }

    private int readInt(String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            try {
                int value = Integer.parseInt(nextLine());
                if (value >= min && value <= max) return value;
            } catch (NumberFormatException ignored) {
                // fall through to the error message
            }
            System.out.println("Enter a whole number from " + min + " to " + max + ".");
        }
    }

    private String readText(String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = nextLine().replace('\t', ' ');
            if (!value.isEmpty()) return value;
            System.out.println("This field cannot be empty.");
        }
    }

    /** Returns false if existing data can't be read, so it is never overwritten. */
    private boolean load() {
        if (!Files.exists(DATA_FILE)) return true;
        try {
            for (String line : Files.readAllLines(DATA_FILE, StandardCharsets.UTF_8)) {
                students.add(Student.fromFileLine(line));
            }
            return true;
        } catch (IOException | IllegalArgumentException e) {
            System.out.println("Could not load data: " + e.getMessage());
            return false;
        }
    }

    private void save() {
        try {
            Files.write(DATA_FILE, students.stream().map(Student::toFileLine).toList(), StandardCharsets.UTF_8);
            System.out.println("Saved.");
        } catch (IOException e) {
            System.out.println("Could not save: " + e.getMessage());
        }
    }
}
