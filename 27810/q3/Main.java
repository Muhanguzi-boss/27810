package q3;

import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int id = 0;
        LocalDate createdDate = null;
        LocalDate updatedDate = null;
        String authorityName = null;
        String region = null;
        String email = null;
        String categoryName = null;
        double rate = 0;
        String code = null;
        String tin = null;
        String taxpayerName = null;
        String address = null;
        String employerName = null;
        String employerTIN = null;
        String contact = null;
        String employeeName = null;
        double salary = 0;
        String employeeTIN = null;
        String declarationMonth = null;
        double totalIncome = 0;
        LocalDate assessmentDate = null;
        double assessedTax = 0;
        LocalDate paymentDate = null;
        double paymentAmount = 0;
        String receiptNo = null;
        double totalTax = 0;
        double credits = 0;
        TaxRecord taxRecord = null;
        boolean exit = false;

        while (!exit) {
            System.out.println("1. Enter Entity Info");
            System.out.println("2. Enter Tax Authority Info");
            System.out.println("3. Enter Tax Category Info");
            System.out.println("4. Enter Taxpayer Info");
            System.out.println("5. Enter Employer Info");
            System.out.println("6. Enter Employee Info");
            System.out.println("7. Enter Tax Declaration Info");
            System.out.println("8. Enter Tax Assessment Info");
            System.out.println("9. Enter Payment Info");
            System.out.println("10. Enter Tax Record Info");
            System.out.println("11. Generate Tax Record");
            System.out.println("12. Exit");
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
                    System.out.println("Enter authority name:");
                    authorityName = scanner.nextLine();
                    System.out.println("Enter region:");
                    region = scanner.nextLine();
                    System.out.println("Enter email:");
                    email = scanner.nextLine();
                    break;
                case 3:
                    System.out.println("Enter category name:");
                    categoryName = scanner.nextLine();
                    System.out.println("Enter tax rate (e.g., 0.15 for 15%):");
                    rate = scanner.nextDouble();
                    scanner.nextLine();
                    System.out.println("Enter code:");
                    code = scanner.nextLine();
                    break;
                case 4:
                    System.out.println("Enter TIN (9 digits):");
                    tin = scanner.nextLine();
                    System.out.println("Enter taxpayer name:");
                    taxpayerName = scanner.nextLine();
                    System.out.println("Enter address:");
                    address = scanner.nextLine();
                    break;
                case 5:
                    System.out.println("Enter employer name:");
                    employerName = scanner.nextLine();
                    System.out.println("Enter employer TIN (9 digits):");
                    employerTIN = scanner.nextLine();
                    System.out.println("Enter contact (10 digits):");
                    contact = scanner.nextLine();
                    break;
                case 6:
                    System.out.println("Enter employee name:");
                    employeeName = scanner.nextLine();
                    System.out.println("Enter salary:");
                    salary = scanner.nextDouble();
                    scanner.nextLine();
                    System.out.println("Enter employee TIN (9 digits):");
                    employeeTIN = scanner.nextLine();
                    break;
                case 7:
                    System.out.println("Enter declaration month:");
                    declarationMonth = scanner.nextLine();
                    System.out.println("Enter total income:");
                    totalIncome = scanner.nextDouble();
                    scanner.nextLine();
                    break;
                case 8:
                    System.out.println("Enter assessment date (YYYY-MM-DD):");
                    assessmentDate = LocalDate.parse(scanner.nextLine());
                    System.out.println("Enter assessed tax:");
                    assessedTax = scanner.nextDouble();
                    scanner.nextLine();
                    break;
                case 9:
                    System.out.println("Enter payment date (YYYY-MM-DD):");
                    paymentDate = LocalDate.parse(scanner.nextLine());
                    System.out.println("Enter payment amount:");
                    paymentAmount = scanner.nextDouble();
                    scanner.nextLine();
                    break;
                case 10:
                    System.out.println("Enter receipt number:");
                    receiptNo = scanner.nextLine();
                    System.out.println("Enter total tax:");
                    totalTax = scanner.nextDouble();
                    scanner.nextLine();
                    System.out.println("Enter tax credits:");
                    credits = scanner.nextDouble();
                    scanner.nextLine();
                    break;
                case 11:
                    try {
                        taxRecord = new TaxRecord(id, createdDate, updatedDate, authorityName, region, email,
                                categoryName, rate, code, tin, taxpayerName, address, employerName, employerTIN, contact,
                                employeeName, salary, employeeTIN, declarationMonth, totalIncome, assessmentDate, assessedTax,
                                paymentDate, paymentAmount, receiptNo, totalTax, credits);
                        taxRecord.generateTaxRecord();
                    } catch (Exception e) {
                        System.out.println("Error generating tax record: " + e.getMessage());
                    }
                    break;
                case 12:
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
