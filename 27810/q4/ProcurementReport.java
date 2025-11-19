package q4;

import java.time.LocalDate;

public final class ProcurementReport extends Invoice {
    private LocalDate reportDate;
    private String summary;

    public ProcurementReport(int id, LocalDate createdDate, LocalDate updatedDate,
                             String orgName, String address, String contactEmail,
                             String deptName, String deptCode,
                             String supplierName, String supplierTIN, String contact,
                             String productName, double unitPrice, int quantity,
                             String poNumber, LocalDate orderDate, double totalAmount,
                             LocalDate deliveryDate, String deliveredBy,
                             String inspectorName, String status, String remarks,
                             String invoiceNo, double invoiceAmount,
                             LocalDate reportDate, String summary) {
        super(id, createdDate, updatedDate, orgName, address, contactEmail, deptName, deptCode, supplierName, supplierTIN, contact, productName, unitPrice, quantity, poNumber, orderDate, totalAmount, deliveryDate, deliveredBy, inspectorName, status, remarks, invoiceNo, invoiceAmount);
        this.reportDate = reportDate;
        this.summary = summary;
    }

    public LocalDate getReportDate() {
        return reportDate;
    }

    public void setReportDate(LocalDate reportDate) {
        this.reportDate = reportDate;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public double calculateTotal() {
        return getInvoiceAmount();
    }

    public void generateProcurementReport() {
        double calculatedTotal = calculateTotal();
        System.out.println("\n========== PROCUREMENT REPORT ==========");
        System.out.println("Report Date: " + reportDate);
        System.out.println("Generated On: " + LocalDate.now());
        System.out.println("\n--- Entity Information ---");
        System.out.println("ID: " + getId());
        System.out.println("Created Date: " + getCreatedDate());
        System.out.println("Updated Date: " + getUpdatedDate());
        System.out.println("\n--- Organization Information ---");
        System.out.println("Organization Name: " + getOrgName());
        System.out.println("Address: " + getAddress());
        System.out.println("Contact Email: " + getContactEmail());
        System.out.println("\n--- Department Information ---");
        System.out.println("Department Name: " + getDeptName());
        System.out.println("Department Code: " + getDeptCode());
        System.out.println("\n--- Supplier Information ---");
        System.out.println("Supplier Name: " + getSupplierName());
        System.out.println("Supplier TIN: " + getSupplierTIN());
        System.out.println("Contact: " + getContact());
        System.out.println("\n--- Product Information ---");
        System.out.println("Product Name: " + getProductName());
        System.out.println("Unit Price: $" + String.format("%.2f", getUnitPrice()));
        System.out.println("Quantity: " + getQuantity());
        System.out.println("\n--- Purchase Order ---");
        System.out.println("PO Number: " + getPoNumber());
        System.out.println("Order Date: " + getOrderDate());
        System.out.println("Total Amount: $" + String.format("%.2f", getTotalAmount()));
        System.out.println("\n--- Delivery Information ---");
        System.out.println("Delivery Date: " + getDeliveryDate());
        System.out.println("Delivered By: " + getDeliveredBy());
        System.out.println("\n--- Inspection Details ---");
        System.out.println("Inspector Name: " + getInspectorName());
        System.out.println("Status: " + getStatus());
        System.out.println("Remarks: " + getRemarks());
        System.out.println("\n--- Invoice Information ---");
        System.out.println("Invoice No: " + getInvoiceNo());
        System.out.println("Invoice Amount: $" + String.format("%.2f", getInvoiceAmount()));
        System.out.println("\n--- Report Summary ---");
        System.out.println("Summary: " + summary);
        System.out.println("Calculated Total: $" + String.format("%.2f", calculatedTotal));
        System.out.println("========================================\n");
    }
}
