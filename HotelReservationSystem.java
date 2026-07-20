import java.util.Scanner;

public class HotelReservationSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String[] rooms = {"Standard", "Deluxe", "Suite"};
        boolean[] booked = {false, false, false};
        String[] customerName = new String[3];

        while (true) {

            System.out.println("\n===== HOTEL RESERVATION SYSTEM =====");
            System.out.println("1. View Rooms");
            System.out.println("2. Book Room");
            System.out.println("3. Cancel Booking");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("\nAvailable Rooms:");
                    for (int i = 0; i < rooms.length; i++) {
                        if (booked[i]) {
                            System.out.println((i + 1) + ". " + rooms[i] + " - Booked by " + customerName[i]);
                        } else {
                            System.out.println((i + 1) + ". " + rooms[i] + " - Available");
                        }
                    }
                    break;

                case 2:
                    System.out.print("Enter Room Number (1-3): ");
                    int room = sc.nextInt();

                    if (!booked[room - 1]) {
                        booked[room - 1] = true;
                        System.out.print("Enter Customer Name: ");
                        customerName[room - 1] = sc.next();
                        System.out.println("Room Booked Successfully!");
                    } else {
                        System.out.println("Room Already Booked!");
                    }
                    break;

                case 3:
                    System.out.print("Enter Room Number (1-3): ");
                    int cancel = sc.nextInt();

                    if (booked[cancel - 1]) {
                        booked[cancel - 1] = false;
                        System.out.println("Booking Cancelled Successfully!");
                    } else {
                        System.out.println("Room is not booked.");
                    }
                    break;

                case 4:
                    System.out.println("Thank You!");
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}