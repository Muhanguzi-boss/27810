package q5;

import java.time.LocalDate;

public final class AttendanceSummary extends LeaveRequest {
    private LocalDate reportDate;
    private int totalPresent;
    private int totalAbsent;

    public AttendanceSummary(int id, LocalDate createdDate, LocalDate updatedDate,
                             String institutionName, String code, String address,
                             String departmentName, String departmentHead,
                             String courseName, String courseCode, int credits,
                             String instructorName, String email, String phone,
                             String studentName, String studentID, int age,
                             LocalDate sessionDate, String topic,
                             String recordStudentID, int sessionID, String status,
                             LocalDate requestDate, String reason, boolean approved,
                             LocalDate reportDate, int totalPresent, int totalAbsent) {
        super(id, createdDate, updatedDate, institutionName, code, address, departmentName, departmentHead, courseName, courseCode, credits, instructorName, email, phone, studentName, studentID, age, sessionDate, topic, recordStudentID, sessionID, status, requestDate, reason, approved);
        this.reportDate = reportDate;
        this.totalPresent = totalPresent;
        this.totalAbsent = totalAbsent;
    }

    public LocalDate getReportDate() {
        return reportDate;
    }

    public void setReportDate(LocalDate reportDate) {
        this.reportDate = reportDate;
    }

    public int getTotalPresent() {
        return totalPresent;
    }

    public void setTotalPresent(int totalPresent) {
        this.totalPresent = totalPresent;
    }

    public int getTotalAbsent() {
        return totalAbsent;
    }

    public void setTotalAbsent(int totalAbsent) {
        this.totalAbsent = totalAbsent;
    }

    public double generateSummary() {
        int totalSessions = totalPresent + totalAbsent;
        if (totalSessions == 0) {
            return 0.0;
        }
        return ((double) totalPresent / totalSessions) * 100;
    }

    public void generateAttendanceReport() {
        double attendancePercentage = generateSummary();
        System.out.println("\n========== ATTENDANCE SUMMARY REPORT ==========");
        System.out.println("Report Date: " + reportDate);
        System.out.println("Generated On: " + LocalDate.now());
        System.out.println("Student ID: 27810");
        System.out.println("\n--- Entity Information ---");
        System.out.println("ID: " + getId());
        System.out.println("Created Date: " + getCreatedDate());
        System.out.println("Updated Date: " + getUpdatedDate());
        System.out.println("\n--- Institution Information ---");
        System.out.println("Institution Name: " + getInstitutionName());
        System.out.println("Institution Code: " + getCode());
        System.out.println("Address: " + getAddress());
        System.out.println("\n--- Department Information ---");
        System.out.println("Department Name: " + getDepartmentName());
        System.out.println("Department Head: " + getDepartmentHead());
        System.out.println("\n--- Course Information ---");
        System.out.println("Course Name: " + getCourseName());
        System.out.println("Course Code: " + getCourseCode());
        System.out.println("Credits: " + getCredits());
        System.out.println("\n--- Instructor Information ---");
        System.out.println("Instructor Name: " + getInstructorName());
        System.out.println("Email: " + getEmail());
        System.out.println("Phone: " + getPhone());
        System.out.println("\n--- Student Information ---");
        System.out.println("Student Name: " + getStudentName());
        System.out.println("Student ID: " + getStudentID());
        System.out.println("Age: " + getAge());
        System.out.println("\n--- Class Session ---");
        System.out.println("Session Date: " + getSessionDate());
        System.out.println("Topic: " + getTopic());
        System.out.println("\n--- Attendance Record ---");
        System.out.println("Record Student ID: " + getRecordStudentID());
        System.out.println("Session ID: " + getSessionID());
        System.out.println("Status: " + getStatus());
        System.out.println("\n--- Leave Request ---");
        System.out.println("Request Date: " + getRequestDate());
        System.out.println("Reason: " + getReason());
        System.out.println("Approved: " + (isApproved() ? "Yes" : "No"));
        System.out.println("\n--- Attendance Summary ---");
        System.out.println("Total Present: " + totalPresent);
        System.out.println("Total Absent: " + totalAbsent);
        System.out.println("Total Sessions: " + (totalPresent + totalAbsent));
        System.out.println("Attendance Percentage: " + String.format("%.2f", attendancePercentage) + "%");
        System.out.println("===============================================\n");
    }
}
