package q5;

import java.time.LocalDate;

public class AttendanceRecord extends ClassSession {
    private String recordStudentID;
    private int sessionID;
    private String status;

    public AttendanceRecord(int id, LocalDate createdDate, LocalDate updatedDate,
                            String institutionName, String code, String address,
                            String departmentName, String departmentHead,
                            String courseName, String courseCode, int credits,
                            String instructorName, String email, String phone,
                            String studentName, String studentID, int age,
                            LocalDate sessionDate, String topic,
                            String recordStudentID, int sessionID, String status) {
        super(id, createdDate, updatedDate, institutionName, code, address, departmentName, departmentHead, courseName, courseCode, credits, instructorName, email, phone, studentName, studentID, age, sessionDate, topic);
        this.recordStudentID = recordStudentID;
        this.sessionID = sessionID;
        this.status = status;
    }

    public String getRecordStudentID() {
        return recordStudentID;
    }

    public void setRecordStudentID(String recordStudentID) {
        this.recordStudentID = recordStudentID;
    }

    public int getSessionID() {
        return sessionID;
    }

    public void setSessionID(int sessionID) {
        this.sessionID = sessionID;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        if (status == null || (!status.equalsIgnoreCase("Present") && !status.equalsIgnoreCase("Absent"))) {
            System.out.println("Status must be 'Present' or 'Absent' -- 27810");
            return;
        }
        this.status = status;
    }
}