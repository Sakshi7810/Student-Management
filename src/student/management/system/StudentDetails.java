package student.management.system;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

import java.awt.*;
import java.sql.*;
import java.util.Vector;
import java.awt.event.*;

public class StudentDetails extends JFrame implements ActionListener {
    JTable table;
    JButton search, print, update, add, cancel;
    private JPanel contentPane;
    JComboBox<String> prn; 
    
    StudentDetails() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(300, 80, 900, 700);
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(null);
        
        JLabel heading = new JLabel("Search by PRN Number:");
        heading.setBounds(25, 77, 210, 20);
        heading.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        contentPane.add(heading);
        
        prn = new JComboBox<>();
        prn.setBounds(270, 77, 149, 20);
        contentPane.add(prn);
        
        
        try {
            Connect c = new Connect();
            ResultSet rs = c.s.executeQuery("SELECT prn FROM students");
            while (rs.next()) {
                prn.addItem(String.valueOf(rs.getInt("prn"))); 
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        
        table = new JTable();
        JScrollPane jsp = new JScrollPane(table);
        jsp.setBounds(0, 153, 900, 547);
        contentPane.add(jsp);  
        
        loadTableData();
        
        search = new JButton("Search");
        search.setForeground(Color.WHITE);
        search.setBackground(Color.BLACK);
        search.setBounds(35, 113, 93, 30);
        search.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        search.addActionListener(this);
        contentPane.add(search);
        
        print = new JButton("Print");
        print.setBackground(Color.BLACK);
        print.setForeground(Color.WHITE);
        print.setBounds(169, 113, 93, 30);
        print.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        print.addActionListener(this);
        contentPane.add(print);
        
        cancel = new JButton("Cancel");
        cancel.setForeground(Color.WHITE);
        cancel.setBackground(Color.BLACK);
        cancel.setBounds(326, 113, 93, 30);
        cancel.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        cancel.addActionListener(this);
        contentPane.add(cancel);
        
        JLabel lblNewLabel = new JLabel("View Student Details");
        lblNewLabel.setBounds(350, 25, 232, 30);
        lblNewLabel.setFont(new Font("Times New Roman", Font.BOLD, 25));
        contentPane.add(lblNewLabel);
        
        setSize(900, 700);
        setLocation(300, 100);
        setVisible(true);
    }

    
    private void loadTableData() {
        try {
            Connect c = new Connect();
            ResultSet rs = c.s.executeQuery("SELECT * FROM students");
            
            DefaultTableModel model = buildTableModel(rs);
            table.setModel(model);  
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    
    public DefaultTableModel buildTableModel(ResultSet rs) throws SQLException {
        ResultSetMetaData metaData = rs.getMetaData();

        
        int columnCount = metaData.getColumnCount();
        Vector<String> columnNames = new Vector<>();
        for (int i = 1; i <= columnCount; i++) {
            columnNames.add(metaData.getColumnName(i));
        }

        
        Vector<Vector<Object>> data = new Vector<>();
        while (rs.next()) {
            Vector<Object> row = new Vector<>();
            for (int i = 1; i <= columnCount; i++) {
                row.add(rs.getObject(i));
            }
            data.add(row);
        }

        return new DefaultTableModel(data, columnNames);
    }
    
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == search) {
            if (prn.getSelectedItem() == null) {
                JOptionPane.showMessageDialog(null, "Please select a PRN number.");
                return;
            }

            
            int selectedPRN = Integer.parseInt((String) prn.getSelectedItem());
            String query = "SELECT * FROM students WHERE prn = " + selectedPRN;

            try {
                Connect c = new Connect();  
                ResultSet rs = c.s.executeQuery(query);
                
                
                if (rs.next()) {
                    rs.beforeFirst();  
                    table.setModel(buildTableModel(rs));  
                } else {
                    JOptionPane.showMessageDialog(null, "No matching data found.");
                    table.setModel(new DefaultTableModel()); 
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else if (ae.getSource() == print) {
            try {
                table.print();
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else if (ae.getSource() == add) {
            setVisible(false);
            new AddStudent();
        } else if (ae.getSource() == update) {
            setVisible(false);
            new UpdateStudent();
        } else {
            setVisible(false);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(StudentDetails::new);
    }
}


