import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int id = 0;
        LocalDate createdDate = null;
        LocalDate updatedDate = null;
        String warehouseName = null;
        String location = null;
        String contactNumber = null;
        String categoryName = null;
        String categoryCode = null;
        String supplierName = null;
        String supplierEmail = null;
        String supplierPhone = null;
        String productName = null;
        double unitPrice = 0;
        int stockLimit = 0;
        int quantityAvailable = 0;
        int reorderLevel = 0;
        LocalDate purchaseDate = null;
        int purchasedQuantity = 0;
        String supplierNameUsed = null;
        LocalDate saleDate = null;
        int soldQuantity = 0;
        String customerName = null;
        int totalItems = 0;
        double stockValue = 0;
        LocalDate reportDate = null;
        String remarks = null;
        StockReport report = null;
        boolean exit = false;
        while (!exit) {
            System.out.println("1. Enter Entity Info");
            System.out.println("2. Enter WareHouse Info");
            System.out.println("3. Enter Category Info");
            System.out.println("4. Enter Supplier Info");
            System.out.println("5. Enter Product Info");
            System.out.println("6. Enter Stock Item Info");
            System.out.println("7. Enter Purchase Info");
            System.out.println("8. Enter Sale Info");
            System.out.println("9. Enter Inventory Info");
            System.out.println("10. Enter Stock Report Info");
            System.out.println("11. Generate Report");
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
                    System.out.println("Enter warehouse name:");
                    warehouseName = scanner.nextLine();
                    System.out.println("Enter warehouse location:");
                    location = scanner.nextLine();
                    System.out.println("Enter warehouse contact number:");
                    contactNumber = scanner.nextLine();
                    break;
                case 3:
                    System.out.println("Enter category name:");
                    categoryName = scanner.nextLine();
                    System.out.println("Enter category code:");
                    categoryCode = scanner.nextLine();
                    break;
                case 4:
                    System.out.println("Enter supplier name:");
                    supplierName = scanner.nextLine();
                    System.out.println("Enter supplier email:");
                    supplierEmail = scanner.nextLine();
                    System.out.println("Enter supplier phone:");
                    supplierPhone = scanner.nextLine();
                    break;
                case 5:
                    System.out.println("Enter product name:");
                    productName = scanner.nextLine();
                    System.out.println("Enter unit price:");
                    unitPrice = scanner.nextDouble();
                    System.out.println("Enter stock limit:");
                    stockLimit = scanner.nextInt();
                    scanner.nextLine();
                    break;
                case 6:
                    System.out.println("Enter quantity available:");
                    quantityAvailable = scanner.nextInt();
                    System.out.println("Enter reorder level:");
                    reorderLevel = scanner.nextInt();
                    scanner.nextLine();
                    break;
                case 7:
                    System.out.println("Enter purchase date (YYYY-MM-DD):");
                    purchaseDate = LocalDate.parse(scanner.nextLine());
                    System.out.println("Enter purchased quantity:");
                    purchasedQuantity = scanner.nextInt();
                    scanner.nextLine();
                    System.out.println("Enter supplier name used for purchase:");
                    supplierNameUsed = scanner.nextLine();
                    break;
                case 8:
                    System.out.println("Enter sale date (YYYY-MM-DD):");
                    saleDate = LocalDate.parse(scanner.nextLine());
                    System.out.println("Enter sold quantity:");
                    soldQuantity = scanner.nextInt();
                    scanner.nextLine();
                    System.out.println("Enter customer name:");
                    customerName = scanner.nextLine();
                    break;
                case 9:
                    System.out.println("Enter total items:");
                    totalItems = scanner.nextInt();
                    System.out.println("Enter stock value:");
                    stockValue = scanner.nextDouble();
                    scanner.nextLine();
                    break;
                case 10:
                    System.out.println("Enter report date (YYYY-MM-DD):");
                    reportDate = LocalDate.parse(scanner.nextLine());
                    System.out.println("Enter remarks:");
                    remarks = scanner.nextLine();
                    break;
                case 11:
                    report = new StockReport(id, createdDate, updatedDate, warehouseName, location, contactNumber,
                            categoryName, categoryCode, supplierName, supplierEmail, supplierPhone,
                            productName, unitPrice, stockLimit, quantityAvailable, reorderLevel,
                            purchaseDate, purchasedQuantity, supplierNameUsed, saleDate, soldQuantity, customerName,
                            totalItems, stockValue, reportDate, remarks);
                    report.generateReport();
                    break;
                case 12:
                    exit = true;
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        }
        scanner.close();
    }
}
