import java.time.LocalDate;

public class WareHouse extends Entity {
    private String warehouseName;
    private String location;
    private String contactNumber;

    public WareHouse(int id, LocalDate createdDate, LocalDate updatedDate,
                     String warehouseName, String location, String contactNumber) {
        super(id, createdDate, updatedDate);
        this.warehouseName = warehouseName;
        this.location = location;
        this.contactNumber = contactNumber;
    }

    public String getWarehouseName() {
        return warehouseName;
    }

    public void setWarehouseName(String warehouseName) {
        this.warehouseName = warehouseName;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    public void setContactNumber(String contactNumber) {
        if (contactNumber == null || contactNumber.length() != 10) {
            System.out.println("Phone number must be exactly 10 digits -- 27810");
            return;
        }
        this.contactNumber = contactNumber;
    }
}
