package placement.java;

public class student {

    private int studentId;
    private String studentName;
    private String department;
    private double marks;

    // No-argument constructor
    public student() {
    }

    // Parameterized constructor
    public student(int studentId, String studentName, String department, double marks) {
        setStudentId(studentId);
        setStudentName(studentName);
        setDepartment(department);
        setMarks(marks);
    }

    // Getter methods
    public int getStudentId() {
        return studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public String getDepartment() {
        return department;
    }

    public double getMarks() {
        return marks;
    }

    // Setter methods with validation
    public void setStudentId(int studentId) {
        if (studentId > 0) {
            this.studentId = studentId;
        }
    }

    public void setStudentName(String studentName) {
        if (studentName != null && !studentName.trim().isEmpty()) {
            this.studentName = studentName;
        }
    }

    public void setDepartment(String department) {
        if (department != null && !department.trim().isEmpty()) {
            this.department = department;
        }
    }

    public void setMarks(double marks) {
        if (marks >= 0 && marks <= 100) {
            this.marks = marks;
        }
    }

    // Display student details
    public void displayDetails() {
        System.out.println("Student ID: " + studentId);
        System.out.println("Student Name: " + studentName);
        System.out.println("Department: " + department);
        System.out.println("Marks: " + marks);

        if (isPassed()) {
            System.out.println("Result: Passed");
        } else {
            System.out.println("Result: Failed");
        }
    }

    // Check pass or fail
    public boolean isPassed() {
        return marks >= 40;
    }
}
------------------------------------------------------------------

package placement.java;



import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        student[] students = new student[100];

        int count = 0;
        int choice;

        do {
            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. Display All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Marks");
            System.out.println("5. Find Topper");
            System.out.println("6. Display Passed Students");
            System.out.println("7. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    if (count == 100) {
                        System.out.println("Student array is full.");
                        break;
                    }

                    System.out.print("Enter Student ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    if (id <= 0) {
                        System.out.println("Student ID must be positive.");
                        break;
                    }

                    boolean duplicate = false;

                    for (int i = 0; i < count; i++) {
                        if (students[i].getStudentId() == id) {
                            duplicate = true;
                            break;
                        }
                    }

                    if (duplicate) {
                        System.out.println("Duplicate Student ID not allowed.");
                        break;
                    }

                    System.out.print("Enter Student Name: ");
                    String name = sc.nextLine();

                    if (name.trim().isEmpty()) {
                        System.out.println("Name cannot be empty.");
                        break;
                    }

                    System.out.print("Enter Department: ");
                    String dept = sc.nextLine();

                    if (dept.trim().isEmpty()) {
                        System.out.println("Department cannot be empty.");
                        break;
                    }

                    System.out.print("Enter Marks: ");
                    double marks = sc.nextDouble();

                    if (marks < 0 || marks > 100) {
                        System.out.println("Invalid marks. Enter 0 to 100.");
                        break;
                    }

                    students[count] = new student(id, name, dept, marks);
                    count++;

                    System.out.println("Student added successfully.");
                    break;

                case 2:
                    if (count == 0) {
                        System.out.println("No student records available.");
                    } else {
                        System.out.println("\n===== STUDENT DETAILS =====");

                        for (int i = 0; i < count; i++) {
                            students[i].displayDetails();
                            System.out.println("-------------------");
                        }
                    }
                    break;

                case 3:
                    System.out.print("Enter Student ID: ");
                    id = sc.nextInt();

                    boolean found = false;

                    for (int i = 0; i < count; i++) {
                        if (students[i].getStudentId() == id) {
                            System.out.println("\nStudent found:");
                            students[i].displayDetails();
                            found = true;
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("Student not found.");
                    }
                    break;

                case 4:
                    System.out.print("Enter Student ID: ");
                    id = sc.nextInt();

                    found = false;

                    for (int i = 0; i < count; i++) {
                        if (students[i].getStudentId() == id) {

                            System.out.print("Enter New Marks: ");
                            marks = sc.nextDouble();

                            if (marks >= 0 && marks <= 100) {
                                students[i].setMarks(marks);
                                System.out.println("Marks updated successfully.");
                                System.out.println("Updated Marks: " + students[i].getMarks());
                            } else {
                                System.out.println("Invalid marks. Enter 0 to 100.");
                            }

                            found = true;
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("Student not found.");
                    }
                    break;

                case 5:
                    if (count == 0) {
                        System.out.println("No student records available.");
                    } else {
                        int topper = 0;

                        for (int i = 1; i < count; i++) {
                            if (students[i].getMarks() > students[topper].getMarks()) {
                                topper = i;
                            }
                        }

                        System.out.println("\n===== TOPPER DETAILS =====");
                        students[topper].displayDetails();
                    }
                    break;

                case 6:
                    if (count == 0) {
                        System.out.println("No student records available.");
                    } else {
                        boolean passed = false;

                        System.out.println("\n===== PASSED STUDENTS =====");

                        for (int i = 0; i < count; i++) {
                            if (students[i].isPassed()) {
                                students[i].displayDetails();
                                System.out.println("-------------------");
                                passed = true;
                            }
                        }

                        if (!passed) {
                            System.out.println("No students have passed.");
                        }
                    }
                    break;

                case 7:
                    System.out.println("Exiting Student Record Management System.");
                    System.out.println("Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }

        } while (choice != 7);

        sc.close();
    }
}

