package q6;

import java.time.LocalDate;

public class Deduction extends SalaryStructure {
    private double rssbContribution;
    private double payeTax;
    private double loanDeduction;

    public Deduction(int id, LocalDate createdDate, LocalDate updatedDate,
                     String orgName, String orgCode, String rssbNumber, String contactEmail,
                     String deptName, String deptCode, String managerName,
                     int employeeID, String fullName, String position, double baseSalary, boolean rssbRegistered,
                     int month, int year, LocalDate startDate, LocalDate endDate,
                     double basicPay, double transportAllowance, double housingAllowance,
                     double payeTax, double loanDeduction) {
        super(id, createdDate, updatedDate, orgName, orgCode, rssbNumber, contactEmail,
                deptName, deptCode, managerName, employeeID, fullName, position, baseSalary, rssbRegistered,
                month, year, startDate, endDate, basicPay, transportAllowance, housingAllowance);
        this.rssbContribution = computeRssbContribution();
        this.payeTax = payeTax;
        this.loanDeduction = loanDeduction;
    }

    private double computeRssbContribution() {
        double basic = getBasicPay();
        if (basic <= 0) return 0;
        return basic * 0.05; // 5% of basic pay
    }

    public double getRssbContribution() {
        return rssbContribution;
    }

    public void setRssbContribution(double rssbContribution) {
        if (rssbContribution < 0) {
            System.out.println("RSSB contribution must be >= 0 -- 27810");
            return;
        }
        this.rssbContribution = rssbContribution;
    }

    public double getPayeTax() {
        return payeTax;
    }

    public void setPayeTax(double payeTax) {
        if (payeTax < 0) {
            System.out.println("PAYE tax must be >= 0 -- 27810");
            return;
        }
        this.payeTax = payeTax;
    }

    public double getLoanDeduction() {
        return loanDeduction;
    }

    public void setLoanDeduction(double loanDeduction) {
        if (loanDeduction < 0) {
            System.out.println("Loan deduction must be >= 0 -- 27810");
            return;
        }
        this.loanDeduction = loanDeduction;
    }
}

