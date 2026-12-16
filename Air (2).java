import java.util.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

class Flight {
    String flightID;
    String origin;
    String destination;
    double ticketPrice;
    int availableSeats;

    public Flight(String flightID, String origin, String destination, double ticketPrice, int availableSeats) {
        this.flightID = flightID;
        this.origin = origin;
        this.destination = destination;
        this.ticketPrice = ticketPrice;
        this.availableSeats = availableSeats;
    }


    public String toString() {
        return "FlightID: " + flightID +
                ", Origin: " + origin +
                ", Destination: " + destination +
                ", Ticket Price: $" + ticketPrice +
                ", Seats Available: " + availableSeats;
    }
}

class Passenger {
    String passengerID;
    String name;
    String passportNumber;

    public Passenger(String passengerID, String name, String passportNumber) {
        this.passengerID = passengerID;
        this.name = name;
        this.passportNumber = passportNumber;
    }

 
    public String toString() {
        return "PassengerID: " + passengerID + ", Name: " + name + ", Passport No: " + passportNumber;
    }
}

class Booking implements Comparable<Booking> {
    String bookingID;
    String flightID;
    String passengerID;
    String source;      
    String destination; 
    String date;
    int priority;
    double fare;        

    public Booking(String bookingID, String flightID, String passengerID, String source, String destination, String date, int priority, double fare) {
        this.bookingID = bookingID;
        this.flightID = flightID;
        this.passengerID = passengerID;
        this.source = source;
        this.destination = destination;
        this.date = date;
        this.priority = priority;
        this.fare = fare;
    }

  
    public int compareTo(Booking other) {
        return Integer.compare(other.priority, this.priority);
    }

    public String toString() {
        return "BookingID: " + bookingID +
                ", FlightID: " + flightID +
                ", PassengerID: " + passengerID +
                ", Source: " + source +
                ", Destination: " + destination +
                ", Date: " + date +
                ", Priority: " + priority +
                ", Fare: Rs." + fare;
    }
}

public class Air {
    static ArrayList<Flight> flights = new ArrayList<>();
    static ArrayList<Passenger> passengers = new ArrayList<>();
    static PriorityQueue<Booking> bookings = new PriorityQueue<>();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        

