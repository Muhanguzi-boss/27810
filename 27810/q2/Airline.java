package q2;

public class Airline extends Airport {
    private String airlineName;
    private String airlineCode;
    private String contactEmail;

    public Airline(int id, java.time.LocalDate createdDate, java.time.LocalDate updatedDate,
                   String airportName, String code, String location,
                   String airlineName, String airlineCode, String contactEmail) {
        super(id, createdDate, updatedDate, airportName, code, location);
        this.airlineName = airlineName;
        this.airlineCode = airlineCode;
        this.contactEmail = contactEmail;
    }

    public String getAirlineName() {
        return airlineName;
    }

    public void setAirlineName(String airlineName) {
        this.airlineName = airlineName;
    }

    public String getAirlineCode() {
        return airlineCode;
    }

    public void setAirlineCode(String airlineCode) {
        if(airlineCode == null || airlineCode.length() < 2 || airlineCode.length() > 4){
            System.out.println("Airline code must be 2–4 letters -- 27810");
            return;
        }
        this.airlineCode = airlineCode;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public void setContactEmail(String contactEmail) {
        if(contactEmail == null || !contactEmail.contains("@")){
            System.out.println("Invalid email -- 27810");
            return;
        }
        this.contactEmail = contactEmail;
    }
}

