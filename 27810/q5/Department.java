package q5;

import java.time.LocalDate;

public class Department extends Institution {
    private String departmentName;
    private String departmentHead;

    public Department(int id, LocalDate createdDate, LocalDate updatedDate,
                      String institutionName, String code, String address,
                      String departmentName, String departmentHead) {
        super(id, createdDate, updatedDate, institutionName, code, address);
        this.departmentName = departmentName;
        this.departmentHead = departmentHead;
    }

    public String getDepartmentName() {
        return departmentName;
    }

    public void setDepartmentName(String departmentName) {
        if (departmentName == null || departmentName.trim().isEmpty()) {
            System.out.println("Department name cannot be empty -- 27810");
            return;
        }
        this.departmentName = departmentName;
    }

    public String getDepartmentHead() {
        return departmentHead;
    }

    public void setDepartmentHead(String departmentHead) {
        if (departmentHead == null || departmentHead.trim().isEmpty()) {
            System.out.println("Department head cannot be empty -- 27810");
            return;
        }
        this.departmentHead = departmentHead;
    }
}
