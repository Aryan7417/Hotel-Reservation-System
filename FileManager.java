import java.io.*;

public class FileManager {

    private static final String FILE_NAME = "bookings.txt";

    //-=-=-=-=-=-=-=-=-= Save Booking
    public static void saveBooking(Booking booking) {

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME, true))) {

            writer.write(booking.toString());
            writer.newLine();

        } catch (IOException e) {

            e.printStackTrace();

        }

    }

    // -=-=-=-=-=-=Display Saved Bookings
    public static String loadBookings() {

        StringBuilder data = new StringBuilder();

        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {

            String line;

            while ((line = reader.readLine()) != null) {

                data.append(line).append("\n");

            }

        } catch (IOException e) {

            data.append("No Bookings Found.");

        }

        return data.toString();
    }
}