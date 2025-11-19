package q4;

import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int id = 0;
        LocalDate createdDate = null;
        LocalDate updatedDate = null;
        String orgName = null;
        String address = null;
        String contactEmail = null;
        String deptName = null;
        String deptCode = null;
        String supplierName = null;
        String supplierTIN = null;
        String contact = null;
        String productName = null;
        double unitPrice = 0;
        int quantity = 0;
        String poNumber = null;
        LocalDate orderDate = null;
        double totalAmount = 0;
        LocalDate deliveryDate = null;
        String deliveredBy = null;
        String inspectorName = null;
        String status = null;
        String remarks = null;
        String invoiceNo = null;
        double invoiceAmount = 0;
        LocalDate reportDate = null;
        String summary = null;
        ProcurementReport procurementReport = null;
        boolean exit = false;

        while (!exit) {
            System.out.println("1. Enter Entity Info");
            System.out.println("2. Enter Organization Info");
            System.out.println("3. Enter Department Info");
            System.out.println("4. Enter Supplier Info");
            System.out.println("5. Enter Product Info");
            System.out.println("6. Enter Purchase Order Info");
            System.out.println("7. Enter Delivery Info");
            System.out.println("8. Enter Inspection Info");
            System.out.println("9. Enter Invoice Info");
            System.out.println("10. Enter Procurement Report Info");
            System.out.println("11. Generate Procurement Report");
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
                    System.out.println("Enter organization name:");
                    orgName = scanner.nextLine();
                    System.out.println("Enter address:");
                    address = scanner.nextLine();
                    System.out.println("Enter contact email:");
                    contactEmail = scanner.nextLine();
                    break;
                case 3:
                    System.out.println("Enter department name:");
                    deptName = scanner.nextLine();
                    System.out.println("Enter department code:");
                    deptCode = scanner.nextLine();
                    break;
                case 4:
                    System.out.println("Enter supplier name:");
                    supplierName = scanner.nextLine();
                    System.out.println("Enter supplier TIN (9 digits):");
                    supplierTIN = scanner.nextLine();
                    System.out.println("Enter contact (10 digits):");
                    contact = scanner.nextLine();
                    break;
                case 5:
                    System.out.println("Enter product name:");
                    productName = scanner.nextLine();
                    System.out.println("Enter unit price:");
                    unitPrice = scanner.nextDouble();
                    scanner.nextLine();
                    System.out.println("Enter quantity:");
                    quantity = scanner.nextInt();
                    scanner.nextLine();
                    break;
                case 6:
                    System.out.println("Enter PO number:");
                    poNumber = scanner.nextLine();
                    System.out.println("Enter order date (YYYY-MM-DD):");
                    orderDate = LocalDate.parse(scanner.nextLine());
                    System.out.println("Enter total amount:");
                    totalAmount = scanner.nextDouble();
                    scanner.nextLine();
                    break;
                case 7:
                    System.out.println("Enter delivery date (YYYY-MM-DD):");
                    deliveryDate = LocalDate.parse(scanner.nextLine());
                    System.out.println("Enter delivered by:");
                    deliveredBy = scanner.nextLine();
                    break;
                case 8:
                    System.out.println("Enter inspector name:");
                    inspectorName = scanner.nextLine();
                    System.out.println("Enter status (Passed/Failed):");
                    status = scanner.nextLine();
                    System.out.println("Enter remarks:");
                    remarks = scanner.nextLine();
                    break;
                case 9:
                    System.out.println("Enter invoice number:");
                    invoiceNo = scanner.nextLine();
                    System.out.println("Enter invoice amount:");
                    invoiceAmount = scanner.nextDouble();
                    scanner.nextLine();
                    break;
                case 10:
                    System.out.println("Enter report date (YYYY-MM-DD):");
                    reportDate = LocalDate.parse(scanner.nextLine());
                    System.out.println("Enter summary:");
                    summary = scanner.nextLine();
                    break;
                case 11:
                    try {
                        procurementReport = new ProcurementReport(id, createdDate, updatedDate, orgName, address, contactEmail,
                                deptName, deptCode, supplierName, supplierTIN, contact, productName, unitPrice, quantity,
                                poNumber, orderDate, totalAmount, deliveryDate, deliveredBy, inspectorName, status, remarks,
                                invoiceNo, invoiceAmount, reportDate, summary);
                        procurementReport.generateProcurementReport();
                    } catch (Exception e) {
                        System.out.println("Error generating procurement report: " + e.getMessage());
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
