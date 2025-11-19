package q2;

import java.time.LocalDate;

public final class Ticket extends Payment {
    private String ticketNumber;
    private LocalDate issueDate;

    public Ticket(int id, LocalDate createdDate, LocalDate updatedDate,
                  String airportName, String code, String location,
                  String airlineName, String airlineCode, String contactEmail,
                  String flightNumber, String departure, String destination, double baseFare,
                  String pilotName, String licenseNumber, int experienceYears,
                  String crewName, String role, String shift,
                  String passengerName, int age, String gender, String contact,
                  LocalDate bookingDate, String seatNumber, String travelClass,
                  LocalDate paymentDate, String paymentMethod, double amountPaid,
                  String ticketNumber, LocalDate issueDate) {
        super(id, createdDate, updatedDate, airportName, code, location, airlineName, airlineCode, contactEmail,
                flightNumber, departure, destination, baseFare, pilotName, licenseNumber, experienceYears,
                crewName, role, shift, passengerName, age, gender, contact,
                bookingDate, seatNumber, travelClass, paymentDate, paymentMethod, amountPaid);
        this.ticketNumber = ticketNumber;
        this.issueDate = issueDate;
    }

    public String getTicketNumber() {
        return ticketNumber;
    }

    public void setTicketNumber(String ticketNumber) {
        this.ticketNumber = ticketNumber;
    }

    public LocalDate getIssueDate() {
        return issueDate;
    }

    public void setIssueDate(LocalDate issueDate) {
        if(issueDate == null){
            System.out.println("Issue date cannot be null -- 27810");
            return;
        }
        this.issueDate = issueDate;
    }

    public double calculateFare() {
        double tax = getBaseFare() * 0.1;
        double discount = 0;
        if(getTravelClass().equals("Business")) discount = 50;
        if(getTravelClass().equals("First")) discount = 100;
        return getBaseFare() + tax - discount;
    }

    public void generateTicket() {
        System.out.println("Ticket Number: " + ticketNumber + " -- 27810");
        System.out.println("Passenger: " + getPassengerName() + " -- 27810");
        System.out.println("Flight: " + getFlightNumber() + " -- 27810");
        System.out.println("Seat: " + getSeatNumber() + " -- 27810");
        System.out.println("Class: " + getTravelClass() + " -- 27810");
        System.out.println("Fare: " + calculateFare() + " -- 27810");
        System.out.println("Issue Date: " + issueDate + " -- 27810");
    }
}

