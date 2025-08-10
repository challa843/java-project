import java.io.*;
import java.time.LocalDate;
import java.util.*;

public class RailwayReservationSystem {

    static class User {
        private String username;
        private String password;
        public User(String username, String password) {
            this.username = username;
            this.password = password;
        }
        public String getUsername() { return username; }
        public String getPassword() { return password; }
    }

    static class UserManager {
        private static final String FILE_NAME = "users.txt";
        public static Map<String, User> loadUsers() {
            Map<String, User> users = new HashMap<>();
            try (Scanner fileScanner = new Scanner(new File(FILE_NAME))) {
                while (fileScanner.hasNextLine()) {
                    String line = fileScanner.nextLine();
                    String[] parts = line.split(",");
                    if (parts.length == 2) {
                        users.put(parts[0], new User(parts[0], parts[1]));
                    }
                }
            } catch (FileNotFoundException e) {}
            return users;
        }

        public static void saveUser(User user) {
            try (FileWriter writer = new FileWriter(FILE_NAME, true)) {
                writer.write(user.getUsername() + "," + user.getPassword() + "\n");
            } catch (IOException e) {
                System.out.println("Error saving user: " + e.getMessage());
            }
        }
    }

    static class Passenger {
        private int id;
        private String name;
        private int age;
        private String gender;
        public Passenger(int id, String name, int age, String gender) {
            this.id = id; this.name = name; this.age = age; this.gender = gender;
        }
        public int getId() { return id; }
        public String getName() { return name; }
        public int getAge() { return age; }
        public String getGender() { return gender; }
    }

    static class Train {
        private int trainNumber;
        private String trainName;
        private String source;
        private String destination;
        private int availableSeats;
        private int totalSeats;
        private double fare;

        public Train(int trainNumber, String trainName, String source, String destination, int availableSeats, double fare) {
            this.trainNumber = trainNumber;
            this.trainName = trainName;
            this.source = source;
            this.destination = destination;
            this.availableSeats = availableSeats;
            this.totalSeats = availableSeats;
            this.fare = fare;
        }

        public int getTrainNumber() { return trainNumber; }
        public String getTrainName() { return trainName; }
        public String getSource() { return source; }
        public String getDestination() { return destination; }
        public int getAvailableSeats() { return availableSeats; }
        public double getFare() { return fare; }
        public int getBookedSeats() { return totalSeats - availableSeats; }

        public boolean bookSeat() {
            if (availableSeats > 0) {
                availableSeats--;
                return true;
            }
            return false;
        }

        public void cancelSeat() {
            if (availableSeats < totalSeats) {
                availableSeats++;
            }
        }
    }

    static class Reservation {
        private int pnrNumber;
        private Passenger passenger;
        private Train train;
        private LocalDate dateOfJourney;
        private boolean isConfirmed;
        public Reservation(int pnrNumber, Passenger passenger, Train train, LocalDate dateOfJourney) {
            this.pnrNumber = pnrNumber;
            this.passenger = passenger;
            this.train = train;
            this.dateOfJourney = dateOfJourney;
            this.isConfirmed = true;
        }
        public int getPnrNumber() { return pnrNumber; }
        public Passenger getPassenger() { return passenger; }
        public Train getTrain() { return train; }
        public LocalDate getDateOfJourney() { return dateOfJourney; }
        public boolean isConfirmed() { return isConfirmed; }
        public void cancel() { this.isConfirmed = false; train.cancelSeat(); }
    }

    static class ReservationManager {
        private static final String FILE_NAME = "reservations.txt";

        public static void saveReservation(Reservation r) {
            try (FileWriter writer = new FileWriter(FILE_NAME, true)) {
                writer.write(r.getPnrNumber() + "," + r.getPassenger().getName() + "," + r.getPassenger().getAge() + "," +
                             r.getPassenger().getGender() + "," + r.getTrain().getTrainNumber() + "," +
                             r.getDateOfJourney() + "," + (r.isConfirmed() ? "CONFIRMED" : "CANCELLED") + "\n");
            } catch (IOException e) {
                System.out.println("Error saving reservation: " + e.getMessage());
            }
        }
    }

    static class Payment {
        private int paymentId;
        private double amount;
        private String paymentMode;
        private boolean isSuccess;
        public Payment(int paymentId, double amount, String paymentMode, boolean isSuccess) {
            this.paymentId = paymentId;
            this.amount = amount;
            this.paymentMode = paymentMode;
            this.isSuccess = isSuccess;
        }
        public int getPaymentId() { return paymentId; }
        public double getAmount() { return amount; }
        public String getPaymentMode() { return paymentMode; }
        public boolean isSuccess() { return isSuccess; }
    }

