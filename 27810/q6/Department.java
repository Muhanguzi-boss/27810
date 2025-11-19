package q6;

import java.time.LocalDate;

public class Department extends Organization {
    private String deptName;
    private String deptCode;
    private String managerName;

    public Department(int id, LocalDate createdDate, LocalDate updatedDate,
                      String orgName, String orgCode, String rssbNumber, String contactEmail,
                      String deptName, String deptCode, String managerName) {
        super(id, createdDate, updatedDate, orgName, orgCode, rssbNumber, contactEmail);
        this.deptName = deptName;
        this.deptCode = deptCode;
        this.managerName = managerName;
    }

    public String getDeptName() {
        return deptName;
    }

    public void setDeptName(String deptName) {
        if (deptName == null || deptName.isEmpty()) {
            System.out.println("Department name cannot be empty -- 27810");
            return;
        }
        this.deptName = deptName;
    }

    public String getDeptCode() {
        return deptCode;
    }

    public void setDeptCode(String deptCode) {
        if (deptCode == null || deptCode.length() < 3) {
            System.out.println("Department code must be at least 3 characters -- 27810");
            return;
        }
        this.deptCode = deptCode;
    }

    public String getManagerName() {
        return managerName;
    }

    public void setManagerName(String managerName) {
        if (managerName == null || managerName.isEmpty()) {
            System.out.println("Manager name cannot be empty -- 27810");
            return;
        }
        this.managerName = managerName;
    }
}

