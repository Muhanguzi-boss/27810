package q6;

import java.time.LocalDate;

public class Organization extends Entity {
    private String orgName;
    private String orgCode;
    private String rssbNumber;
    private String contactEmail;

    public Organization(int id, LocalDate createdDate, LocalDate updatedDate,
                        String orgName, String orgCode, String rssbNumber, String contactEmail) {
        super(id, createdDate, updatedDate);
        this.orgName = orgName;
        this.orgCode = orgCode;
        this.rssbNumber = rssbNumber;
        this.contactEmail = contactEmail;
    }

    public String getOrgName() {
        return orgName;
    }

    public void setOrgName(String orgName) {
        if (orgName == null || orgName.isEmpty()) {
            System.out.println("Organization name cannot be empty -- 27810");
            return;
        }
        this.orgName = orgName;
    }

    public String getOrgCode() {
        return orgCode;
    }

    public void setOrgCode(String orgCode) {
        if (orgCode == null || orgCode.length() < 3) {
            System.out.println("Organization code must be at least 3 characters -- 27810");
            return;
        }
        this.orgCode = orgCode;
    }

    public String getRssbNumber() {
        return rssbNumber;
    }

    public void setRssbNumber(String rssbNumber) {
        if (rssbNumber == null || !rssbNumber.matches("\\d{8}")) {
            System.out.println("RSSB number must be 8 digits -- 27810");
            return;
        }
        this.rssbNumber = rssbNumber;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public void setContactEmail(String contactEmail) {
        if (contactEmail == null || !contactEmail.contains("@")) {
            System.out.println("Invalid email -- 27810");
            return;
        }
        this.contactEmail = contactEmail;
    }
}

