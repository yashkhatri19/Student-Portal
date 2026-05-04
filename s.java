import java.io.*;
import java.util.*;
class Student implements Serializable {
    private String name;
    private int rollNumber;
    private String grade;
    private int age;
    public Student(String name, int rollNumber, String grade, int age) {
        this.name = name;
        this.rollNumber = rollNumber;
        this.grade = grade;
        this.age = age;
    }
    public String getName() {
        return name;
    }
    public int getRollNumber() {
        return rollNumber;
    }
    public String getGrade() {
        return grade;
    }
    public int getAge() {
        return age;
    }
    public void setName(String name) {
        this.name = name;
    }
    public void setGrade(String grade) {
        this.grade = grade;
    }
    public void setAge(int age) {
        this.age = age;
    }
    @Override
    public String toString() {
        return "Roll No: " + rollNumber +
               ", Name: " + name +
               ", Grade: " + grade +
               ", Age: " + age;
    }
}
/* ============ STUDENT MANAGEMENT SYSTEM ============ */
class StudentManagementSystem {
    private List<Student> students;
    private final String FILE_NAME = "students.dat";
    public StudentManagementSystem() {
        students = loadFromFile();
    }
    public void addStudent(Student student) {
        students.add(student);
        saveToFile();
    }
    public boolean removeStudent(int rollNumber) {
        Iterator<Student> iterator = students.iterator();
        while (iterator.hasNext()) {
            if (iterator.next().getRollNumber() == rollNumber) {
                iterator.remove();
                saveToFile();
                return true;
            }
        }
        return false;
    }
    public Student searchStudent(int rollNumber) {
        for (Student s : students) {
            if (s.getRollNumber() == rollNumber) {
                return s;
            }
        }
        return null;
    }
    public void displayAllStudents() {
        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }
        for (Student s : students) {
            System.out.println(s);
        }
    }
    private void saveToFile() {
        try (ObjectOutputStream oos =
                     new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(students);
        } catch (IOException e) {
            System.out.println("Error saving student data.");
        }
    }
    private List<Student> loadFromFile() {
        try (ObjectInputStream ois =
                     new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            return (List<Student>) ois.readObject();
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }
}
/* =================== MAIN CLASS =================== */
 class S{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentManagementSystem sms = new StudentManagementSystem();
        while (true) {
            System.out.println("\n===== Student Management System =====");
            System.out.println("1. Add Student");
            System.out.println("2. Edit Student");
            System.out.println("3. Remove Student");
            System.out.println("4. Search Student");
            System.out.println("5. Display All Students");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine(); // clear buffer
            switch (choice) {
                case 1:
                    addStudent(sc, sms);
                    break;
                case 2:
                    editStudent(sc, sms);
                    break;
                case 3:
                    System.out.print("Enter roll number to remove: ");
                    int roll = sc.nextInt();
                    System.out.println(
                            sms.removeStudent(roll)
                                    ? "Student removed successfully."
                                    : "Student not found."
                    );
                    break;
                case 4:
                    System.out.print("Enter roll number to search: ");
                    roll = sc.nextInt();
                    Student s = sms.searchStudent(roll);
                    System.out.println(s != null ? s : "Student not found.");
                    break;
                case 5:
                    sms.displayAllStudents();
                    break;
                case 6:
                    System.out.println("Exiting application...");
                    System.exit(0);
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
    /* -------- ADD STUDENT WITH VALIDATION -------- */
    private static void addStudent(Scanner sc, StudentManagementSystem sms) {
        System.out.print("Enter name: ");
        String name = sc.nextLine();
        if (name.trim().isEmpty()) {
            System.out.println("Name cannot be empty.");
            return;
        }
        System.out.print("Enter roll number: ");
        int roll = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter grade: ");
        String grade = sc.nextLine();
        System.out.print("Enter age: ");
        int age = sc.nextInt();
        sms.addStudent(new Student(name, roll, grade, age));
        System.out.println("Student added successfully.");
    }
    /* -------- EDIT STUDENT -------- */
    private static void editStudent(Scanner sc, StudentManagementSystem sms) {
        System.out.print("Enter roll number to edit: ");
        int roll = sc.nextInt();
        sc.nextLine();
        Student student = sms.searchStudent(roll);
        if (student == null) {
            System.out.println("Student not found.");
            return;
        }
        System.out.print("Enter new name: ");
        student.setName(sc.nextLine());
        System.out.print("Enter new grade: ");
        student.setGrade(sc.nextLine());
        System.out.print("Enter new age: ");
        student.setAge(sc.nextInt());
        System.out.println("Student updated successfully.");
    }
}
