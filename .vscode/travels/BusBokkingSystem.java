
import java.sql.*;
import java.util.*;

class BusBookingSystem {

    // ================= SEAT CLASS =================

    static class Seat {

        String name;
        int age;
        String gender;
        String email;
        String pnr;
        boolean booked;

        Seat() {
            booked = false;
        }
    }

    // ================= GLOBAL VARIABLES =================

    static Scanner sc = new Scanner(System.in);

    static String[] locations = {
            "Chennai",
            "Bangalore",
            "Trichy",
            "Coimbatore",
            "Namakkal"
    };

    // ================= DATABASE CONNECTION =================

    private static Connection connectDB() {

        Connection con = null;
        try {

            // Load Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Database URL
            String url = "jdbc:mysql://localhost:3306/busbooking";

            String user = "root";
            String password = "root"; // your mysql password

            con = DriverManager.getConnection(url, user, password);

            System.out.println("Database Connected!");

        } catch (ClassNotFoundException e) {

            System.out.println("MySQL Driver Not Found!");

        } catch (SQLException e) {

            System.out.println("Connection Failed!");
            e.printStackTrace();
        }

        return con;
    }

    // ================= PNR GENERATOR =================
    static String generatePNR() {

        Random r = new Random();

        int number = 100000 + r.nextInt(900000);

        return "PNR" + number;
    }

    // ================= BUS ARRAYS =================

    static Seat[][][] bus1 = new Seat[5][7][3];

    static Seat[][][] upperBus2 = new Seat[5][7][3];

    static Seat[][][] lowerBus2 = new Seat[5][7][3];

    // ================= MAIN =================

