package BookMyStayApp;

public class Main {

    public static void main(String[] args) {

        System.out.println("Welcome to Hotel Booking Management System v1.0");

        Room room1 = new Room(101, "Single");
        Room room2 = new Room(102, "Double");

        room1.displayRoomInfo();
        room2.displayRoomInfo();

        System.out.println("Application terminated.");
    }
}