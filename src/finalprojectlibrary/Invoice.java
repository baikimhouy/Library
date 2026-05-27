/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package finalprojectlibrary;

import com.sun.jdi.connect.spi.Connection;
import java.awt.HeadlessException;
import java.awt.print.PrinterException;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.UnsupportedLookAndFeelException;
import javax.swing.table.DefaultTableModel;
import net.sf.jasperreports.engine.JRDataSource;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperPrintManager;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.data.JRTableModelDataSource;
import net.sf.jasperreports.engine.util.JRLoader;
import net.sf.jasperreports.swing.JRViewer;

/**
 *
 * @author Admin
 */
public class Invoice extends javax.swing.JFrame {

    private final DefaultTableModel model;
    private java.sql.Connection con;
    private static final String DB_URL = "jdbc:mysql://localhost:3306/library1?zeroDateTimeBehavior=CONVERT_TO_NULL";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "";

    public Invoice(DefaultTableModel cartModel) {
        initComponents();
        

        model = new DefaultTableModel(new String[] {
            "Bookcode", "Bookname", "QTY", "Price", "Amount"
        }, 0);

        jTable1.setModel(model); 

        
        for (int i = 0; i < cartModel.getRowCount(); i++) {
            Object[] row = new Object[cartModel.getColumnCount()];
            for (int j = 0; j < cartModel.getColumnCount(); j++) {
                row[j] = cartModel.getValueAt(i, j);
            }
            model.addRow(row);
        }

        updateInvoiceSummary();
        
    }
    private void updateInvoiceSummary() {
    try {
     
        double total = 0;
        for (int i = 0; i < jTable1.getRowCount(); i++) {
            Object amountObj = jTable1.getValueAt(i, 4);
            if (amountObj != null) {
                total += Double.parseDouble(amountObj.toString());
            }
        }

        
        String discountStr = (String) tbldis.getSelectedItem(); // "10%"
        int discountPercent = Integer.parseInt(discountStr.replace("%", ""));
        double discountAmount = total * discountPercent / 100.0;
        double finalTotal = total - discountAmount;

        
        double payment = 0;
        if (!tblpayment.getText().trim().isEmpty()) {
            payment = Double.parseDouble(tblpayment.getText().trim());
        }

        double change = payment - finalTotal;

        
        tbltotal1.setText(String.format("%.2f", total));              
        tblpayment.setText(String.format("%.2f", finalTotal));   
        

    } catch (NumberFormatException ex) {
        
    }
}


    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        btnprint = new javax.swing.JButton();
        btnback = new javax.swing.JButton();
        tbltotal1 = new javax.swing.JTextField();
        tbldis = new javax.swing.JComboBox<>();
        tblpayment = new javax.swing.JTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setMaximumSize(new java.awt.Dimension(772, 580));
        jPanel1.setMinimumSize(new java.awt.Dimension(772, 580));

        jPanel2.setBackground(new java.awt.Color(240, 240, 255));
        jPanel2.setMaximumSize(new java.awt.Dimension(610, 500));
        jPanel2.setLayout(null);

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("Invoice");
        jPanel2.add(jLabel1);
        jLabel1.setBounds(-200, 10, 500, 30);

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null}
            },
            new String [] {
                "Bookcode", "Bookname", "QTY", "Price", "Amount", "Payment"
            }
        ));
        jScrollPane1.setViewportView(jTable1);

        jPanel2.add(jScrollPane1);
        jScrollPane1.setBounds(10, 50, 930, 250);

        jLabel2.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel2.setText("Discount:");
        jPanel2.add(jLabel2);
        jLabel2.setBounds(40, 320, 70, 30);

        jLabel3.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel3.setText("Total:");
        jPanel2.add(jLabel3);
        jLabel3.setBounds(40, 370, 70, 30);

        jLabel4.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel4.setText("Payment:");
        jPanel2.add(jLabel4);
        jLabel4.setBounds(720, 320, 70, 30);

        btnprint.setBackground(new java.awt.Color(255, 0, 255));
        btnprint.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        btnprint.setText("Print");
        btnprint.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnprintActionPerformed(evt);
            }
        });
        jPanel2.add(btnprint);
        btnprint.setBounds(790, 450, 130, 40);

        btnback.setBackground(new java.awt.Color(255, 255, 102));
        btnback.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        btnback.setText("Back");
        btnback.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnbackActionPerformed(evt);
            }
        });
        jPanel2.add(btnback);
        btnback.setBounds(10, 450, 120, 40);
        jPanel2.add(tbltotal1);
        tbltotal1.setBounds(120, 370, 150, 30);

        tbldis.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "10%", "20%", "30%", "50%" }));
        tbldis.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                tbldisActionPerformed(evt);
            }
        });
        jPanel2.add(tbldis);
        tbldis.setBounds(120, 320, 140, 40);

        tblpayment.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                tblpaymentKeyReleased(evt);
            }
        });
        jPanel2.add(tblpayment);
        tblpayment.setBounds(790, 320, 130, 30);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, 950, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, 500, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnbackActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnbackActionPerformed
        mainpage main = new mainpage();
        main.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnbackActionPerformed

    private void btnprintActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnprintActionPerformed
        try {
        // Option: Use file path (for development)
        String path = "C:\\Users\\Admin\\Documents\\NetBeansProjects\\FinalProjectLibrary\\src\\finalprojectlibrary\\library.jrxml";
        JasperReport jasperReport = JasperCompileManager.compileReport(path);

        // Prepare parameters
        Map<String, Object> parameters = new HashMap<>();
        parameters.put("Total", Double.valueOf(tbltotal1.getText()));
        parameters.put("Discount", Double.valueOf(((String) tbldis.getSelectedItem()).replace("%", "")));
        parameters.put("FinalTotal", Double.valueOf(tblpayment.getText()));

        // Data source from table
        JRTableModelDataSource tableDataSource = new JRTableModelDataSource(jTable1.getModel());

        // Fill report using table data
        JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, parameters, tableDataSource);

        // Show the report
        JRViewer viewer = new JRViewer(jasperPrint);
        JFrame reportFrame = new JFrame("Invoice Report");
        reportFrame.getContentPane().add(viewer);
        reportFrame.setSize(800, 600);
        reportFrame.setLocationRelativeTo(null);
        reportFrame.setVisible(true);
        

    } catch (HeadlessException | NumberFormatException | JRException e) {
        JOptionPane.showMessageDialog(this, "Error: " + e.getMessage(), "Report Error", JOptionPane.ERROR_MESSAGE);
    }
    


    }//GEN-LAST:event_btnprintActionPerformed

    private void tbldisActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tbldisActionPerformed
        updateInvoiceSummary();
    }//GEN-LAST:event_tbldisActionPerformed

    private void tblpaymentKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tblpaymentKeyReleased
        // TODO add your handling code here:
    }//GEN-LAST:event_tblpaymentKeyReleased

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
       
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnback;
    private javax.swing.JButton btnprint;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    private javax.swing.JComboBox<String> tbldis;
    private javax.swing.JTextField tblpayment;
    private javax.swing.JTextField tbltotal1;
    // End of variables declaration//GEN-END:variables
}
