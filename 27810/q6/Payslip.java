package q6;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public final class Payslip extends Payroll {
    private String payslipNumber;
    private LocalDate issueDate;

    public Payslip(int id, LocalDate createdDate, LocalDate updatedDate,
                   String orgName, String orgCode, String rssbNumber, String contactEmail,
                   String deptName, String deptCode, String managerName,
                   int employeeID, String fullName, String position, double baseSalary, boolean rssbRegistered,
                   int month, int year, LocalDate startDate, LocalDate endDate,
                   double basicPay, double transportAllowance, double housingAllowance,
                   double payeTax, double loanDeduction,
                   double overtimeHours, double overtimeRate, double bonus,
                   String payslipNumber, LocalDate issueDate) {
        super(id, createdDate, updatedDate, orgName, orgCode, rssbNumber, contactEmail,
                deptName, deptCode, managerName, employeeID, fullName, position, baseSalary, rssbRegistered,
                month, year, startDate, endDate, basicPay, transportAllowance, housingAllowance,
                payeTax, loanDeduction, overtimeHours, overtimeRate, bonus);
        this.payslipNumber = payslipNumber;
        this.issueDate = issueDate;
    }

    public String getPayslipNumber() {
        return payslipNumber;
    }

    public void setPayslipNumber(String payslipNumber) {
        if (payslipNumber == null || payslipNumber.isEmpty()) {
            System.out.println("Payslip number cannot be empty -- 27810");
            return;
        }
        this.payslipNumber = payslipNumber;
    }

    public LocalDate getIssueDate() {
        return issueDate;
    }

    public void setIssueDate(LocalDate issueDate) {
        if (issueDate == null) {
            System.out.println("Issue date cannot be null -- 27810");
            return;
        }
        this.issueDate = issueDate;
    }

    public void generatePayslip() {
        double rssb = getRssbContribution(); // already computed in Deduction constructor
        double paye = getPayeTax();
        double loan = getLoanDeduction();

        double gross = computeGrossSalary();
        double totalDeds = computeTotalDeductions();
        double net = computeNetSalary();

        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd");

        System.out.println("========================================");
        System.out.println("               PAYSLIP                  ");
        System.out.println("========================================");
        System.out.println("Payslip No : " + payslipNumber);
        System.out.println("Issue Date : " + (issueDate != null ? issueDate.format(fmt) : "N/A"));
        System.out.println("----------------------------------------");
        System.out.println("Employee ID : " + getEmployeeID());
        System.out.println("Employee    : " + getFullName());
        System.out.println("Position    : " + getPosition());
        System.out.println("----------------------------------------");
        System.out.printf("Basic Pay           : %.2f%n", getBasicPay());
        System.out.printf("Transport Allowance : %.2f%n", getTransportAllowance());
        System.out.printf("Housing Allowance   : %.2f%n", getHousingAllowance());
        System.out.printf("Overtime (hrs x rate): %.2f%n", getOvertimeHours() * getOvertimeRate());
        System.out.printf("Bonus               : %.2f%n", getBonus());
        System.out.println("----------------------------------------");
        System.out.printf("Gross Salary        : %.2f%n", gross);
        System.out.println("----------------------------------------");
        System.out.printf("RSSB Contribution   : %.2f%n", rssb);
        System.out.printf("PAYE                : %.2f%n", paye);
        System.out.printf("Loan Deduction      : %.2f%n", loan);
        System.out.println("----------------------------------------");
        System.out.printf("Total Deductions    : %.2f%n", totalDeds);
        System.out.println("----------------------------------------");
        System.out.printf("Net Salary          : %.2f%n", net);
        System.out.println("========================================");
    }
}

