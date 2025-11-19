package q2;

public class Flight extends Airline {
    private String flightNumber;
    private String departure;
    private String destination;
    private double baseFare;

    public Flight(int id, java.time.LocalDate createdDate, java.time.LocalDate updatedDate,
                  String airportName, String code, String location,
                  String airlineName, String airlineCode, String contactEmail,
                  String flightNumber, String departure, String destination, double baseFare) {
        super(id, createdDate, updatedDate, airportName, code, location, airlineName, airlineCode, contactEmail);
        this.flightNumber = flightNumber;
        this.departure = departure;
        this.destination = destination;
        this.baseFare = baseFare;
    }

    public String getFlightNumber() {
        return flightNumber;
    }

    public void setFlightNumber(String flightNumber) {
        if(flightNumber == null || flightNumber.isBlank()){
            System.out.println("Flight number cannot be empty -- 27810");
            return;
        }
        this.flightNumber = flightNumber;
    }

    public String getDeparture() {
        return departure;
    }

    public void setDeparture(String departure) {
        if(departure == null || departure.isBlank()){
            System.out.println("Departure cannot be empty -- 27810");
            return;
        }
        this.departure = departure;
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        if(destination == null || destination.isBlank()){
            System.out.println("Destination cannot be empty -- 27810");
            return;
        }
        this.destination = destination;
    }

    public double getBaseFare() {
        return baseFare;
    }

    public void setBaseFare(double baseFare) {
        if(baseFare <= 0){
            System.out.println("Base fare must be greater than 0 -- 27810");
            return;
        }
        this.baseFare = baseFare;
    }
}
