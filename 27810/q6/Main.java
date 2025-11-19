package q6;

import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int id = 0;
        LocalDate createdDate = null;
        LocalDate updatedDate = null;
        String orgName = null;
        String orgCode = null;
        String rssbNumber = null;
        String contactEmail = null;
        String deptName = null;
        String deptCode = null;
        String managerName = null;
        int employeeID = 0;
        String fullName = null;
        String position = null;
        double baseSalary = 0;
        boolean rssbRegistered = false;
        int month = 0;
        int year = 0;
        LocalDate startDate = null;
        LocalDate endDate = null;
        double basicPay = 0;
        double transportAllowance = 0;
        double housingAllowance = 0;
        double payeTax = 0;
        double loanDeduction = 0;
        double overtimeHours = 0;
        double overtimeRate = 0;
        double bonus = 0;
        String payslipNumber = null;
        LocalDate issueDate = null;
        Payslip payslip = null;
        boolean exit = false;

        while (!exit) {
            System.out.println("1. Enter Entity Info");
            System.out.println("2. Enter Organization Info");
            System.out.println("3. Enter Department Info");
            System.out.println("4. Enter Employee Info");
            System.out.println("5. Enter Payroll Period Info");
            System.out.println("6. Enter Salary Structure Info");
            System.out.println("7. Enter Deductions Info");
            System.out.println("8. Enter Allowances Info");
            System.out.println("9. Enter Payslip Info");
            System.out.println("10. Generate Payslip");
            System.out.println("11. Exit");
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
                    System.out.println("Enter organization name:");
                    orgName = scanner.nextLine();
                    System.out.println("Enter organization code:");
                    orgCode = scanner.nextLine();
                    System.out.println("Enter RSSB number (8 digits):");
                    rssbNumber = scanner.nextLine();
                    System.out.println("Enter contact email:");
                    contactEmail = scanner.nextLine();
                    break;
                case 3:
                    System.out.println("Enter department name:");
                    deptName = scanner.nextLine();
                    System.out.println("Enter department code:");
                    deptCode = scanner.nextLine();
                    System.out.println("Enter manager name:");
                    managerName = scanner.nextLine();
                    break;
                case 4:
                    System.out.println("Enter employee ID (>=1000):");
                    employeeID = scanner.nextInt();
                    scanner.nextLine();
                    System.out.println("Enter full name:");
                    fullName = scanner.nextLine();
                    System.out.println("Enter position:");
                    position = scanner.nextLine();
                    System.out.println("Enter base salary:");
                    baseSalary = scanner.nextDouble();
                    scanner.nextLine();
                    System.out.println("Is RSSB registered? (true/false):");
                    rssbRegistered = scanner.nextBoolean();
                    scanner.nextLine();
                    break;
                case 5:
                    System.out.println("Enter payroll month (1-12):");
                    month = scanner.nextInt();
                    scanner.nextLine();
                    System.out.println("Enter payroll year (>=2000):");
                    year = scanner.nextInt();
                    scanner.nextLine();
                    System.out.println("Enter payroll start date (YYYY-MM-DD):");
                    startDate = LocalDate.parse(scanner.nextLine());
                    System.out.println("Enter payroll end date (YYYY-MM-DD):");
                    endDate = LocalDate.parse(scanner.nextLine());
                    break;
                case 6:
                    System.out.println("Enter basic pay:");
                    basicPay = scanner.nextDouble();
                    scanner.nextLine();
                    System.out.println("Enter transport allowance:");
                    transportAllowance = scanner.nextDouble();
                    scanner.nextLine();
                    System.out.println("Enter housing allowance:");
                    housingAllowance = scanner.nextDouble();
                    scanner.nextLine();
                    break;
                case 7:
                    System.out.println("Enter PAYE tax amount:");
                    payeTax = scanner.nextDouble();
                    scanner.nextLine();
                    System.out.println("Enter loan deduction amount:");
                    loanDeduction = scanner.nextDouble();
                    scanner.nextLine();
                    break;
                case 8:
                    System.out.println("Enter overtime hours:");
                    overtimeHours = scanner.nextDouble();
                    scanner.nextLine();
                    System.out.println("Enter overtime rate:");
                    overtimeRate = scanner.nextDouble();
                    scanner.nextLine();
                    System.out.println("Enter bonus amount:");
                    bonus = scanner.nextDouble();
                    scanner.nextLine();
                    break;
                case 9:
                    System.out.println("Enter payslip number:");
                    payslipNumber = scanner.nextLine();
                    System.out.println("Enter issue date (YYYY-MM-DD):");
                    issueDate = LocalDate.parse(scanner.nextLine());
                    break;
                case 10:
                    try {
                        payslip = new Payslip(id, createdDate, updatedDate,
                                orgName, orgCode, rssbNumber, contactEmail,
                                deptName, deptCode, managerName,
                                employeeID, fullName, position, baseSalary, rssbRegistered,
                                month, year, startDate, endDate,
                                basicPay, transportAllowance, housingAllowance,
                                payeTax, loanDeduction,
                                overtimeHours, overtimeRate, bonus,
                                payslipNumber, issueDate);
                        payslip.generatePayslip();
                    } catch (Exception e) {
                        System.out.println("Error generating payslip: " + e.getMessage());
                    }
                    break;
                case 11:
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

