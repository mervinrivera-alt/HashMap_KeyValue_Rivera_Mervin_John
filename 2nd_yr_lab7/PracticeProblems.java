import java.util.Scanner;
import java.util.TreeSet;

public class PracticeProblems {
    private final java.util.HashMap<String, Student> studentDirectory = new java.util.HashMap<>();
    private final java.util.HashMap<String, Integer> library = new java.util.HashMap<>();
    private final java.util.HashMap<Character, Integer> frequencies = new java.util.HashMap<>();
    private final Scanner scanner;

    public PracticeProblems(Scanner scanner) {
        this.scanner = scanner;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        PracticeProblems app = new PracticeProblems(scanner);
        app.runMenu();
        scanner.close();
    }

    public void runMenu() {
        while (true) {
            System.out.println("1. Student Directory");
            System.out.println("2. Library Book Tracker");
            System.out.println("3. Character Frequency Counter");
            System.out.println("0. Exit");

            if (!scanner.hasNextLine()) {
                return;
            }

            String input = scanner.nextLine();
            int choice;

            try {
                choice = Integer.parseInt(input.trim());
            } catch (NumberFormatException exception) {
                System.out.println("Invalid menu choice");
                continue;
            }

            switch (choice) {
                case 1:
                    runStudentDirectory();
                    break;
                case 2:
                    runLibraryBookTracker();
                    break;
                case 3:
                    runFrequencyCounter();
                    break;
                case 0:
                    return;
                default:
                    System.out.println("Invalid menu choice");
            }
        }
    }

    public void runStudentDirectory() {
        studentDirectory.clear();
        System.out.println("\nAdding Student...");
        addStudent(new Student("S101", "Alice", 88.0));
        addStudent(new Student("S102", "Ben", 75.5));
        addStudent(new Student("S103", "Carla", 92.0));
        addStudent(new Student("S104", "Diego", 81.0));
        addStudent(new Student("S105", "Ella", 90.5));


        Student found = getStudentById("S102");
        if (found != null) {
            System.out.println("Retrieved: " + found);
        } else {
            System.out.println("Student not found");
        }

        if (updateStudentGrade("S103", 95.0)) {
            System.out.println("Updated: " + getStudentById("S103"));
        } else {
            System.out.println("Student not found");
        }
    }

    public boolean addStudent(Student student) {
        if (student == null || student.getId() == null || student.getId().trim().isEmpty()) {
            return false;
        }

        if (studentDirectory.containsKey(student.getId())) {
            return false;
        }

        studentDirectory.put(student.getId(), student);
        return true;
    }

    public Student getStudentById(String id) {
        if (id == null) {
            return null;
        }

        return studentDirectory.get(id);
    }

    public boolean updateStudentGrade(String id, double grade) {
        if (id == null || !studentDirectory.containsKey(id)) {
            return false;
        }

        Student student = studentDirectory.get(id);
        student.setGrade(grade);
        return true;
    }

    public void runLibraryBookTracker() {
        library.clear();

        addBook("Clean Code", 2);
        addBook("Effective Java", 1);

        borrowBook("Clean Code");
        returnBook("Clean Code");

        borrowBook("Effective Java");
        borrowBook("Effective Java");

        removeBook("Effective Java");
        borrowBook("Effective Java");
    }

    public boolean addBook(String title, Integer copies) {
        if (title == null
                || title.trim().isEmpty()
                || copies == null
                || copies < 0) {
            System.out.println("Invalid book data");
            return false;
        }

        if (library.containsKey(title)) {
            System.out.println("Book already exists");
            return false;
        }

        library.put(title, copies);
        System.out.println("Added " + title + " with " + copies + " copies");
        return true;
    }

    public boolean removeBook(String title) {
        if (title == null || !library.containsKey(title)) {
            System.out.println("Book not found");
            return false;
        }

        library.remove(title);
        System.out.println("Removed " + title);
        return true;
    }

    public boolean borrowBook(String title) {
        if (title == null || !library.containsKey(title)) {
            System.out.println("Book not found");
            return false;
        }

        int copies = library.get(title);

        if (copies <= 0) {
            System.out.println("No copies available for " + title);
            return false;
        }

        library.put(title, copies - 1);
        System.out.println("Borrowed " + title + "; copies remaining: " + (copies - 1));
        return true;
    }

    public boolean returnBook(String title) {
        if (title == null || !library.containsKey(title)) {
            System.out.println("Book not found");
            return false;
        }

        int copies = library.get(title);
        library.put(title, copies + 1);
        System.out.println("Returned " + title + "; copies remaining: " + (copies + 1));
        return true;
    }

    public void runFrequencyCounter() {
        System.out.println("Enter a sentence:");

        if (!scanner.hasNextLine()) {
            return;
        }

        String sentence = scanner.nextLine();
        countCharacters(sentence);
        displayFrequencies();
    }

    public void countCharacters(String sentence) {
        frequencies.clear();

        if (sentence == null) {
            return;
        }

        for (int index = 0; index < sentence.length(); index++) {
            char character = sentence.charAt(index);

            if (Character.isLetter(character)) {
                Character key = Character.toLowerCase(character);
                int count = frequencies.getOrDefault(key, 0);
                frequencies.put(key, count + 1);
            }
        }
    }

    public void displayFrequencies() {
        if (frequencies.isEmpty()) {
            System.out.println("No letters found");
            return;
        }

        TreeSet<Character> sortedKeys = new TreeSet<>(frequencies.keySet());

        for (Character key : sortedKeys) {
            System.out.println(key + " = " + frequencies.get(key));
        }
    }
}