        while (true) {
            System.out.println("\n--- Airline Reservation System ---");
            System.out.println("1. Add Flight");
            System.out.println("2. Add Passenger");
            System.out.println("3. Add Booking");
            System.out.println("4. Process Booking");
            System.out.println("5. Update Flight");
            System.out.println("6. Update Passenger");
            System.out.println("7. Update Booking");
            System.out.println("8. Delete Flight");
            System.out.println("9. Delete Passenger");
            System.out.println("10. Display Flights");
            System.out.println("11. Display Passengers");
            System.out.println("12. Display Flightwise Bookings");
            System.out.println("0. Exit");
            System.out.print("Choose an option: ");
            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1: addFlight(sc); break;
                case 2: addPassenger(sc); break;
                case 3: addBooking(sc); break;
                case 4: processBooking(); break;
                case 5: updateFlight(sc); break;
                case 6: updatePassenger(sc); break;
                case 7: updateBooking(sc); break;
                case 8: deleteFlight(sc); break;
                case 9: deletePassenger(sc); break;
                case 10: displayFlights(); break;
                case 11: displayPassengers(); break;
                case 12: displayFlightwiseBookings(); break;
                case 0: System.out.println("Goodbye!"); return;
                default: System.out.println("Invalid option.");
            }
        }
    }

    
    static String generateBookingId() {
        String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
        StringBuilder sb = new StringBuilder(5);
        Random rand = new Random();
        for (int i = 0; i < 5; i++) {
            sb.append(chars.charAt(rand.nextInt(chars.length())));
        }
        return sb.toString();
    }

    static boolean isValidPassportNumber(String passport) {
        return passport != null && passport.matches("^[A-Z0-9]{8,9}$");
    }

    static void addFlight(Scanner sc) {
        System.out.print("Enter Flight ID: ");
        String id = sc.nextLine();
        System.out.print("Enter Origin: ");
        String origin = sc.nextLine();
        System.out.print("Enter Destination: ");
        String dest = sc.nextLine();
        System.out.print("Enter Ticket Price: ");
        double price = Double.parseDouble(sc.nextLine());
        System.out.print("Enter Number of Seats Available: ");
        int seats = Integer.parseInt(sc.nextLine());
        flights.add(new Flight(id, origin, dest, price, seats));
        System.out.println("Flight added.");
    }

    static void addPassenger(Scanner sc) {
        System.out.print("Enter Passenger ID: ");
        String id = sc.nextLine();
        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        String passport;
        while (true) {
            System.out.print("Enter Passport Number: ");
            passport = sc.nextLine().toUpperCase();
            if (!isValidPassportNumber(passport)) {
                System.out.println("Warning: Invalid passport number! It must be 8 or 9 alphanumeric characters (A-Z, 0-9).");
            } else {
                break;
            }
        }
        passengers.add(new Passenger(id, name, passport));
        System.out.println("Passenger added.");
    }

   /* static void addBooking(Scanner sc) {
        if (flights.isEmpty()) {
            System.out.println("No flights available. Cannot add booking.");
            return;
        }
        if (passengers.isEmpty()) {
            System.out.println("No passengers available. Cannot add booking.");
            return;
        }
        String bookingID = generateBookingId();
        System.out.println("Generated Booking ID: " + bookingID);
        System.out.print("Enter Flight ID: ");
        String fid = sc.nextLine();
        Flight flight = findFlight(fid);
        if (flight == null) {
            System.out.println("Flight not found.");
            return;
        }
        if (flight.availableSeats < 1) {
            System.out.println("No seats available on this flight.");
            return;
        }
        System.out.print("Enter Passenger ID: ");
        String pid = sc.nextLine();
        Passenger passenger = findPassenger(pid);
        if (passenger == null) {
            System.out.println("Passenger not found.");
            return;
        }

       
        System.out.print("Enter Source: ");
        String source = sc.nextLine();
        System.out.print("Enter Destination: ");
        String dest = sc.nextLine();

      
        String date;
        while (true) {
            System.out.print("Enter Date (YYYY-MM-DD): ");
            date = sc.nextLine();
            if (!isValidFutureDate(date)) {
                System.out.println("Invalid date! Please enter a correct date in the format YYYY-MM-DD and not in the past.");
            } else {
                break;
            }
        }

        System.out.print("Enter Priority (VIP=5, Regular=1): ");
        int prio = Integer.parseInt(sc.nextLine());
        double fare = flight.ticketPrice; 

        bookings.add(new Booking(bookingID, fid, pid, source, dest, date, prio, fare));
        flight.availableSeats--;

    
        System.out.println("=== Ticket Details ===");
        System.out.println("Flight ID: " + fid);
        System.out.println("Passenger Name: " + passenger.name);
        System.out.println("Source: " + source);
        System.out.println("Destination: " + dest);
        System.out.println("Date: " + date);
        System.out.println("Ticket Fare: Rs." + fare);
        System.out.println("======================");
        System.out.println("Booking added.");
    }
*/
  
    static boolean isValidFutureDate(String dateStr) {
        try {
            LocalDate date = LocalDate.parse(dateStr, DateTimeFormatter.ISO_LOCAL_DATE);
            LocalDate today = LocalDate.now();
            return !date.isBefore(today);
        } catch (DateTimeParseException e) {
            return false;
        }
    }

    static void processBooking() {
        if (bookings.isEmpty()) {
            System.out.println("No bookings available to process.");
            return;
        }
        Booking b = bookings.poll();
        System.out.println("Processing booking: " + b);
    }