    public static void main(String[] args) {

        initializeSeats();

        while (true) {

            System.out.println("\n========== BUS BOOKING SYSTEM ==========");

            int loc = chooseLocation();

            int bus = chooseBus();

            showSeats(loc, bus);

            System.out.println("\n1.Book");
            System.out.println("2.Cancel");
            System.out.println("3.Check");
            System.out.println("4.View All");
            System.out.println("5.Search");
            System.out.println("6.Exit");

            System.out.print("\nEnter Choice: ");

            int ch = sc.nextInt();

            switch (ch) {

                case 1:
                    bookSeat(loc, bus);
                    break;

                case 2:
                    cancelSeat(loc, bus);
                    break;

                case 3:
                    checkSeat(loc, bus);
                    break;

                case 4:
                    viewAll(loc, bus);
                    break;

                case 5:
                    searchByName(loc, bus);
                    break;

                case 6:
                    System.out.println("Thank You!");
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }

    // ================= INITIALIZE =================

    static void initializeSeats() {

        for (int l = 0; l < 5; l++) {

            for (int i = 0; i < 7; i++) {

                for (int j = 0; j < 3; j++) {

                    bus1[l][i][j] = new Seat();

                    upperBus2[l][i][j] = new Seat();

                    lowerBus2[l][i][j] = new Seat();
                }
            }
        }
    }

    // ================= LOCATION =================

    static int chooseLocation() {

        System.out.println("\nSelect Location:");

        for (int i = 0; i < locations.length; i++) {

            System.out.println((i + 1) + ". " + locations[i]);
        }

        System.out.print("\nEnter Choice: ");

        return sc.nextInt() - 1;
    }

    // ================= BUS =================

    static int chooseBus() {

        System.out.println("\nSelect Bus:");

        System.out.println("\n1. Kalki (AC Sleeper)");
        System.out.println("Seats : S1 - S21");
        System.out.println("Price : ₹2500");

        System.out.println("\n2. Komban (Non AC)");
        System.out.println("Upper Seats : U1 - U21 -> ₹2000");
        System.out.println("Lower Seats : L1 - L21 -> ₹1000");

        System.out.print("\nEnter Choice: ");

        return sc.nextInt() - 1;
    }

    // ================= SHOW SEATS =================

    static void showSeats(int loc, int bus) {

        System.out.println("\n========== SEATING ==========");

        if (bus == 0) {

            System.out.println("\nKALKI BUS\n");

            int seat = 1;

            for (int i = 0; i < 7; i++) {

                for (int j = 0; j < 3; j++) {

                    Seat s = bus1[loc][i][j];

                    if (s.booked)
                        System.out.printf("%-12s", "S" + seat + "(B)");
                    else
                        System.out.printf("%-12s", "S" + seat + "(E)");

                    seat++;
                }

                System.out.println("\n");
            }

        } else {

            System.out.println("\nUPPER SEATS\n");

            int seat = 1;

            for (int i = 0; i < 7; i++) {

                for (int j = 0; j < 3; j++) {

                    Seat s = upperBus2[loc][i][j];

                    if (s.booked)
                        System.out.printf("%-12s", "U" + seat + "(B)");
                    else
                        System.out.printf("%-12s", "U" + seat + "(E)");

                    seat++;
                }

                System.out.println("\n");
            }

            System.out.println("\nLOWER SEATS\n");

            seat = 1;

            for (int i = 0; i < 7; i++) {

                for (int j = 0; j < 3; j++) {

                    Seat s = lowerBus2[loc][i][j];

                    if (s.booked)
                        System.out.printf("%-12s", "L" + seat + "(B)");
                    else
                        System.out.printf("%-12s", "L" + seat + "(E)");

                    seat++;
                }

                System.out.println("\n");
            }
        }

        System.out.println("(E) = Empty");
        System.out.println("(B) = Booked");
    }

    // ================= ENTER DETAILS =================

    static void enterDetails(Seat s) {

        sc.nextLine();

        System.out.print("Name   : ");
        s.name = sc.nextLine();

        System.out.print("Gender : ");
        s.gender = sc.nextLine();

        System.out.print("Age    : ");
        s.age = sc.nextInt();
        sc.nextLine();

        System.out.print("Email  : ");
        s.email = sc.nextLine();
    }

    // ================= BOOK SEAT =================

    static void bookSeat(int loc, int bus) {

        if (bus == 0) {

            System.out.print("\nEnter Seat Number (S1-S21): ");

            sc.nextLine();

            String seatNo = sc.nextLine().toUpperCase();

            int num;

            try {

                num = Integer.parseInt(seatNo.substring(1));

            } catch (Exception e) {

                System.out.println("Invalid Seat Format!");
                return;
            }

            if (num < 1 || num > 21) {

                System.out.println("Invalid Seat!");
                return;
            }

            int row = (num - 1) / 3;
            int col = (num - 1) % 3;

            Seat s = bus1[loc][row][col];

            if (s.booked) {

                System.out.println("Seat Already Booked!");
                return;
            }

            enterDetails(s);

            s.pnr = generatePNR();

            s.booked = true;

            try {

                Connection con = connectDB();

                String query = "INSERT INTO bookings " +
                        "(pnr, location, bus_name, seat_number, passenger_name, gender, age, email, booking_status) " +
                        "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

                PreparedStatement ps = con.prepareStatement(query);

                ps.setString(1, s.pnr);
                ps.setString(2, locations[loc]);
                ps.setString(3, "Kalki");
                ps.setString(4, seatNo);
                ps.setString(5, s.name);
                ps.setString(6, s.gender);
                ps.setInt(7, s.age);
                ps.setString(8, s.email);
                ps.setString(9, "Booked");

                ps.executeUpdate();

                con.close();

                System.out.println("Inserted into database");

            } catch (SQLException e) {

                System.out.println(e);
            }

            System.out.println("\nBooking Confirmed!");
            System.out.println("PNR   : " + s.pnr);
            System.out.println("Seat  : " + seatNo);
            System.out.println("Name  : " + s.name);
            System.out.println("Price : ₹2500");

        } else {

            System.out.print("\nEnter Seat Number (U1-U21 / L1-L21): ");

            sc.nextLine();

            String seatNo = sc.nextLine().toUpperCase();

            char type = seatNo.charAt(0);

            int num;

            try {

                num = Integer.parseInt(seatNo.substring(1));

            } catch (Exception e) {

                System.out.println("Invalid Seat Format!");
                return;
            }

            if (num < 1 || num > 21) {

                System.out.println("Invalid Seat!");
                return;
            }

            int row = (num - 1) / 3;
            int col = (num - 1) % 3;

            Seat s;
            int price;

            if (type == 'U') {

                s = upperBus2[loc][row][col];
                price = 2000;

            } else if (type == 'L') {

                s = lowerBus2[loc][row][col];
                price = 1000;

            } else {

                System.out.println("Invalid Seat Type!");
                return;
            }

            if (s.booked) {

                System.out.println("Seat Already Booked!");
                return;
            }

            enterDetails(s);

            s.pnr = generatePNR();

            s.booked = true;

            try {

                Connection con = connectDB();

                String query = "INSERT INTO bookings " +
                        "(pnr, location, bus_name, seat_number, passenger_name, gender, age, email, booking_status) " +
                        "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

                PreparedStatement ps = con.prepareStatement(query);

                ps.setString(1, s.pnr);
                ps.setString(2, locations[loc]);
                ps.setString(3, "Komban");
                ps.setString(4, seatNo);
                ps.setString(5, s.name);
                ps.setString(6, s.gender);
                ps.setInt(7, s.age);
                ps.setString(8, s.email);
                ps.setString(9, "Booked");

                ps.executeUpdate();

                con.close();

                System.out.println("Inserted into database");

            } catch (SQLException e) {

                System.out.println(e);
            }

            System.out.println("\nBooking Confirmed!");
            System.out.println("PNR   : " + s.pnr);
            System.out.println("Seat  : " + seatNo);
            System.out.println("Name  : " + s.name);
            System.out.println("Price : ₹" + price);
        }
    }

    // ================= CANCEL =================

    static void cancelSeat(int loc, int bus) {

        sc.nextLine();

        System.out.print("\nEnter Seat Number: ");

        String seatNo = sc.nextLine().toUpperCase();

        int num;

        try {

            num = Integer.parseInt(seatNo.substring(1));

        } catch (Exception e) {

            System.out.println("Invalid Seat Format!");
            return;
        }

        if (num < 1 || num > 21) {

            System.out.println("Invalid Seat!");
            return;
        }

        int row = (num - 1) / 3;
        int col = (num - 1) % 3;

        if (bus == 0) {

            bus1[loc][row][col] = new Seat();

        } else {

            char type = seatNo.charAt(0);

            if (type == 'U')
                upperBus2[loc][row][col] = new Seat();

            else if (type == 'L')
                lowerBus2[loc][row][col] = new Seat();

            else {
                System.out.println("Invalid Seat Type!");
                return;
            }
        }

        System.out.println("Seat Cancelled!");
    }

    // ================= CHECK =================

    static void checkSeat(int loc, int bus) {

        sc.nextLine();

        System.out.print("\nEnter Seat Number: ");

        String seatNo = sc.nextLine().toUpperCase();

        int num;

        try {

            num = Integer.parseInt(seatNo.substring(1));

        } catch (Exception e) {

            System.out.println("Invalid Seat Format!");
            return;
        }

        if (num < 1 || num > 21) {

            System.out.println("Invalid Seat!");
            return;
        }

        int row = (num - 1) / 3;
        int col = (num - 1) % 3;

        Seat s;

        if (bus == 0) {

            s = bus1[loc][row][col];

        } else {

            char type = seatNo.charAt(0);

            if (type == 'U')
                s = upperBus2[loc][row][col];

            else if (type == 'L')
                s = lowerBus2[loc][row][col];

            else {
                System.out.println("Invalid Seat Type!");
                return;
            }
        }

        if (s.booked) {

            System.out.println("\n===== SEAT DETAILS =====");
            System.out.println("PNR    : " + s.pnr);
            System.out.println("Name   : " + s.name);
            System.out.println("Gender : " + s.gender);
            System.out.println("Age    : " + s.age);
            System.out.println("Email  : " + s.email);
            System.out.println("Seat   : " + seatNo);

        } else {

            System.out.println("Seat Empty!");
        }
    }

    // ================= VIEW ALL =================

    static void viewAll(int loc, int bus) {

        System.out.println("\n========== BOOKED SEATS ==========");

        if (bus == 0) {

            int seat = 1;

            for (int i = 0; i < 7; i++) {

                for (int j = 0; j < 3; j++) {

                    if (bus1[loc][i][j].booked) {

                        System.out.println(
                                "S" + seat + " -> " +
                                        bus1[loc][i][j].name + " -> " +
                                        bus1[loc][i][j].pnr);
                    }

                    seat++;
                }
            }

        } else {

            int seat = 1;

            for (int i = 0; i < 7; i++) {

                for (int j = 0; j < 3; j++) {

                    if (upperBus2[loc][i][j].booked) {

                        System.out.println(
                                "U" + seat + " -> " +
                                        upperBus2[loc][i][j].name + " -> " +
                                        upperBus2[loc][i][j].pnr);
                    }

                    seat++;
                }
            }

            seat = 1;

            for (int i = 0; i < 7; i++) {

                for (int j = 0; j < 3; j++) {

                    if (lowerBus2[loc][i][j].booked) {

                        System.out.println(
                                "L" + seat + " -> " +
                                        lowerBus2[loc][i][j].name + " -> " +
                                        lowerBus2[loc][i][j].pnr);
                    }

                    seat++;
                }
            }
        }
    }

    // ================= SEARCH =================

    static void searchByName(int loc, int bus) {

        sc.nextLine();

        System.out.print("\nEnter Name: ");

        String name = sc.nextLine().toLowerCase();

        if (bus == 0) {

            int seat = 1;

            for (int i = 0; i < 7; i++) {

                for (int j = 0; j < 3; j++) {

                    Seat s = bus1[loc][i][j];

                    if (s.booked && s.name.toLowerCase().contains(name)) {

                        System.out.println(
                                "S" + seat + " -> " +
                                        s.name + " -> " +
                                        s.pnr);
                    }

                    seat++;
                }
            }

        } else {

            int seat = 1;

            for (int i = 0; i < 7; i++) {

                for (int j = 0; j < 3; j++) {

                    Seat s = upperBus2[loc][i][j];

                    if (s.booked && s.name.toLowerCase().contains(name)) {

                        System.out.println(
                                "U" + seat + " -> " +
                                        s.name + " -> " +
                                        s.pnr);
                    }

                    seat++;
                }
            }

            seat = 1;

            for (int i = 0; i < 7; i++) {

                for (int j = 0; j < 3; j++) {

                    Seat s = lowerBus2[loc][i][j];

                    if (s.booked && s.name.toLowerCase().contains(name)) {

                        System.out.println(
                                "L" + seat + " -> " +
                                        s.name + " -> " +
                                        s.pnr);
                    }

                    seat++;
                }
            }
        }
    }
}