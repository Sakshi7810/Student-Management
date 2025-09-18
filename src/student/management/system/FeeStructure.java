package student.management.system;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*;

public class FeeStructure extends JFrame implements ActionListener {

    private JPanel contentPane;
    private JButton btnNewButton; 

    FeeStructure() {
       
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(300, 80, 900, 700);
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(null);

        
        JLabel heading = new JLabel("Fee Structure");
        heading.setBounds(50, 10, 400, 30);
        heading.setFont(new Font("Times New Roman", Font.BOLD, 30));
        contentPane.add(heading);

        
        JTable table = new JTable();

        
        try {
            Connect c = new Connect(); 
            ResultSet rs = c.s.executeQuery("SELECT * FROM fee");

            if (!rs.isBeforeFirst()) { 
                JOptionPane.showMessageDialog(null, "No data found in the database!");
                
                table.setModel(new DefaultTableModel(
                    new Object[][]{}, 
                    new String[]{"course", "semester1", "semester2", "semester3", "semester4", "semester5", "semester6", "semester7", "semester8"}
                ));
            } else {
                
                DefaultTableModel model = new DefaultTableModel(new String[]{
                    "course", "semester1", "semester2", "semester3", "semester4", "semester5", "semester6", "semester7", "semester8"}, 0);

                while (rs.next()) {
                    Object[] row = {
                        rs.getString("course"),
                        rs.getString("semester1"),
                        rs.getString("semester2"),
                        rs.getString("semester3"),
                        rs.getString("semester4"),
                        rs.getString("semester5"),
                        rs.getString("semester6"),
                        rs.getString("semester7"),
                        rs.getString("semester8")
                    };
                    model.addRow(row);
                }
                table.setModel(model);
            }

        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error fetching data from the database.");
        }

 
        JScrollPane jsp = new JScrollPane(table);
        jsp.setBounds(0, 61, 886, 532);
        contentPane.add(jsp);

       
        btnNewButton = new JButton("Back");
        btnNewButton.setBackground(Color.BLACK);
        btnNewButton.setForeground(Color.WHITE);
        btnNewButton.setFont(new Font("Times New Roman", Font.BOLD, 20));
        btnNewButton.setBounds(392, 611, 95, 25);
        btnNewButton.addActionListener(this);
        contentPane.add(btnNewButton);

        setVisible(true);
    }

    public static void main(String[] args) {
        new FeeStructure();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnNewButton) {
            setVisible(false); 
        }
    }
}
