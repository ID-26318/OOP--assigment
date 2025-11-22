package _26318.q4;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.print("Enter Hotel ID: ");
            String hotelId = scanner.nextLine();

            System.out.print("Enter Hotel Name: ");
            String hotelName = scanner.nextLine();

            System.out.print("Enter Hotel Phone (10 digits): ");
            String hotelPhone = scanner.nextLine();

            System.out.print("Enter Hotel Email: ");
            String hotelEmail = scanner.nextLine();

            System.out.print("Enter Room Type Name: ");
            String roomTypeName = scanner.nextLine();

            System.out.print("Enter Max Guests For This Room Type: ");
            int maxGuests = Integer.parseInt(scanner.nextLine());

            System.out.print("Enter Room Number: ");
            String roomNumber = scanner.nextLine();

            System.out.print("Enter Price Per Night: ");
            double pricePerNight = Double.parseDouble(scanner.nextLine());

            System.out.print("Enter Guest Name: ");
            String guestName = scanner.nextLine();

            System.out.print("Enter Guest Phone (10 digits): ");
            String guestPhone = scanner.nextLine();

            System.out.print("Enter Number Of Nights: ");
            int nights = Integer.parseInt(scanner.nextLine());

            System.out.print("Enter Number Of Guests: ");
            int guests = Integer.parseInt(scanner.nextLine());

            System.out.print("Enter Advance Payment: ");
            double advance = Double.parseDouble(scanner.nextLine());

            ReservationRecord record = new ReservationRecord(
                    hotelId, hotelName, hotelPhone, hotelEmail,
                    roomTypeName, maxGuests,
                    roomNumber, pricePerNight,
                    guestName, guestPhone,
                    nights, guests,
                    advance
            );

            record.calculateBill();

            System.out.println("\n--- Hotel Reservation Summary 26318 ---");
            System.out.println("Hotel: " + record.getName());
            System.out.println("Hotel Phone: " + record.getPhone());
            System.out.println("Hotel Email: " + record.getEmail());
            System.out.println("Room Type: " + record.getRoomTypeName());
            System.out.println("Max Guests: " + record.getMaxGuests());
            System.out.println("Room Number: " + record.getRoomNumber());
            System.out.println("Guest: " + record.getGuestName());
            System.out.println("Guest Phone: " + record.getGuestPhone());
            System.out.println("Nights: " + record.getNumberOfNights());
            System.out.println("Guests: " + record.getNumberOfGuests());
            System.out.println("Price Per Night: " + record.getPricePerNight());
            System.out.println("Advance Payment: " + record.getAdvancePayment());
            System.out.println("Total Amount: " + record.getTotalAmount());
            System.out.println("Remaining Amount: " + record.getRemainingAmount() + " 26318");

        } catch (HotelReservationException e) {
            System.out.println("Validation Error: " + e.getMessage() + " 26318");
        } catch (NumberFormatException e) {
            System.out.println("Invalid number format. 26318");
        } finally {
            scanner.close();
        }
    }
}