    public static void displayCustomerCareInfo() {
        System.out.println("\n=== Customer Care Service ===");
        System.out.println("For any assistance, please contact our 24x7 Customer Care:");
        System.out.println("Phone   : 1800-123-4567");
        System.out.println("Email   : support@railwayhelpdesk.com");
        System.out.println("Website : www.railwayhelpdesk.com\n");
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Map<String, User> users = UserManager.loadUsers();

        System.out.println("=== Welcome to Railway Reservation System ===");

        User currentUser = null;

        while (currentUser == null) {
            System.out.println("1. Login");
            System.out.println("2. Sign Up");
            System.out.print("Choose an option: ");
            int option = scanner.nextInt();
            scanner.nextLine();

            if (option == 1) {
                System.out.print("Enter username: ");
                String username = scanner.nextLine();
                System.out.print("Enter password: ");
                String password = scanner.nextLine();
                User user = users.get(username);
                if (user != null && user.getPassword().equals(password)) {
                    currentUser = user;
                    System.out.println("Login successful. Welcome, " + currentUser.getUsername() + "!");
                    displayCustomerCareInfo();
                } else {
                    System.out.println("Invalid credentials.");
                }
            } else if (option == 2) {
                System.out.print("Choose a username: ");
                String username = scanner.nextLine();
                if (users.containsKey(username)) {
                    System.out.println("Username already exists.");
                } else {
                    System.out.print("Choose a password: ");
                    String password = scanner.nextLine();
                    User newUser = new User(username, password);
                    users.put(username, newUser);
                    UserManager.saveUser(newUser);
                    System.out.println("Sign-up successful.");
                    currentUser = newUser;
                    displayCustomerCareInfo();
                }
            } else {
                System.out.println("Invalid option.");
            }
        }

        List<Reservation> reservations = new ArrayList<>();

        while (true) {
            System.out.println("\n1. Book Ticket");
            System.out.println("2. Cancel Ticket");
            System.out.println("3. Exit");
            System.out.print("Choose an option: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            if (choice == 1) {
                System.out.print("Enter passenger name: ");
                String name = scanner.nextLine();
                System.out.print("Enter passenger age: ");
                int age = scanner.nextInt();
                scanner.nextLine();
                System.out.print("Enter gender: ");
                String gender = scanner.nextLine();
                Passenger passenger = new Passenger(1, name, age, gender);

                List<Train> trains = Arrays.asList(
                        new Train(101, "Rajdhani Express", "Delhi", "Mumbai", 3, 2500),
                        new Train(102, "Shatabdi Express", "Delhi", "Chandigarh", 2, 1500),
                        new Train(103, "Duronto Express", "Mumbai", "Kolkata", 1, 1800),
                        new Train(104, "Garib Rath", "Chennai", "Hyderabad", 2, 900),
                        new Train(105, "Vande Bharat", "Delhi", "Varanasi", 4, 2000)
                );

                System.out.println("\n--- Available Trains ---");
                for (int i = 0; i < trains.size(); i++) {
                    Train t = trains.get(i);
                    System.out.printf("%d. %s (%d) - %s to %s - ₹%.2f - Available Seats: %d - Booked Seats: %d\n",
                            i + 1, t.getTrainName(), t.getTrainNumber(), t.getSource(), t.getDestination(),
                            t.getFare(), t.getAvailableSeats(), t.getBookedSeats());
                }

                System.out.print("Select a train (1-" + trains.size() + "): ");
                int trainChoice = scanner.nextInt();
                scanner.nextLine();

                if (trainChoice < 1 || trainChoice > trains.size()) {
                    System.out.println("Invalid selection.");
                    continue;
                }

                Train train = trains.get(trainChoice - 1);

                if (!train.bookSeat()) {
                    System.out.println("No seats available.");
                    continue;
                }

                System.out.print("Enter journey year: ");
                int year = scanner.nextInt();
                System.out.print("Enter month: ");
                int month = scanner.nextInt();
                System.out.print("Enter day: ");
                int day = scanner.nextInt();
                scanner.nextLine();

                LocalDate journeyDate = LocalDate.of(year, month, day);

                String paymentMode = "UPI";
                double amount = train.getFare();
                Payment payment = new Payment(1001, amount, paymentMode, true);

                int pnrNumber = 100000000 + new Random().nextInt(900000000);
                Reservation reservation = new Reservation(pnrNumber, passenger, train, journeyDate);
                reservations.add(reservation);
                ReservationManager.saveReservation(reservation);

                System.out.println("\n=== Booking Summary ===");
                System.out.println("Passenger Name   : " + passenger.getName());
                System.out.println("Train Name       : " + train.getTrainName());
                System.out.println("From             : " + train.getSource());
                System.out.println("To               : " + train.getDestination());
                System.out.println("Train No.        : " + train.getTrainNumber());
                System.out.println("Journey Date     : " + journeyDate);
                System.out.println("PNR Number       : " + reservation.getPnrNumber());
                System.out.println("Payment Amount   : ₹" + payment.getAmount());
                System.out.println("Payment Mode     : " + payment.getPaymentMode());
                System.out.println("Payment Status   : " + (payment.isSuccess() ? "Success" : "Failed"));
                System.out.println("Seats Remaining  : " + train.getAvailableSeats());

                displayCustomerCareInfo();

            } else if (choice == 2) {
                System.out.print("Enter PNR number to cancel: ");
                int pnrToCancel = scanner.nextInt();
                scanner.nextLine();

                boolean found = false;
                for (Reservation r : reservations) {
                    if (r.getPnrNumber() == pnrToCancel && r.isConfirmed()) {
                        r.cancel();
                        ReservationManager.saveReservation(r);
                        System.out.println("Reservation cancelled successfully.");
                        found = true;
                        break;
                    }
                }
                if (!found) {
                    System.out.println("Reservation not found or already cancelled.");
                }
            } else if (choice == 3) {
                System.out.println("Thank you for using the Railway Reservation System.");
                break;
            } else {
                System.out.println("Invalid option.");
            }
        }

        scanner.close();
    }
}
