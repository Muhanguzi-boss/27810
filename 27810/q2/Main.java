package q2;

import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int id = 0;
        LocalDate createdDate = null;
        LocalDate updatedDate = null;
        String airportName = null;
        String code = null;
        String location = null;
        String airlineName = null;
        String airlineCode = null;
        String contactEmail = null;
        String flightNumber = null;
        String departure = null;
        String destination = null;
        double baseFare = 0;
        String pilotName = null;
        String licenseNumber = null;
        int experienceYears = 0;
        String crewName = null;
        String role = null;
        String shift = null;
        String passengerName = null;
        int age = 0;
        String gender = null;
        String contact = null;
        LocalDate bookingDate = null;
        String seatNumber = null;
        String travelClass = null;
        LocalDate paymentDate = null;
        String paymentMethod = null;
        double amountPaid = 0;
        String ticketNumber = null;
        LocalDate issueDate = null;
        Ticket ticket = null;
        boolean exit = false;

        while (!exit) {
            System.out.println("1. Enter Entity Info");
            System.out.println("2. Enter Airport Info");
            System.out.println("3. Enter Airline Info");
            System.out.println("4. Enter Flight Info");
            System.out.println("5. Enter Pilot Info");
            System.out.println("6. Enter Cabin Crew Info");
            System.out.println("7. Enter Passenger Info");
            System.out.println("8. Enter Booking Info");
            System.out.println("9. Enter Payment Info");
            System.out.println("10. Enter Ticket Info");
            System.out.println("11. Generate Ticket");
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
                    System.out.println("Enter airport name:");
                    airportName = scanner.nextLine();
                    System.out.println("Enter airport code:");
                    code = scanner.nextLine();
                    System.out.println("Enter location:");
                    location = scanner.nextLine();
                    break;
                case 3:
                    System.out.println("Enter airline name:");
                    airlineName = scanner.nextLine();
                    System.out.println("Enter airline code:");
                    airlineCode = scanner.nextLine();
                    System.out.println("Enter contact email:");
                    contactEmail = scanner.nextLine();
                    break;
                case 4:
                    System.out.println("Enter flight number:");
                    flightNumber = scanner.nextLine();
                    System.out.println("Enter departure:");
                    departure = scanner.nextLine();
                    System.out.println("Enter destination:");
                    destination = scanner.nextLine();
                    System.out.println("Enter base fare:");
                    baseFare = scanner.nextDouble();
                    scanner.nextLine();
                    break;
                case 5:
                    System.out.println("Enter pilot name:");
                    pilotName = scanner.nextLine();
                    System.out.println("Enter license number:");
                    licenseNumber = scanner.nextLine();
                    System.out.println("Enter experience years:");
                    experienceYears = scanner.nextInt();
                    scanner.nextLine();
                    break;
                case 6:
                    System.out.println("Enter crew name:");
                    crewName = scanner.nextLine();
                    System.out.println("Enter role:");
                    role = scanner.nextLine();
                    System.out.println("Enter shift (Day/Night):");
                    shift = scanner.nextLine();
                    break;
                case 7:
                    System.out.println("Enter passenger name:");
                    passengerName = scanner.nextLine();
                    System.out.println("Enter age:");
                    age = scanner.nextInt();
                    scanner.nextLine();
                    System.out.println("Enter gender:");
                    gender = scanner.nextLine();
                    System.out.println("Enter contact:");
                    contact = scanner.nextLine();
                    break;
                case 8:
                    System.out.println("Enter booking date (YYYY-MM-DD):");
                    bookingDate = LocalDate.parse(scanner.nextLine());
                    System.out.println("Enter seat number:");
                    seatNumber = scanner.nextLine();
                    System.out.println("Enter travel class (Economy/Business/First):");
                    travelClass = scanner.nextLine();
                    break;
                case 9:
                    System.out.println("Enter payment date (YYYY-MM-DD):");
                    paymentDate = LocalDate.parse(scanner.nextLine());
                    System.out.println("Enter payment method:");
                    paymentMethod = scanner.nextLine();
                    System.out.println("Enter amount paid:");
                    amountPaid = scanner.nextDouble();
                    scanner.nextLine();
                    break;
                case 10:
                    System.out.println("Enter ticket number:");
                    ticketNumber = scanner.nextLine();
                    System.out.println("Enter issue date (YYYY-MM-DD):");
                    issueDate = LocalDate.parse(scanner.nextLine());
                    break;
                case 11:
                    ticket = new Ticket(id, createdDate, updatedDate, airportName, code, location, airlineName, airlineCode, contactEmail,
                            flightNumber, departure, destination, baseFare, pilotName, licenseNumber, experienceYears,
                            crewName, role, shift, passengerName, age, gender, contact, bookingDate, seatNumber, travelClass,
                            paymentDate, paymentMethod, amountPaid, ticketNumber, issueDate);
                    ticket.generateTicket();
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

