import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class BookStoreApp extends JFrame {

    private JTable table;
    private DefaultTableModel model;

    private JTextField txtBookCode, txtBookName, txtQty, txtPrice;
    private JButton btnaddtocard, btninvoice;

    public BookStoreApp() {
        setTitle("Book Store System");
        setSize(800, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Table
        model = new DefaultTableModel(new String[]{"BookCode", "BookName", "QTY", "Price", "Amount"}, 0);
        table = new JTable(model);
        add(new JScrollPane(table), BorderLayout.CENTER);

        // Form Panel
        JPanel form = new JPanel(new GridLayout(5, 2, 10, 10));
        txtBookCode = new JTextField();
        txtBookName = new JTextField();
        txtQty = new JTextField();
        txtPrice = new JTextField();

        form.add(new JLabel("Book Code (int):"));
        form.add(txtBookCode);
        form.add(new JLabel("Book Name:"));
        form.add(txtBookName);
        form.add(new JLabel("Quantity:"));
        form.add(txtQty);
        form.add(new JLabel("Price:"));
        form.add(txtPrice);

        btnaddtocard = new JButton("Add to Cart");
        btninvoice = new JButton("Invoice");

        form.add(btnaddtocard);
        form.add(btninvoice);

        add(form, BorderLayout.SOUTH);

        // Add to Cart Action
        btnaddtocard.addActionListener(e -> {
            try {
                int bookCode = Integer.parseInt(txtBookCode.getText());
                String bookName = txtBookName.getText();
                int qty = Integer.parseInt(txtQty.getText());
                double price = Double.parseDouble(txtPrice.getText());
                double amount = qty * price;

                model.addRow(new Object[]{bookCode, bookName, qty, price, amount});
                clearFields();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Invalid input. Please enter valid numbers.");
            }
        });

        // Invoice (Insert into MySQL) Action
        btninvoice.addActionListener(e -> {
            try {
                Class.forName("com.mysql.cj.jdbc.Driver");
                Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/library1?zeroDateTimeBehavior=CONVERT_TO_NULL",
                    "root", "");

                for (int i = 0; i < model.getRowCount(); i++) {
                    int code = Integer.parseInt(model.getValueAt(i, 0).toString());
                    String name = model.getValueAt(i, 1).toString();
                    int qty = Integer.parseInt(model.getValueAt(i, 2).toString());
                    double price = Double.parseDouble(model.getValueAt(i, 3).toString());
                    double amount = Double.parseDouble(model.getValueAt(i, 4).toString());

                    PreparedStatement ps = con.prepareStatement(
                        "INSERT INTO library_tb (bookcode, bookname, qty, price, amount) VALUES (?, ?, ?, ?, ?)"
                    );
                    ps.setInt(1, code);
                    ps.setString(2, name);
                    ps.setInt(3, qty);
                    ps.setDouble(4, price);
                    ps.setDouble(5, amount);
                    ps.executeUpdate();
                }

                JOptionPane.showMessageDialog(this, "Data saved to database!");
                model.setRowCount(0); // Clear cart

            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
            }
        });

        setVisible(true);
    }

    private void clearFields() {
        txtBookCode.setText("");
        txtBookName.setText("");
        txtQty.setText("");
        txtPrice.setText("");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new BookStoreApp());
    }
}
