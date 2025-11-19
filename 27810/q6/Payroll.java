package q6;

import java.time.LocalDate;

public class Payroll extends Allowance {
    private double grossSalary;
    private double totalDeductions;
    private double netSalary;

    public Payroll(int id, LocalDate createdDate, LocalDate updatedDate,
                   String orgName, String orgCode, String rssbNumber, String contactEmail,
                   String deptName, String deptCode, String managerName,
                   int employeeID, String fullName, String position, double baseSalary, boolean rssbRegistered,
                   int month, int year, LocalDate startDate, LocalDate endDate,
                   double basicPay, double transportAllowance, double housingAllowance,
                   double payeTax, double loanDeduction,
                   double overtimeHours, double overtimeRate, double bonus) {
        super(id, createdDate, updatedDate, orgName, orgCode, rssbNumber, contactEmail,
                deptName, deptCode, managerName, employeeID, fullName, position, baseSalary, rssbRegistered,
                month, year, startDate, endDate, basicPay, transportAllowance, housingAllowance, payeTax, loanDeduction,
                overtimeHours, overtimeRate, bonus);
        this.grossSalary = 0;
        this.totalDeductions = 0;
        this.netSalary = 0;
    }

    public double computeGrossSalary() {
        double basic = getBasicPay();
        double transport = getTransportAllowance();
        double housing = getHousingAllowance();
        double overtime = getOvertimeHours() * getOvertimeRate();
        double bonus = getBonus();
        grossSalary = basic + transport + housing + overtime + bonus;
        return grossSalary;
    }

    public double computeTotalDeductions() {
        double rssb = getRssbContribution();
        double paye = getPayeTax();
        double loan = getLoanDeduction();
        totalDeductions = rssb + paye + loan;
        return totalDeductions;
    }

    public double computeNetSalary() {
        computeGrossSalary();
        computeTotalDeductions();
        netSalary = grossSalary - totalDeductions;
        if (netSalary < 0) netSalary = 0;
        return netSalary;
    }

    public double getGrossSalary() {
        return grossSalary;
    }

    public double getTotalDeductions() {
        return totalDeductions;
    }

    public double getNetSalary() {
        return netSalary;
    }
}

