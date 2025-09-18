package student.management.system;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

import java.sql.*;
import net.proteanit.sql.DbUtils;
import java.awt.event.*;

public class ExaminationDetails extends JFrame implements ActionListener {

    JTextField search;
    JButton submit, cancel;
    JTable table;
	private Marks marks;
	private GraphicsConfiguration prn;
	

    ExaminationDetails() {
       
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(300, 80, 900, 700);

        
        JPanel contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        contentPane.setLayout(null);  
        setContentPane(contentPane);

        
        JLabel heading = new JLabel("Check Result");
        heading.setBounds(80, 15, 400, 50);
        heading.setFont(new Font("Tahoma", Font.BOLD, 24));
        contentPane.add(heading);

        search = new JTextField();
        search.setBounds(80, 90, 200, 30);
        search.setFont(new Font("Tahoma", Font.PLAIN, 18));
        contentPane.add(search);

       
        submit = new JButton("Result");
        submit.setBounds(300, 90, 120, 30);
        submit.setBackground(Color.BLACK);
        submit.setForeground(Color.WHITE);
        submit.addActionListener(this);
        submit.setFont(new Font("Tahoma", Font.BOLD, 15));
        contentPane.add(submit);

        
        cancel = new JButton("Back");
        cancel.setBounds(440, 90, 120, 30);
        cancel.setBackground(Color.BLACK);
        cancel.setForeground(Color.WHITE);
        cancel.addActionListener(this);
        cancel.setFont(new Font("Tahoma", Font.BOLD, 15));
        contentPane.add(cancel);

        
        table = new JTable();
        table.setFont(new Font("Tahoma", Font.PLAIN, 16));

        
        JScrollPane jsp = new JScrollPane(table);
        jsp.setBounds(0, 130, 886, 533);
        contentPane.add(jsp);

        
        fetchTableData();

        
        table.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent me) {
                int row = table.getSelectedRow();
                if (row >= 0) {
                    Object value = table.getModel().getValueAt(row, 4);
                    if (value != null) {
                        search.setText(value.toString());
                    } else {
                        search.setText("");
                    }
                }
            }
        });

        setVisible(true);
    }

    
    private void fetchTableData() {
        try {
            Connect c = new Connect(); 
            ResultSet rs = c.s.executeQuery("SELECT * FROM students");

            if (!rs.isBeforeFirst()) { 
                JOptionPane.showMessageDialog(null, "No data found in the database!");
            } else {
                
                DefaultTableModel model = new DefaultTableModel(new String[]{ "id","First Name", "Middle Name", "Surname", "PRN","Address","phn","email","class10","class12","Adhaar","mothername","sDate","course","branch"}, 0);
                
                while (rs.next()) {
                    int id = rs.getInt("id");
                    String firstName = rs.getString("firstname");
                    String middleName = rs.getString("middleName");
                    String surname = rs.getString("surname");
                    int prn = rs.getInt("prn");
                    String Address = rs.getString("Address");
                    long phn = rs.getLong("phn");
                    String email=rs.getString("email");
                    float class10 = rs.getFloat("class10");
                    float class12 = rs.getFloat("class12");
                    long Adhaar = rs.getLong("Adhaar");
                    String mothername=rs.getString("mothername");
                    Date sDate=rs.getDate("sDate");
                    String course = rs.getString("course");
                    String branch =rs.getString("branch");
                    
                    
                    model.addRow(new Object[]{ id,firstName, middleName, surname, prn,Address,phn,email,class10,class12,Adhaar,mothername,sDate,course,branch});
                }
                
                table.setModel(model); 
            }
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error fetching data from the database.");
        }
    }

      
    
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == submit) {
            setVisible(false);
            
            try {
            	int prn = Integer.parseInt(search.getText());
                marks = new Marks(prn);
                setVisible(true);
                
            } catch (Exception e) {
                e.printStackTrace();
            }
            setVisible(false);
        } else if (ae.getSource() == cancel) {
            setVisible(false); 
        }
    }

    public static void main(String[] args) {
        new ExaminationDetails();
    }
}
