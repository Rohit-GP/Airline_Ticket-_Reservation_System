package com.example.trs;

import java.util.Scanner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.example.trs.Entity.Passenger;
import com.example.trs.Service.*;

@SpringBootApplication
public class TrsApplication implements CommandLineRunner {

    private final PassengerService passengerService;

    public TrsApplication(PassengerService passengerService) {
        this.passengerService = passengerService;
    }

	@Autowired
	private FlightService flightService;

	@Autowired
	private BookingService bookingService;

    public static void main(String[] args) {
        SpringApplication.run(TrsApplication.class, args);
    }

    @Override
    public void run(String... args) {

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n1. Create User");
            System.out.println("2. View Sheduled Flights");
			System.out.println("3. Book Tickets");
            System.out.println("4. Exit");

            int input = sc.nextInt();

            switch (input) {

                case 1:

					System.out.println("Enter name:");
                    String name = sc.next();

					System.out.println("Enter email:");
                    String email = sc.next();

                    System.out.println("Enter password:");
                    String password = sc.next();

					System.out.println("Enter phone no:");
                    String phno = sc.next();

					System.out.println("Enter passport no:");
                    String passno = sc.next();

                    Passenger u = new Passenger();
                    u.setPassword(password);
                    u.setEmail(email);
					u.setName(name);
					u.setPhoneNumber(phno);
					u.setPassportNumber(passno);

                    passengerService.registerPassenger(u);

                    System.out.println("User created successfully!");

                    break;

				case 2: 

					System.out.println("Flights:");
					flightService.getAllFlights().forEach(flights -> System.out.println(flights.getFlightNumber() + " - " + flights.getSource() + " to " + flights.getDestination()));
					break;

                case 3:

					System.out.println("Enter Passenger Id:");
                    Long pId = sc.nextLong();

					System.out.println("Enter Flight Id:");
                    Long fId = sc.nextLong();

					System.out.println("Enter Seat Id:");
                    Long sId = sc.nextLong();

					System.out.println("Enter price to be paid:");
                    double pri = sc.nextDouble();

					bookingService.createBooking(pId, fId, sId, pri);

                    System.out.println("Flight booked successfully!");
                    break;

                case 4:

                    System.out.println("Exiting...");
                    sc.close();
                    System.exit(0);

                default:

                    System.out.println("Invalid option. Please try again.");
            }
        }
    }
}