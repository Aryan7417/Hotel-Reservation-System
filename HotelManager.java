import java.util.ArrayList;

public class HotelManager {

    private ArrayList<Room> rooms = new ArrayList<>();
    private ArrayList<Booking> bookings = new ArrayList<>();

    public HotelManager() {

        rooms.add(new Room(101, "Standard", 1500, true));
        rooms.add(new Room(102, "Standard", 1500, true));
        rooms.add(new Room(201, "Deluxe", 2500, true));
        rooms.add(new Room(202, "Deluxe", 2500, true));
        rooms.add(new Room(301, "Suite", 3000, true));
        rooms.add(new Room(302, "Suite", 3000, true));
        rooms.add(new Room(303, "Suite", 4400, true));
        rooms.add(new Room(306, "Suite", 4500, true));

    }

    public ArrayList<Room> getRooms() {
        return rooms;
    }

    public ArrayList<Booking> getBookings() {
        return bookings;
    }

    public Room searchRoom(int roomNumber) {

        for (Room room : rooms) {

            if (room.getRoomNumber() == roomNumber) {
                return room;
            }

        }

        return null;
    }

    public boolean bookRoom(int roomNumber, String customerName, String phone) {

        Room room = searchRoom(roomNumber);

        if (room != null && room.isAvailable()) {

            room.setAvailable(false);

            bookings.add(new Booking(customerName, phone, room));

            return true;

        }

        return false;
    }

    public boolean cancelBooking(int roomNumber) {

        for (Booking booking : bookings) {

            if (booking.getRoom().getRoomNumber() == roomNumber) {

                booking.getRoom().setAvailable(true);

                bookings.remove(booking);

                return true;

            }

        }

        return false;
    }

}