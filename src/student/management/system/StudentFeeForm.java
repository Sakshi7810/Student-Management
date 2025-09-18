package student.management.system;

import javax.swing.*;
import javax.swing.border.EmptyBorder;

import java.awt.*;
import java.sql.*;
import java.awt.event.*;

public class StudentFeeForm extends JFrame implements ActionListener {
    JComboBox<String> cbcourse, cbbranch, cbsemester;
    JLabel labeltotal, labelfname;
    JButton update, pay, back;
	private JTextField textField;
	private JPanel contentPane;
	private JLabel lblNewLabel;
	private JComboBox<String> prn;

    StudentFeeForm() {
    	setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(300, 80, 900, 700);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);

        
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/fee.jpg"));
        Image i2 = i1.getImage().getScaledInstance(500, 300, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        contentPane.setLayout(null);
        JLabel image = new JLabel(i3);
        image.setFont(new Font("Tempus Sans ITC", Font.PLAIN, 15));
        image.setBounds(376, 129, 500, 300);
        getContentPane().add(image);

        
        JLabel heading = new JLabel("Search by PRN Number:");
        heading.setBounds(25, 86, 210, 20);
        heading.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        getContentPane().add(heading);
        
        prn = new JComboBox<>();
        prn.setBounds(245, 88, 149, 20);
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

       
        JLabel lblname = new JLabel("Name :");
        lblname.setBounds(35, 149, 150, 20);
        lblname.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        getContentPane().add(lblname);
         
        JLabel lblNewLabel_1 = new JLabel("");
        lblNewLabel_1.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        lblNewLabel_1.setBounds(200, 149, 150, 20);
        contentPane.add(lblNewLabel_1);
        
        JLabel lblNewLabel_2_2 = new JLabel(" Sur Name :");
        lblNewLabel_2_2.setBounds(25, 198, 150, 24);
		lblNewLabel_2_2.setFont(new Font("Times New Roman", Font.PLAIN, 20));
		getContentPane().add(lblNewLabel_2_2);
        
		JLabel lblNewLabel_2 = new JLabel("");
        lblNewLabel_2.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        lblNewLabel_2.setBounds(200, 198, 150, 21);
        contentPane.add(lblNewLabel_2);
        
        // Course Label and ComboBox
        JLabel lblcourse = new JLabel("Course :");
        lblcourse.setBounds(25, 264, 100, 20);
        lblcourse.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        getContentPane().add(lblcourse);

        String[] course = {"BTech", "MTech", "BCA", "MCA","Diploma" };
        cbcourse = new JComboBox<>(course);
        cbcourse.setFont(new Font("Times New Roman", Font.PLAIN, 15));
        cbcourse.setBounds(200, 261, 150, 25);
        cbcourse.setBackground(Color.WHITE);
        getContentPane().add(cbcourse);

        // Branch Label and ComboBox
        JLabel lblbranch = new JLabel("Branch :");
        lblbranch.setBounds(25, 328, 100, 20);
        lblbranch.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        getContentPane().add(lblbranch);

        String[] branch = {"Computer Science", "Information Technology", "Civil Engineering", "Electronics Engineering", "Artificial Intelligence ", "Electrical Engineering", "Mechnical Engineering"};
        cbbranch = new JComboBox<>(branch);
        cbbranch.setFont(new Font("Times New Roman", Font.PLAIN, 15));
        cbbranch.setBounds(195, 328, 150, 20);
        cbbranch.setBackground(Color.WHITE);
        getContentPane().add(cbbranch);

        // Semester Label and ComboBox
        JLabel lblsemester = new JLabel("Semester :");
        lblsemester.setBounds(25, 386, 100, 20);
        lblsemester.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        getContentPane().add(lblsemester);

        String[] semester = {"Semester1", "Semester2", "Semester3", "Semester4", "Semester5", "Semester6", "Semester7", "Semester8"};
        cbsemester = new JComboBox<>(semester);
        cbsemester.setFont(new Font("Times New Roman", Font.PLAIN, 15));
        cbsemester.setBounds(195, 388, 150, 18);
        cbsemester.setBackground(Color.WHITE);
        getContentPane().add(cbsemester);

        // Total Payable Label
        JLabel lbltotal = new JLabel("Total Payable :");
        lbltotal.setBounds(25, 433, 150, 20);
        lbltotal.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        getContentPane().add(lbltotal);

        labeltotal = new JLabel();
        labeltotal.setBounds(200, 433, 141, 20);
        labeltotal.setFont(new Font("Tahoma", Font.PLAIN, 16));
        getContentPane().add(labeltotal);

        // Update Button
        update = new JButton("Update");
        update.setBounds(25, 524, 100, 25);
        update.setFont(new Font("Times New Roman", Font.BOLD, 20));
        update.setBackground(Color.BLACK);
        update.setForeground(Color.WHITE);
        update.addActionListener(this);
        getContentPane().add(update);

        // Pay Button
        pay = new JButton("Pay Fee");
        pay.setBounds(154, 524, 130, 25);
        pay.setBackground(Color.BLACK);
        pay.setForeground(Color.WHITE);
        pay.setFont(new Font("Times New Roman", Font.BOLD, 20));
        pay.addActionListener(this);
        getContentPane().add(pay);

        // Back Button
        back = new JButton("Back");
        back.setBounds(318, 524, 100, 25);
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
        back.setFont(new Font("Times New Roman", Font.BOLD, 20));
        back.addActionListener(this);
        getContentPane().add(back);
        
        lblNewLabel = new JLabel("Student Fee Form");
        lblNewLabel.setBounds(290, 28, 251, 34);
        lblNewLabel.setFont(new Font("Times New Roman", Font.BOLD, 30));
        contentPane.add(lblNewLabel);
        
        
        prn.addItemListener(new ItemListener() {
            public void itemStateChanged(ItemEvent ie) {
                try {
                    Connect c = new Connect();
                    String query = "select * from students where prn='" + prn.getSelectedItem() + "'";
                    ResultSet rs = c.s.executeQuery(query);
                    if (rs.next()) {
                    	lblNewLabel_1.setText(rs.getString("firstname"));
                    	lblNewLabel_2.setText(rs.getString("surname"));
                        
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
        
        
        
        
        
        
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == update) {
            String course = (String) cbcourse.getSelectedItem();
            String semester = (String) cbsemester.getSelectedItem();
            try {
                Connect c = new Connect();
                ResultSet rs = c.s.executeQuery("SELECT * FROM fee WHERE course = '" + course + "'");
                if (rs.next()) {
                    labeltotal.setText(rs.getString(semester));
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else if (ae.getSource() == pay) {
            String prnVal = (String) prn.getSelectedItem();
            String course = (String) cbcourse.getSelectedItem();
            String branch = (String) cbbranch.getSelectedItem();
            String semester = (String) cbsemester.getSelectedItem();
            String total = labeltotal.getText();

            try {
                Connect c = new Connect();
                String query = "INSERT INTO collegefee VALUES('" + prnVal + "', '" + course + "', '" + branch + "', '" + semester + "', '" + total + "')";
                c.s.executeUpdate(query);
                JOptionPane.showMessageDialog(null, "College fee submitted successfully");
                setVisible(false);
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else {
            setVisible(false);
        }
    }

    public static void main(String[] args) {
        new StudentFeeForm();
    }
}
