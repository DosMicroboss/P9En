class RoomBookingSystem {
    public void checkAvailability(int roomNumber) {
        System.out.println("Checking availability for room " + roomNumber);
    }

    public void bookRoom(int roomNumber) {
        System.out.println("Room " + roomNumber + " booked");
    }

    public void cancelBooking(int roomNumber) {
        System.out.println("Booking cancelled for room " + roomNumber);
    }
}

class RestaurantSystem {
    public void bookTable(int people) {
        System.out.println("Table booked for " + people + " people");
    }

    public void orderFood(String food) {
        System.out.println("Ordered food: " + food);
    }
}

class EventManagementSystem {
    public void bookHall(String hallName) {
        System.out.println("Event hall booked: " + hallName);
    }

    public void provideEquipment(String equipment) {
        System.out.println("Equipment provided: " + equipment);
    }
}

class CleaningService {
    public void scheduleCleaning(int roomNumber) {
        System.out.println("Cleaning scheduled for room " + roomNumber);
    }

    public void cleanRoom(int roomNumber) {
        System.out.println("Room " + roomNumber + " is being cleaned");
    }
}

class HotelFacade {
    private RoomBookingSystem roomSystem;
    private RestaurantSystem restaurant;
    private EventManagementSystem eventSystem;
    private CleaningService cleaning;

    public HotelFacade() {
        this.roomSystem = new RoomBookingSystem();
        this.restaurant = new RestaurantSystem();
        this.eventSystem = new EventManagementSystem();
        this.cleaning = new CleaningService();
    }

    public void bookRoomWithServices(int roomNumber, String food) {
        System.out.println("\n--- Booking room with services ---");

        roomSystem.checkAvailability(roomNumber);
        roomSystem.bookRoom(roomNumber);

        restaurant.orderFood(food);

        cleaning.scheduleCleaning(roomNumber);
    }

    public void organizeEvent(String hall, int roomNumber) {
        System.out.println("\n--- Organizing event ---");

        eventSystem.bookHall(hall);
        eventSystem.provideEquipment("Projector, Sound System");

        roomSystem.bookRoom(roomNumber);
    }

    public void bookRestaurantWithTaxi(int people) {
        System.out.println("\n--- Restaurant + Taxi ---");

        restaurant.bookTable(people);

        System.out.println("Taxi is called for guests");
    }

    public void cancelRoomBooking(int roomNumber) {
        System.out.println("\n--- Cancel booking ---");

        roomSystem.cancelBooking(roomNumber);
    }

    public void requestCleaning(int roomNumber) {
        System.out.println("\n--- Cleaning request ---");

        cleaning.cleanRoom(roomNumber);
    }
}

public class P9E1 {
    public static void main(String[] args) {

        HotelFacade hotel = new HotelFacade();

        hotel.bookRoomWithServices(101, "Pizza");

        hotel.organizeEvent("Conference Hall A", 202);

        hotel.bookRestaurantWithTaxi(4);

        hotel.cancelRoomBooking(101);

        hotel.requestCleaning(202);
    }
}