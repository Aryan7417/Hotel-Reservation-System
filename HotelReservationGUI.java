import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import javax.swing.table.DefaultTableCellRenderer;

public class HotelReservationGUI extends JFrame {

    private JTextField roomField, nameField, phoneField;

    private JButton searchButton, bookButton, cancelButton,
            paymentButton, historyButton, clearButton;

    private JTable table;
    private DefaultTableModel model;

    private HotelManager manager;

    public HotelReservationGUI() {

        manager = new HotelManager();

        setTitle("🏨 Royal Stay Hotel Reservation System");
        setSize(1050, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        // == MAIN PANEL ==
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBackground(new Color(15, 23, 42));

        // ========= HEADER 
        JPanel header = new JPanel();
        header.setBackground(new Color(30, 41, 59));

        JLabel title = new JLabel("🏨 ROYAL STAY HOTEL");
        title.setFont(new Font("Segoe UI", Font.BOLD, 28));
        title.setForeground(new Color(255, 215, 0));

        header.add(title);

        mainPanel.add(header, BorderLayout.NORTH);

        // ==== FORM ====

        JPanel formPanel = new JPanel(new GridLayout(3, 2, 15, 15));
        formPanel.setBackground(new Color(30, 41, 59));
        formPanel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(255, 215, 0), 2),
                "Reservation Details",
                0, 0,
                new Font("Segoe UI", Font.BOLD, 18),
                Color.WHITE));

        JLabel l1 = new JLabel("Room Number");
        JLabel l2 = new JLabel("Customer Name");
        JLabel l3 = new JLabel("Phone Number");

        JLabel footer = new JLabel(
                "Developed by Paridhi Jhoshi",
                SwingConstants.CENTER);

        footer.setForeground(Color.WHITE);

        footer.setFont(new Font("Segoe UI", Font.BOLD, 14));

        mainPanel.add(footer, BorderLayout.PAGE_END);

        l1.setForeground(Color.WHITE);
        l2.setForeground(Color.WHITE);
        l3.setForeground(Color.WHITE);

        l1.setFont(new Font("Segoe UI", Font.BOLD, 16));
        l2.setFont(new Font("Segoe UI", Font.BOLD, 16));
        l3.setFont(new Font("Segoe UI", Font.BOLD, 16));

        roomField = new JTextField();
        nameField = new JTextField();
        phoneField = new JTextField();

        Font tfFont = new Font("Segoe UI", Font.PLAIN, 16);

        roomField.setFont(tfFont);
        nameField.setFont(tfFont);
        phoneField.setFont(tfFont);

        formPanel.add(l1);
        formPanel.add(roomField);

        formPanel.add(l2);
        formPanel.add(nameField);

        formPanel.add(l3);
        formPanel.add(phoneField);

        // ===== BUTTON PANEL ===

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 15));
        buttonPanel.setBackground(new Color(15, 23, 42));

        searchButton = createButton("Search", new Color(59, 130, 246));
        bookButton = createButton("Book", new Color(16, 185, 129));
        cancelButton = createButton("Cancel", new Color(239, 68, 68));
        paymentButton = createButton("Payment", new Color(245, 158, 11));
        historyButton = createButton("History", new Color(139, 92, 246));
        clearButton = createButton("Clear", Color.GRAY);

        buttonPanel.add(searchButton);
        buttonPanel.add(bookButton);
        buttonPanel.add(cancelButton);
        buttonPanel.add(paymentButton);
        buttonPanel.add(historyButton);
        buttonPanel.add(clearButton);

        // Button Actions
        searchButton.addActionListener(e -> searchRoom());

        bookButton.addActionListener(e -> bookRoom());

        cancelButton.addActionListener(e -> cancelBooking());

        paymentButton.addActionListener(e -> payment());

        historyButton.addActionListener(e -> viewHistory());

        clearButton.addActionListener(e -> clearFields());

        // Load Rooms-=-=-=-=-=-=-=

        JPanel center = new JPanel(new BorderLayout());
        center.setBackground(new Color(15, 23, 42));

        center.add(formPanel, BorderLayout.NORTH);
        center.add(buttonPanel, BorderLayout.CENTER);

        mainPanel.add(center, BorderLayout.CENTER);

        // ========= TABLE =========

        model = new DefaultTableModel();

        model.addColumn("Room");
        model.addColumn("Category");
        model.addColumn("Price");
        model.addColumn("Status");

        table = new JTable(model);

        table.getColumnModel().getColumn(3).setCellRenderer(new DefaultTableCellRenderer() {

            @Override
            public Component getTableCellRendererComponent(
                    JTable table,
                    Object value,
                    boolean isSelected,
                    boolean hasFocus,
                    int row,
                    int column) {

                Component c = super.getTableCellRendererComponent(
                        table,
                        value,
                        isSelected,
                        hasFocus,
                        row,
                        column);

                if (value.toString().equals("Available")) {

                    c.setForeground(new Color(16, 185, 129));

                } else {

                    c.setForeground(Color.RED);

                }

                return c;
            }

        });

        table.setRowHeight(30);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 15));

        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 16));
        table.getTableHeader().setBackground(new Color(255, 215, 0));
        table.getTableHeader().setForeground(Color.BLACK);

        table.getSelectionModel().addListSelectionListener(e -> {

            if (!e.getValueIsAdjusting() && table.getSelectedRow() != -1) {

                int row = table.getSelectedRow();

                roomField.setText(model.getValueAt(row, 0).toString());

            }

        });

        JScrollPane scroll = new JScrollPane(table);
        scroll.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(255, 215, 0), 2),
                "Available Rooms",
                0, 0,
                new Font("Segoe UI", Font.BOLD, 18),
                Color.WHITE));

        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);

        addWindowListener(new java.awt.event.WindowAdapter() {

            @Override
            public void windowClosing(java.awt.event.WindowEvent e) {

                int option = JOptionPane.showConfirmDialog(
                        null,
                        "Do you want to Exit ?",
                        "Exit",
                        JOptionPane.YES_NO_OPTION);

                if (option == JOptionPane.YES_OPTION) {

                    System.exit(0);

                }

            }

        });

        mainPanel.add(scroll, BorderLayout.SOUTH);

        JOptionPane.showMessageDialog(
                this,
                "🏨 Welcome to Royal Stay Hotel!",
                "Welcome",
                JOptionPane.INFORMATION_MESSAGE);

        add(mainPanel);

        setVisible(true);
    }

    private JButton createButton(String text, Color color) {

        JButton btn = new JButton(text);

        btn.setBackground(color);
        btn.setForeground(Color.WHITE);

        btn.setFocusPainted(false);

        btn.setFont(new Font("Segoe UI", Font.BOLD, 15));

        btn.setPreferredSize(new Dimension(120, 40));

        return btn;

    }

    private void loadRooms() {

        model.setRowCount(0);

        for (Room room : manager.getRooms()) {

            model.addRow(new Object[] {
                    room.getRoomNumber(),
                    room.getCategory(),
                    "₹" + room.getPrice(),
                    room.isAvailable() ? "Available" : "Booked"
            });

        }

    }

    private void searchRoom() {

        try {

            int roomNo = Integer.parseInt(roomField.getText());

            Room room = manager.searchRoom(roomNo);

            if (room != null) {

                JOptionPane.showMessageDialog(this,
                        "Room Found\n\nCategory : "
                                + room.getCategory()
                                + "\nPrice : ₹"
                                + room.getPrice()
                                + "\nStatus : "
                                + (room.isAvailable() ? "Available" : "Booked"));

            } else {

                JOptionPane.showMessageDialog(this, "Room Not Found");

            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this, "Enter Valid Room Number");

        }

    }

    private void bookRoom() {

        try {

            int roomNo = Integer.parseInt(roomField.getText());

            boolean booked = manager.bookRoom(
                    roomNo,
                    nameField.getText(),
                    phoneField.getText());

            if (booked) {

                Room room = manager.searchRoom(roomNo);

                FileManager.saveBooking(
                        new Booking(
                                nameField.getText(),
                                phoneField.getText(),
                                room));

                JOptionPane.showMessageDialog(this,
                        "Room Booked Successfully ✅");

                loadRooms();

                clearFields();

            } else {

                JOptionPane.showMessageDialog(this,
                        "Room Already Booked");

            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this,
                    "Booking Failed");

        }

    }

    private void cancelBooking() {

        try {

            int roomNo = Integer.parseInt(roomField.getText());

            if (manager.cancelBooking(roomNo)) {

                JOptionPane.showMessageDialog(this,
                        "Booking Cancelled");

                loadRooms();

                clearFields();

            } else {

                JOptionPane.showMessageDialog(this,
                        "Booking Not Found");

            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this,
                    "Invalid Room Number");

        }

    }

    private void payment() {

        JOptionPane.showMessageDialog(
                this,
                "💳 Payment Successful\n\nThank You!",
                "Payment",
                JOptionPane.INFORMATION_MESSAGE);

    }

    private void viewHistory() {

        JTextArea area = new JTextArea();

        area.setEditable(false);

        area.setText(FileManager.loadBookings());

        JScrollPane pane = new JScrollPane(area);

        pane.setPreferredSize(new Dimension(500, 300));

        JOptionPane.showMessageDialog(
                this,
                pane,
                "Booking History",
                JOptionPane.INFORMATION_MESSAGE);

    }

    private void clearFields() {

        roomField.setText("");
        nameField.setText("");
        phoneField.setText("");

    }

}