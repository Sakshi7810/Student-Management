package student.management.system;

import javax.swing.*;
import javax.swing.border.EmptyBorder;

import UserDo.userData;
import UserDo.userinfo;

import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.util.Date;

public class UpdateStudent extends JFrame implements ActionListener {

    private JPanel contentPane;
    private JLabel labelrollno, labelname, labelfname, labeldob, labelx, labelxii, labelaadhar, labelname_1;
    private JTextField tfaddress, tfphone, tfemail, tfcourse, tfbranch;
    private JButton submit, cancel;
    private JComboBox<String> prn;

    /**
     * Launch the application.
     */
    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    UpdateStudent frame = new UpdateStudent();
                    frame.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    /**
     * Create the frame.
     */
    public UpdateStudent() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(300, 80, 900, 700);
        contentPane = new JPanel();
        contentPane.setBackground(new Color(240, 240, 240));
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(null);

        
        JLabel heading = new JLabel("Update Student Details");
        heading.setBounds(299, 10, 318, 50);
        heading.setFont(new Font("Times New Roman", Font.BOLD, 30));
        contentPane.add(heading);

       
        JLabel label = new JLabel("Search by PRN Number :");
        label.setBounds(25, 77, 210, 20);
        label.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        contentPane.add(label);

        prn = new JComboBox<>();
        prn.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        prn.setBounds(245, 77, 174, 30);
        contentPane.add(prn);

        
        try {
            Connect c = new Connect();
            ResultSet rs = c.s.executeQuery("select prn from students");
            while (rs.next()) {
                prn.addItem(String.valueOf(rs.getInt("prn"))); 
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        
        JLabel lblname = new JLabel("First Name :");
        lblname.setBounds(50, 150, 100, 30);
        lblname.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        contentPane.add(lblname);

        labelname = new JLabel();
        labelname.setBounds(200, 150, 150, 30);
        labelname.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        contentPane.add(labelname);

        JLabel lblfname = new JLabel("Sur Name :");
        lblfname.setBounds(400, 150, 141, 30);
        lblfname.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        contentPane.add(lblfname);

        labelfname = new JLabel();
        labelfname.setBounds(600, 150, 150, 30);
        labelfname.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        contentPane.add(labelfname);

        JLabel lblrollno = new JLabel("PRN no :");
        lblrollno.setBounds(50, 252, 120, 30);
        lblrollno.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        contentPane.add(lblrollno);

        labelrollno = new JLabel();
        labelrollno.setBounds(200, 252, 150, 30);
        labelrollno.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        contentPane.add(labelrollno);

        JLabel lbldob = new JLabel("Date of Birth :");
        lbldob.setBounds(400, 200, 132, 30);
        lbldob.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        contentPane.add(lbldob);

        labeldob = new JLabel();
        labeldob.setBounds(600, 200, 150, 30);
        labeldob.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        contentPane.add(labeldob);

        JLabel lbladdress = new JLabel("Address :");
        lbladdress.setBounds(50, 300, 120, 30);
        lbladdress.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        contentPane.add(lbladdress);

        tfaddress = new JTextField();
        tfaddress.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        tfaddress.setBounds(200, 300, 150, 30);
        contentPane.add(tfaddress);

        JLabel lblphone = new JLabel("Phone :");
        lblphone.setBounds(400, 250, 132, 30);
        lblphone.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        contentPane.add(lblphone);

        tfphone = new JTextField();
        tfphone.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        tfphone.setBounds(600, 250, 150, 30);
        contentPane.add(tfphone);

        JLabel lblemail = new JLabel("Email Id :");
        lblemail.setBounds(50, 355, 125, 30);
        lblemail.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        contentPane.add(lblemail);

        tfemail = new JTextField();
        tfemail.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        tfemail.setBounds(200, 355, 150, 30);
        contentPane.add(tfemail);

        JLabel lblx = new JLabel("Class 10(%) :");
        lblx.setBounds(400, 300, 150, 30);
        lblx.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        contentPane.add(lblx);

        labelx = new JLabel();
        labelx.setBounds(600, 300, 150, 30);
        labelx.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        contentPane.add(labelx);

        JLabel lblxii = new JLabel("Class 12 (%)");
        lblxii.setBounds(50, 421, 150, 30);
        lblxii.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        contentPane.add(lblxii);

        labelxii = new JLabel();
        labelxii.setBounds(200, 421, 150, 30);
        labelxii.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        contentPane.add(labelxii);

        JLabel lblaadhar = new JLabel("Aadhar Number");
        lblaadhar.setBounds(400, 350, 200, 30);
        lblaadhar.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        contentPane.add(lblaadhar);

        labelaadhar = new JLabel();
        labelaadhar.setBounds(600, 350, 150, 30);
        labelaadhar.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        contentPane.add(labelaadhar);

        JLabel lblcourse = new JLabel("Course");
        lblcourse.setBounds(50, 490, 125, 30);
        lblcourse.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        contentPane.add(lblcourse);

        tfcourse = new JTextField();
        tfcourse.setBounds(200, 490, 150, 30);
        contentPane.add(tfcourse);

        JLabel lblbranch = new JLabel("Branch");
        lblbranch.setBounds(400, 400, 200, 30);
        lblbranch.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        contentPane.add(lblbranch);

        tfbranch = new JTextField();
        tfbranch.setBounds(600, 400, 150, 30);
        contentPane.add(tfbranch);

       
        JLabel lblMiddleName = new JLabel("Middle Name :");
        lblMiddleName.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        lblMiddleName.setBounds(50, 200, 125, 30);
        contentPane.add(lblMiddleName);

        labelname_1 = new JLabel();
        labelname_1.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        labelname_1.setBounds(200, 200, 150, 30);
        contentPane.add(labelname_1);

        
        prn.addItemListener(new ItemListener() {
            public void itemStateChanged(ItemEvent ie) {
                try {
                    Connect c = new Connect();
                    String query = "select * from students where prn='" + prn.getSelectedItem() + "'";
                    ResultSet rs = c.s.executeQuery(query);
                    if (rs.next()) {
                        labelname.setText(rs.getString("firstname"));
                        labelfname.setText(rs.getString("surname"));
                        labeldob.setText(rs.getString("sDate"));
                        tfaddress.setText(rs.getString("Address"));
                        tfphone.setText(rs.getString("phn"));
                        tfemail.setText(rs.getString("email"));
                        labelx.setText(rs.getString("class10"));
                        labelxii.setText(rs.getString("class12"));
                        labelaadhar.setText(rs.getString("Adhaar"));
                        labelrollno.setText(rs.getString("prn"));
                        tfcourse.setText(rs.getString("course"));
                        tfbranch.setText(rs.getString("branch"));
                        labelname_1.setText(rs.getString("middlename"));
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });

        
        submit = new JButton("Submit");
        submit.setForeground(Color.WHITE);
        submit.setBackground(new Color(0, 0, 0));
        submit.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        submit.setBounds(245, 550, 150, 30);
        submit.addActionListener(this);
        contentPane.add(submit);

        cancel = new JButton("Cancel");
        cancel.setForeground(Color.WHITE);
        cancel.setBackground(Color.BLACK);
        cancel.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        cancel.setBounds(504, 550, 150, 30);
        cancel.addActionListener(this);
        contentPane.add(cancel);
    }

   
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == submit) {
            try {
                
                String firstname = labelname.getText().trim();
                String middleName = labelname_1.getText().trim();
                String surname = labelfname.getText().trim();
                int prnValue = Integer.parseInt(labelrollno.getText().trim());
                String address = tfaddress.getText().trim();
                long phone = Long.parseLong(tfphone.getText().trim());
                String email = tfemail.getText().trim();
                float class10 = Float.parseFloat(labelx.getText().trim());
                float class12 = Float.parseFloat(labelxii.getText().trim());
                long aadhar = Long.parseLong(labelaadhar.getText().trim());
                String course = tfcourse.getText().trim();
                String branch = tfbranch.getText().trim();

                
                java.util.Date dob = new java.util.Date();  
                java.sql.Date sqlDate = new java.sql.Date(dob.getTime());

                
                userData data = new userinfo();
                data.insertStudents(firstname,middleName,surname,prn,address,phone,email,class10,class12,aadhar,sqlDate,course,branch);
                
                JOptionPane.showMessageDialog(null, "Student data updated successfully!");

            } catch (NumberFormatException nfe) {
                JOptionPane.showMessageDialog(null, "Invalid number format: " + nfe.getMessage());
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage());
            }
        } else if (ae.getSource() == cancel) {
            setVisible(false);  
        }
    }

            
       
    }



