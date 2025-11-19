package q5;

import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int id = 0;
        LocalDate createdDate = null;
        LocalDate updatedDate = null;
        String institutionName = null;
        String code = null;
        String address = null;
        String departmentName = null;
        String departmentHead = null;
        String courseName = null;
        String courseCode = null;
        int credits = 0;
        String instructorName = null;
        String email = null;
        String phone = null;
        String studentName = null;
        String studentID = null;
        int age = 0;
        LocalDate sessionDate = null;
        String topic = null;
        String recordStudentID = null;
        int sessionID = 0;
        String status = null;
        LocalDate requestDate = null;
        String reason = null;
        boolean approved = false;
        LocalDate reportDate = null;
        int totalPresent = 0;
        int totalAbsent = 0;
        AttendanceSummary attendanceSummary = null;
        boolean exit = false;

        while (!exit) {
            System.out.println("1. Enter Entity Info");
            System.out.println("2. Enter Institution Info");
            System.out.println("3. Enter Department Info");
            System.out.println("4. Enter Course Info");
            System.out.println("5. Enter Instructor Info");
            System.out.println("6. Enter Student Info");
            System.out.println("7. Enter Class Session Info");
            System.out.println("8. Enter Attendance Record Info");
            System.out.println("9. Enter Leave Request Info");
            System.out.println("10. Enter Attendance Summary Info");
            System.out.println("11. Generate Attendance Report");
            System.out.println("12. Exit");
            System.out.print("Choose an option: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.println("Enter ID:");
                    id = scanner.nextInt();
                    scanner.nextLine();
                    System.out.println("Enter created date (YYYY-MM-DD):");
                    createdDate = LocalDate.parse(scanner.nextLine());
                    System.out.println("Enter updated date (YYYY-MM-DD):");
                    updatedDate = LocalDate.parse(scanner.nextLine());
                    break;
                case 2:
                    System.out.println("Enter institution name:");
                    institutionName = scanner.nextLine();
                    System.out.println("Enter institution code:");
                    code = scanner.nextLine();
                    System.out.println("Enter address:");
                    address = scanner.nextLine();
                    break;
                case 3:
                    System.out.println("Enter department name:");
                    departmentName = scanner.nextLine();
                    System.out.println("Enter department head:");
                    departmentHead = scanner.nextLine();
                    break;
                case 4:
                    System.out.println("Enter course name:");
                    courseName = scanner.nextLine();
                    System.out.println("Enter course code:");
                    courseCode = scanner.nextLine();
                    System.out.println("Enter credits:");
                    credits = scanner.nextInt();
                    scanner.nextLine();
                    break;
                case 5:
                    System.out.println("Enter instructor name:");
                    instructorName = scanner.nextLine();
                    System.out.println("Enter email:");
                    email = scanner.nextLine();
                    System.out.println("Enter phone (10 digits):");
                    phone = scanner.nextLine();
                    break;
                case 6:
                    System.out.println("Enter student name:");
                    studentName = scanner.nextLine();
                    System.out.println("Enter student ID:");
                    studentID = scanner.nextLine();
                    System.out.println("Enter age:");
                    age = scanner.nextInt();
                    scanner.nextLine();
                    break;
                case 7:
                    System.out.println("Enter session date (YYYY-MM-DD):");
                    sessionDate = LocalDate.parse(scanner.nextLine());
                    System.out.println("Enter topic:");
                    topic = scanner.nextLine();
                    break;
                case 8:
                    System.out.println("Enter record student ID:");
                    recordStudentID = scanner.nextLine();
                    System.out.println("Enter session ID:");
                    sessionID = scanner.nextInt();
                    scanner.nextLine();
                    System.out.println("Enter status (Present/Absent):");
                    status = scanner.nextLine();
                    break;
                case 9:
                    System.out.println("Enter request date (YYYY-MM-DD):");
                    requestDate = LocalDate.parse(scanner.nextLine());
                    System.out.println("Enter reason:");
                    reason = scanner.nextLine();
                    System.out.println("Is approved? (true/false):");
                    approved = scanner.nextBoolean();
                    scanner.nextLine();
                    break;
                case 10:
                    System.out.println("Enter report date (YYYY-MM-DD):");
                    reportDate = LocalDate.parse(scanner.nextLine());
                    System.out.println("Enter total present:");
                    totalPresent = scanner.nextInt();
                    scanner.nextLine();
                    System.out.println("Enter total absent:");
                    totalAbsent = scanner.nextInt();
                    scanner.nextLine();
                    break;
                case 11:
                    try {
                        attendanceSummary = new AttendanceSummary(id, createdDate, updatedDate, institutionName, code, address,
                                departmentName, departmentHead, courseName, courseCode, credits, instructorName, email, phone,
                                studentName, studentID, age, sessionDate, topic, recordStudentID, sessionID, status,
                                requestDate, reason, approved, reportDate, totalPresent, totalAbsent);
                        attendanceSummary.generateAttendanceReport();
                    } catch (Exception e) {
                        System.out.println("Error generating attendance report: " + e.getMessage());
                    }
                    break;
                case 12:
                    exit = true;
                    break;
                default:
                    System.out.println("Invalid choice!");
                    break;
            }
        }

        scanner.close();
    }
}