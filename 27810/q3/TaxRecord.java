package q3;

import java.time.LocalDate;

public final class TaxRecord extends Payment {
    private String receiptNo;
    private double totalTax;
    private double credits;

    public TaxRecord(int id, LocalDate createdDate, LocalDate updatedDate,
                     String authorityName, String region, String email,
                     String categoryName, double rate, String code,
                     String tin, String taxpayerName, String address,
                     String employerName, String employerTIN, String contact,
                     String employeeName, double salary, String employeeTIN,
                     String declarationMonth, double totalIncome,
                     LocalDate assessmentDate, double assessedTax,
                     LocalDate paymentDate, double paymentAmount,
                     String receiptNo, double totalTax, double credits) {
        super(id, createdDate, updatedDate, authorityName, region, email, categoryName, rate, code, tin, taxpayerName, address, employerName, employerTIN, contact, employeeName, salary, employeeTIN, declarationMonth, totalIncome, assessmentDate, assessedTax, paymentDate, paymentAmount);
        this.receiptNo = receiptNo;
        this.totalTax = totalTax;
        this.credits = credits;
    }

    public String getReceiptNo() {
        return receiptNo;
    }

    public void setReceiptNo(String receiptNo) {
        this.receiptNo = receiptNo;
    }

    public double getTotalTax() {
        return totalTax;
    }

    public void setTotalTax(double totalTax) {
        this.totalTax = totalTax;
    }

    public double getCredits() {
        return credits;
    }

    public void setCredits(double credits) {
        this.credits = credits;
    }

    public double computeTax() {
        double tax = (getSalary() * getRate()) - credits;
        return Math.max(tax, 0);
    }

    public void generateTaxRecord() {
        double computedTax = computeTax();
        System.out.println("\n========== TAX RECORD ==========");
        System.out.println("Receipt No: " + receiptNo);
        System.out.println("Date: " + LocalDate.now());
        System.out.println("\n--- Entity Information ---");
        System.out.println("ID: " + getId());
        System.out.println("Created Date: " + getCreatedDate());
        System.out.println("Updated Date: " + getUpdatedDate());
        System.out.println("\n--- Tax Authority ---");
        System.out.println("Authority Name: " + getAuthorityName());
        System.out.println("Region: " + getRegion());
        System.out.println("Email: " + getEmail());
        System.out.println("\n--- Tax Category ---");
        System.out.println("Category Name: " + getCategoryName());
        System.out.println("Tax Rate: " + (getRate() * 100) + "%");
        System.out.println("Code: " + getCode());
        System.out.println("\n--- Taxpayer Information ---");
        System.out.println("Taxpayer Name: " + getTaxpayerName());
        System.out.println("TIN: " + getTin());
        System.out.println("Address: " + getAddress());
        System.out.println("\n--- Employer Information ---");
        System.out.println("Employer Name: " + getEmployerName());
        System.out.println("Employer TIN: " + getEmployerTIN());
        System.out.println("Contact: " + getContact());
        System.out.println("\n--- Employee Information ---");
        System.out.println("Employee Name: " + getEmployeeName());
        System.out.println("Employee TIN: " + getEmployeeTIN());
        System.out.println("Salary: $" + String.format("%.2f", getSalary()));
        System.out.println("\n--- Tax Declaration ---");
        System.out.println("Declaration Month: " + getDeclarationMonth());
        System.out.println("Total Income: $" + String.format("%.2f", getTotalIncome()));
        System.out.println("\n--- Tax Assessment ---");
        System.out.println("Assessment Date: " + getAssessmentDate());
        System.out.println("Assessed Tax: $" + String.format("%.2f", getAssessedTax()));
        System.out.println("\n--- Payment Information ---");
        System.out.println("Payment Date: " + getPaymentDate());
        System.out.println("Payment Amount: $" + String.format("%.2f", getPaymentAmount()));
        System.out.println("\n--- Tax Computation ---");
        System.out.println("Credits Applied: $" + String.format("%.2f", credits));
        System.out.println("Computed Tax: $" + String.format("%.2f", computedTax));
        System.out.println("Total Tax: $" + String.format("%.2f", totalTax));
        System.out.println("================================\n");
    }
}