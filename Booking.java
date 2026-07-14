public class Booking {

    private String customerName;
    private String phoneNumber;
    private Room room;

    public Booking(String customerName, String phoneNumber, Room room) {
        this.customerName = customerName;
        this.phoneNumber = phoneNumber;
        this.room = room;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public Room getRoom() {
        return room;
    }

    @Override
    public String toString() {
        return "Customer: " + customerName +
                " | Phone: " + phoneNumber +
                " | Room: " + room.getRoomNumber() +
                " | Category: " + room.getCategory() +
                " | Price: ₹" + room.getPrice();
    }
}