package project;
import java.util.ArrayList;
import java.util.Scanner;
class Room{
    int roomNo;
    String category;
    double price;
    boolean available;
    Room(int roomNo,String category, double price){
        this.roomNo =roomNo;
        this.category = category;
        this.price=price;
        this.available=true;
    }
    public void displayRoom() {
        System.out.println("Room No: " + roomNo);
        System.out.println("Category: " + category);
        System.out.println("Price: " + price);
        System.out.println("Available: " + available);
        System.out.println();
    }
}
class Reservation{
    String customerName;
    String phone;
    int roomNo;
    Reservation (String customerName,String phone,int roomNo){
        this.customerName=customerName;
        this.phone=phone;
        this.roomNo=roomNo;
    }
    public void displayReservation() {
        System.out.println("Customer Name: " + customerName);
        System.out.println("Phone: " + phone);
        System.out.println("Room No: " + roomNo);
        System.out.println();
    }
}
class Hotel {
    ArrayList<Room> rooms = new ArrayList<>();
    ArrayList<Reservation> reservations = new ArrayList<>();

    Hotel() {
        rooms.add(new Room(101, "Standard", 1000));
        rooms.add(new Room(102, "Standard", 1000));
        rooms.add(new Room(201, "Deluxe", 2000));
        rooms.add(new Room(202, "Deluxe", 2000));
        rooms.add(new Room(301, "Suite", 5000));
    }
    public void showRooms() {
        for(Room r : rooms) {
            if(r.available) {
                r.displayRoom();
            }
        }
    }
    public void bookRoom(String name,
                         String phone,
                         int roomNumber) {
        for(Room r : rooms) {
            if(r.roomNo == roomNumber && r.available) {
                r.available = false;
                reservations.add(
                        new Reservation(name, phone, roomNumber));
                System.out.println("Room Booked Successfully");
                return;
            }
        }
        System.out.println("Room Not Available");
    }
    public void viewReservations() {
        for(Reservation r : reservations) {
            r.displayReservation();
        }
    }
    public void cancelReservation(int roomNumber) {
        for(int i = 0; i < reservations.size(); i++) {
            if(reservations.get(i).roomNo == roomNumber) {
                reservations.remove(i);
                for(Room room : rooms) {
                    if(room.roomNo == roomNumber) {
                        room.available = true;
                    }
                }
                System.out.println("Reservation Cancelled");
                return;
            }
        }
        System.out.println("Reservation Not Found");
    }
}
public class hotelreservation {
    public static void main(String[]args){
                Scanner sc = new Scanner(System.in);
                Hotel hotel = new Hotel();
                while(true) {
                    System.out.println("\n===== HOTEL MENU =====");
                    System.out.println("1. View Rooms");
                    System.out.println("2. Book Room");
                    System.out.println("3. View Reservations");
                    System.out.println("4. Cancel Reservation");
                    System.out.println("5. Exit");
                    int choice = sc.nextInt();
                    switch(choice) {
                        case 1:
                            hotel.showRooms();
                            break;
                        case 2:
                            sc.nextLine();
                            System.out.print("Enter Name: ");
                            String name = sc.nextLine();
                            System.out.print("Enter Phone: ");
                            String phone = sc.nextLine();
                            System.out.print("Enter Room No: ");
                            int room = sc.nextInt();
                            hotel.bookRoom(name, phone, room);
                            break;
                        case 3:
                            hotel.viewReservations();
                            break;
                        case 4:
                            System.out.print("Enter Room No: ");
                            int roomNo = sc.nextInt();
                            hotel.cancelReservation(roomNo);
                            break;
                        case 5:
                            System.out.println("Thank You");
                            System.exit(0);
                        default:
                            System.out.println("Invalid Choice");
                    }
                }
            }
        }