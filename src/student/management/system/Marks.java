package student.management.system;

import java.awt.EventQueue;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*;
import java.awt.Color;

public class Marks extends JFrame implements ActionListener {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private int prn; 
	private JLabel lblsemester;
	private JButton cancel;

   
    public Marks(int prn) {
        this.prn = prn;
        
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(300, 80, 900, 700);
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

        setContentPane(contentPane);
        contentPane.setLayout(null);

        JLabel lblNewLabel = new JLabel("Dr. J J Magdum College of Engineering");
        lblNewLabel.setBounds(194, 35, 519, 41);
        lblNewLabel.setFont(new Font("Times New Roman", Font.BOLD, 30));
        contentPane.add(lblNewLabel);

        JLabel lblNewLabel_1 = new JLabel("Result of Examination 2023-2024");
        lblNewLabel_1.setBounds(292, 110, 288, 28);
        lblNewLabel_1.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        contentPane.add(lblNewLabel_1);

        JLabel lblNewLabel_2 = new JLabel("PRN Number: " + prn);
        lblNewLabel_2.setBounds(227, 165, 300, 28);
        lblNewLabel_2.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        contentPane.add(lblNewLabel_2);

        JLabel lblNewLabel_4 = new JLabel();
        lblNewLabel_4.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        lblNewLabel_4.setBounds(237, 283, 300, 21);
        contentPane.add(lblNewLabel_4);

        JLabel lblNewLabel_5 = new JLabel();
        lblNewLabel_5.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        lblNewLabel_5.setBounds(237, 339, 300, 21);
        contentPane.add(lblNewLabel_5);

        JLabel lblNewLabel_6 = new JLabel();
        lblNewLabel_6.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        lblNewLabel_6.setBounds(237, 388, 300, 21);
        contentPane.add(lblNewLabel_6);

        JLabel lblNewLabel_7 = new JLabel();
        lblNewLabel_7.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        lblNewLabel_7.setBounds(237, 436, 300, 21);
        contentPane.add(lblNewLabel_7);

        JLabel lblNewLabel_8 = new JLabel();
        lblNewLabel_8.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        lblNewLabel_8.setBounds(237, 477, 300, 21);
        contentPane.add(lblNewLabel_8);
        
        JLabel lblNewLabel_3 = new JLabel("");
        lblNewLabel_3.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        lblNewLabel_3.setBounds(227, 219, 253, 21);
        contentPane.add(lblNewLabel_3);

        setVisible(true);

        
        try {
            Connect c = new Connect();
            ResultSet rs = c.s.executeQuery("SELECT * FROM subjects WHERE prn = " + prn);
            
            while (rs.next()) {
                lblNewLabel_4.setText("Subject 1: " + rs.getString("subject1"));
                lblNewLabel_5.setText("Subject 2: " + rs.getString("subject2"));
                lblNewLabel_6.setText("Subject 3: " + rs.getString("subject3"));
                lblNewLabel_7.setText("Subject 4: " + rs.getString("subject4"));
                lblNewLabel_8.setText("Subject 5: " + rs.getString("subject5"));
            } 
             ResultSet rs1 = c.s.executeQuery("SELECT * FROM mark WHERE prn = " + prn);
            
            while (rs1.next()) {
                lblNewLabel_4.setText(lblNewLabel_4.getText()+ " ---------- " +rs1.getString("marks1"));
                lblNewLabel_5.setText(lblNewLabel_5.getText()+ " ---------- " +rs1.getString("marks2"));
                lblNewLabel_6.setText(lblNewLabel_6.getText()+ " ---------- " +rs1.getString("marks3"));
                lblNewLabel_7.setText(lblNewLabel_7.getText()+ " ---------- " +rs1.getString("marks4"));
                lblNewLabel_8.setText(lblNewLabel_8.getText()+ " ---------- " +rs1.getString("marks5"));
                
                lblNewLabel_3.setText("Semester: "+rs1.getString("semester"));
                
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        cancel = new JButton("Cancel");
        cancel.setForeground(Color.WHITE);
        cancel.setBackground(Color.BLACK);
        cancel.setBounds(349, 588, 93, 30);
        cancel.setFont(new Font("Times New Roman", Font.BOLD, 20));
        cancel.addActionListener(this);
        contentPane.add(cancel);
        
        
    }
    public void actionPerformed(ActionEvent ae) {
    	setVisible(false);
    }
}
