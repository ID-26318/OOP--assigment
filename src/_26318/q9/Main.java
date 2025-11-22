package _26318.q9;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        try {
            System.out.print("Enter Entity ID (>0): ");
            int id = Integer.parseInt(s.nextLine());

            System.out.print("Enter Created Date: ");
            String createdDate = s.nextLine();

            System.out.print("Enter Updated Date: ");
            String updatedDate = s.nextLine();

            System.out.print("Enter Airline Name: ");
            String airlineName = s.nextLine();

            System.out.print("Enter Airline Address: ");
            String airlineAddress = s.nextLine();

            System.out.print("Enter Airline Contact Email: ");
            String contactEmail = s.nextLine();

            System.out.print("Enter Flight Number: ");
            String flightNumber = s.nextLine();

            System.out.print("Enter Destination: ");
            String destination = s.nextLine();

            System.out.print("Enter Departure Time: ");
            String departureTime = s.nextLine();

            System.out.print("Enter Passenger Name: ");
            String passengerName = s.nextLine();

            System.out.print("Enter Passport Number: ");
            String passportNumber = s.nextLine();

            System.out.print("Enter Nationality: ");
            String nationality = s.nextLine();

            System.out.print("Enter Seat Number: ");
            String seatNumber = s.nextLine();

            System.out.print("Enter Seat Type (Economy/Business): ");
            String seatType = s.nextLine();

            System.out.print("Enter Ticket Number: ");
            String ticketNumber = s.nextLine();

            System.out.print("Enter Ticket Price (>0): ");
            double price = Double.parseDouble(s.nextLine());

            System.out.print("Enter Baggage Weight (>=0): ");
            double baggageWeight = Double.parseDouble(s.nextLine());

            System.out.print("Enter Baggage Fee (>=0): ");
            double baggageFee = Double.parseDouble(s.nextLine());

            System.out.print("Enter Payment Date: ");
            String paymentDate = s.nextLine();

            System.out.print("Enter Payment Mode: ");
            String paymentMode = s.nextLine();

            TicketRecord record = new TicketRecord(
                    id, createdDate, updatedDate,
                    airlineName, airlineAddress, contactEmail,
                    flightNumber, destination, departureTime,
                    passengerName, passportNumber, nationality,
                    seatNumber, seatType,
                    ticketNumber, price,
                    baggageWeight, baggageFee,
                    paymentDate, paymentMode
            );

            record.generateInvoice();

            System.out.println("\n--- Ticket Record 26318 ---");
            System.out.println("ID: " + record.getId());
            System.out.println("Created Date: " + record.getCreatedDate());
            System.out.println("Updated Date: " + record.getUpdatedDate());
            System.out.println("Airline Name: " + record.getAirlineName());
            System.out.println("Airline Address: " + record.getAddress());
            System.out.println("Airline Contact Email: " + record.getContactEmail());
            System.out.println("Flight Number: " + record.getFlightNumber());
            System.out.println("Destination: " + record.getDestination());
            System.out.println("Departure Time: " + record.getDepartureTime());
            System.out.println("Passenger Name: " + record.getPassengerName());
            System.out.println("Passport Number: " + record.getPassportNumber());
            System.out.println("Nationality: " + record.getNationality());
            System.out.println("Seat Number: " + record.getSeatNumber());
            System.out.println("Seat Type: " + record.getSeatType());
            System.out.println("Ticket Number: " + record.getTicketNumber());
            System.out.println("Ticket Price: " + record.getPrice());
            System.out.println("Baggage Weight: " + record.getBaggageWeight());
            System.out.println("Baggage Fee: " + record.getBaggageFee());
            System.out.println("Payment Date: " + record.getPaymentDate());
            System.out.println("Payment Mode: " + record.getPaymentMode());
            System.out.println("Total Fare: " + record.getTotalFare() + " 26318");

        } catch (AirlineException e) {
            System.out.println("Validation Error: " + e.getMessage() + " 26318");
        } catch (NumberFormatException e) {
            System.out.println("Invalid number format. 26318");
        } finally {
            s.close();
        }
    }
}
