public class HashMap {
    private final java.util.HashMap<String, Student> students = new java.util.HashMap<>();

    public boolean addStudent(Student student) {
        if (student == null || student.getId() == null || student.getId().trim().isEmpty()) {
            System.out.println("Invalid student record");
            return false;
        }

        if (students.containsKey(student.getId())) {
            System.out.println("Student ID already exists");
            return false;
        }

        students.put(student.getId(), student);
        return true;
    }

    public Student getStudent(String id) {
        if (id == null) {
            return null;
        }

        return students.get(id);
    }

    public boolean updateStudent(String id, String name, double grade) {
        if (id == null || !students.containsKey(id)) {
            System.out.println("Student ID not found");
            return false;
        }

        students.put(id, new Student(id, name, grade));
        return true;
    }

    public void displayStudents() {
        if (students.isEmpty()) {
            System.out.println("No student records available");
            return;
        }

        for (java.util.Map.Entry<String, Student> entry : students.entrySet()) {
            System.out.println("[ " + entry.getKey() + " -> " + entry.getValue() +" ]\n");
        }
    }

    public static void main(String[] args) {
        HashMap manager = new HashMap();
        System.out.println("Attempting to add students....");
        manager.addStudent(new Student("S001", "Alice", 88.0));
        manager.addStudent(new Student("S002", "Ben", 75.5));
        manager.addStudent(new Student("S003", "Carla", 92.0));
        System.out.println("\nStudent information: ");
        manager.displayStudents();

        System.out.println("\nAttempting to add dup student id....");
        manager.addStudent(new Student("S001", "Duplicate", 70.0));

        System.out.println("\nRetrieving student id....");
        Student found = manager.getStudent("S002");
        if (found != null) {
            System.out.println(found);
        } else {
            System.out.println("Student not found");
        }
        System.out.println("\nRetrieving non-existing student id....");
        Student missing = manager.getStudent("S999");
        if (missing == null) {
            System.out.println("Student not found");
        }
        System.out.println("\nUpdating student id S003....");
        manager.updateStudent("S003", "Carla", 95.5);

        manager.displayStudents();
    }
}