static void addBooking(Scanner sc) {

    if (flights.isEmpty()) {

        System.out.println("No flights available. Cannot add booking.");

        return;

    }

    if (passengers.isEmpty()) {

        System.out.println("No passengers available. Cannot add booking.");

        return;

    }

    String bookingID = generateBookingId();

    System.out.println("Generated Booking ID: " + bookingID);

    System.out.print("Enter Flight ID: ");

    String fid = sc.nextLine();

    Flight flight = findFlight(fid);

    if (flight == null) {

        System.out.println("Flight not found.");
        // show all flights to help user
        displayFlights();

        return;

    }

    if (flight.availableSeats < 1) {

        System.out.println("No seats available on this flight.");

        return;

    }

    System.out.print("Enter Passenger ID: ");

    String pid = sc.nextLine();

    Passenger passenger = findPassenger(pid);

    if (passenger == null) {

        System.out.println("Passenger not found.");

        return;

    }

    // ========= CHANGED PART: enforce matching source/destination =========
    String source;
    String dest;
    while (true) {

        System.out.print("Enter Source: ");

        source = sc.nextLine();

        System.out.print("Enter Destination: ");

        dest = sc.nextLine();

        if (source.equalsIgnoreCase(flight.origin) &&
            dest.equalsIgnoreCase(flight.destination)) {
            // valid, break loop
            break;
        } else {
            System.out.println("Source and Destination do not match the selected flight.");
            System.out.println("Flight details:");
            System.out.println("  FlightID: " + flight.flightID +
                               ", Origin: " + flight.origin +
                               ", Destination: " + flight.destination);
            System.out.println("Please re‑enter source and destination correctly.");
        }
    }
    // =====================================================================

    String date;

    while (true) {

        System.out.print("Enter Date (YYYY-MM-DD): ");

        date = sc.nextLine();

        if (!isValidFutureDate(date)) {

            System.out.println("Invalid date! Please enter a correct date in the format YYYY-MM-DD and not in the past.");

        } else {

            break;

        }

    }

    System.out.print("Enter Priority (VIP=5, Regular=1): ");

    int prio = Integer.parseInt(sc.nextLine());

    double fare = flight.ticketPrice; 

    bookings.add(new Booking(bookingID, fid, pid, source, dest, date, prio, fare));

    flight.availableSeats--;

    System.out.println("=== Ticket Details ===");

    System.out.println("Flight ID: " + fid);

    System.out.println("Passenger Name: " + passenger.name);

    System.out.println("Source: " + source);

    System.out.println("Destination: " + dest);

    System.out.println("Date: " + date);

    System.out.println("Ticket Fare: Rs." + fare);

    System.out.println("======================");

    System.out.println("Booking added.");

}
    static void updateFlight(Scanner sc) {
        if (flights.isEmpty()) {
            System.out.println("No flights available.");
            return;
        }
        System.out.print("Enter Flight ID to update: ");
        String id = sc.nextLine();
        Flight f = findFlight(id);
        if (f == null) {
            System.out.println("Flight not found.");
            return;
        }
        System.out.println("1. Update Destination");
        System.out.println("2. Update Ticket Price");
        System.out.println("3. Update Origin");
        System.out.println("4. Update Number of Seats Available");
        int ch = Integer.parseInt(sc.nextLine());
        switch (ch) {
            case 1:
                System.out.print("Enter new destination: ");
                f.destination = sc.nextLine();
                break;
            case 2:
                System.out.print("Enter new ticket price: ");
                f.ticketPrice = Double.parseDouble(sc.nextLine());
                break;
            case 3:
                System.out.print("Enter new origin: ");
                f.origin = sc.nextLine();
                break;
            case 4:
                System.out.print("Enter new number of seats available: ");
                f.availableSeats = Integer.parseInt(sc.nextLine());
                break;
            default:
                System.out.println("Invalid option.");
        }
        System.out.println("Flight updated.");
    }

    static void updatePassenger(Scanner sc) {
        if (passengers.isEmpty()) {
            System.out.println("No passengers available.");
            return;
        }
        System.out.print("Enter Passenger ID to update: ");
        String id = sc.nextLine();
        Passenger p = findPassenger(id);
        if (p == null) {
            System.out.println("Passenger not found.");
            return;
        }
        System.out.println("1. Update Name");
        System.out.println("2. Update Passport Number");
        int ch = Integer.parseInt(sc.nextLine());
        if (ch == 1) {
            System.out.print("Enter new name: ");
            p.name = sc.nextLine();
        } else if (ch == 2) {
            String passport;
            while (true) {
                System.out.print("Enter new passport number: ");
                passport = sc.nextLine().toUpperCase();
                if (!isValidPassportNumber(passport)) {
                    System.out.println("Warning: Invalid passport number! It must be 8 or 9 alphanumeric characters (A-Z, 0-9).");
                } else {
                    p.passportNumber = passport;
                    break;
                }
            }
        }
        System.out.println("Passenger updated.");
    }

    static void updateBooking(Scanner sc) {
        if (bookings.isEmpty()) {
            System.out.println("No bookings available.");
            return;
        }
        System.out.print("Enter Booking ID to update: ");
        String id = sc.nextLine();
        Booking found = null;
        ArrayList<Booking> temp = new ArrayList<>();
        while (!bookings.isEmpty()) {
            Booking b = bookings.poll();
            if (b.bookingID.equals(id)) {
                found = b;
                break;
            } else temp.add(b);
        }
        bookings.addAll(temp);
        if (found == null) {
            System.out.println("Booking not found.");
            return;
        }
        System.out.println("1. Update Date");
        System.out.println("2. Update Priority");
        int ch = Integer.parseInt(sc.nextLine());
        if (ch == 1) {
            String newDate;
            while (true) {
                System.out.print("Enter new date (YYYY-MM-DD): ");
                newDate = sc.nextLine();
                if (!isValidFutureDate(newDate)) {
                    System.out.println("Invalid date! Please enter a correct date in the format YYYY-MM-DD and not in the past.");
                } else {
                    found.date = newDate;
                    break;
                }
            }
        } else if (ch == 2) {
            System.out.print("Enter new priority: ");
            found.priority = Integer.parseInt(sc.nextLine());
        }
        bookings.add(found);
        System.out.println("Booking updated.");
    }

    static void deleteFlight(Scanner sc) {
        if (flights.isEmpty()) {
            System.out.println("No flights available.");
            return;
        }
        System.out.print("Enter Flight ID to delete: ");
        String id = sc.nextLine();
        Iterator<Flight> it = flights.iterator();
        while (it.hasNext()) {
            if (it.next().flightID.equals(id)) {
                it.remove();
                System.out.println("Flight deleted.");
                return;
            }
        }
        System.out.println("Flight not found.");
    }

    static void deletePassenger(Scanner sc) {
        if (passengers.isEmpty()) {
            System.out.println("No passengers available.");
            return;
        }
        System.out.print("Enter Passenger ID to delete: ");
        String id = sc.nextLine();
        Iterator<Passenger> it = passengers.iterator();
        while (it.hasNext()) {
            if (it.next().passengerID.equals(id)) {
                it.remove();
                System.out.println("Passenger deleted.");
                return;
            }
        }
        System.out.println("Passenger not found.");
    }

    static void displayFlights() {
        System.out.println("--- Flights ---");
        if (flights.isEmpty()) {
            System.out.println("No flights available.");
            return;
        }
        for (Flight f : flights) System.out.println(f);
    }

    static void displayPassengers() {
        System.out.println("--- Passengers ---");
        if (passengers.isEmpty()) {
            System.out.println("No passengers available.");
            return;
        }
        for (Passenger p : passengers) System.out.println(p);
    }

   
    static void displayFlightwiseBookings() {
        System.out.println("--- Flightwise Bookings ---");
        if (flights.isEmpty()) {
            System.out.println("No flights available.");
            return;
        }
        if (bookings.isEmpty()) {
            System.out.println("No bookings available.");
            return;
        }
        Map<String, List<Booking>> flightBookings = new HashMap<>();
        PriorityQueue<Booking> copy = new PriorityQueue<>(bookings);
        while (!copy.isEmpty()) {
            Booking b = copy.poll();
            flightBookings.computeIfAbsent(b.flightID, k -> new ArrayList<>()).add(b);
        }
		

        for (Flight f : flights) {
            System.out.println("\nFlight: " + f.flightID + " (" + f.origin + " -> " + f.destination + ")");
            List<Booking> bList = flightBookings.get(f.flightID);
            if (bList == null || bList.isEmpty()) {
                System.out.println("  No bookings for this flight.");
                continue;
            }
            for (Booking b : bList) {
                Passenger passenger = findPassenger(b.passengerID);
                String passengerName = (passenger != null) ? passenger.name : "Unknown";
                System.out.println("  Ticket: " +
                    "BookingID: " + b.bookingID +
                    ", Passenger: " + passengerName +
                    ", Source: " + b.source +
                    ", Destination: " + b.destination +
                    ", Date: " + b.date +
                    ", Fare: Rs" + b.fare);
            }
        }
    }

    static void displayBookings() {
        System.out.println("--- All Bookings in Priority Order ---");
        if (bookings.isEmpty()) {
            System.out.println("No bookings available.");
            return;
        }
        PriorityQueue<Booking> copy = new PriorityQueue<>(bookings);
        while (!copy.isEmpty()) System.out.println(copy.poll());
    }

    static Flight findFlight(String id) {
        for (Flight f : flights)
            if (f.flightID.equals(id)) return f;
        return null;
    }

    static Passenger findPassenger(String id) {
        for (Passenger p : passengers)
            if (p.passengerID.equals(id)) return p;
        return null;
    }
}