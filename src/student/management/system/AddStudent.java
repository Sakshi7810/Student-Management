package student.management.system;

import java.awt.Color;
import java.awt.Component;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

//import java.util.Random;
import com.toedter.calendar.JDateChooser;

import javax.swing.JTextField;
import javax.swing.JComboBox;

import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;


import UserDo.userData;
import UserDo.userinfo;


public class AddStudent extends JFrame implements ActionListener {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField textField;
	private JTextField textField50;

	/**
	 * Launch the application.
	 */

	private JTextField textField_1;
	private JTextField textField_2;
	private JTextField textField_3;
	private JTextField textField_4;
	private JTextField textField_5;
	private JTextField textField_6;
	private JTextField textField_7;
	
	private JTextField textField_8;
	private JTextField textField_9;
	private Object msg;
	
	
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					AddStudent frame = new AddStudent();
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
	public AddStudent() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(300, 80, 900, 700);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("New Student Details");
		lblNewLabel.setFont(new Font("Times New Roman", Font.BOLD, 30));
		lblNewLabel.setBounds(309, 34, 276, 35);
		contentPane.add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("First Name :");
		lblNewLabel_1.setFont(new Font("Times New Roman", Font.PLAIN, 20));
		lblNewLabel_1.setBounds(61, 122, 106, 24);
		contentPane.add(lblNewLabel_1);
		
		
		
		textField50 = new JTextField();
		textField50.setFont(new Font("Times New Roman", Font.PLAIN, 20));
		textField50.setBounds(657, 187, 135, 24);
		contentPane.add(textField50);
		textField50.setColumns(10);
		
		
		 

		
		JLabel lblNewLabel_2 = new JLabel("Mother Name :");
		lblNewLabel_2.setFont(new Font("Times New Roman", Font.PLAIN, 20));
		lblNewLabel_2.setBounds(446, 187, 125, 24);
		contentPane.add(lblNewLabel_2);
		
		textField = new JTextField();
		textField.setFont(new Font("Times New Roman", Font.PLAIN, 20));
		textField.setBounds(214, 122, 135, 24);
		contentPane.add(textField);
		textField.setColumns(10);
		 
		
		JLabel lblNewLabel_3 = new JLabel("PRN No :");
		lblNewLabel_3.setFont(new Font("Times New Roman", Font.PLAIN, 20));
		lblNewLabel_3.setBounds(79, 254, 81, 24);
		contentPane.add(lblNewLabel_3);
		
		textField_1 = new JTextField();
		textField_1.setFont(new Font("Times New Roman", Font.PLAIN, 20));
		textField_1.setColumns(10);
		textField_1.setBounds(214, 254, 135, 24);
		contentPane.add(textField_1);
		
		
		
		textField_1.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                String text = textField_1.getText();
                try {
                    // Try to parse the text as an integer
                    Integer.parseInt(text);
                } catch (NumberFormatException ex) {
                    // Show error message if input is not an integer
                    JOptionPane.showMessageDialog(null, "Please enter a valid integer!", "Invalid Input", JOptionPane.ERROR_MESSAGE);
                    // Clear the text field
                    textField_1.setText("");
                }
            }
        });
		
		JLabel lblNewLabel_2_1 = new JLabel("Date of Birth :");
		lblNewLabel_2_1.setFont(new Font("Times New Roman", Font.PLAIN, 20));
		lblNewLabel_2_1.setBounds(446, 254, 117, 24);
		contentPane.add(lblNewLabel_2_1);
		
		JDateChooser dateChooser = new JDateChooser();
		dateChooser.setBounds(657, 254, 135, 24);
		contentPane.add(dateChooser);
		
		JLabel lblNewLabel_3_1 = new JLabel("Address :");
		lblNewLabel_3_1.setFont(new Font("Times New Roman", Font.PLAIN, 20));
		lblNewLabel_3_1.setBounds(79, 313, 81, 24);
		contentPane.add(lblNewLabel_3_1);
		
		textField_2 = new JTextField();
		textField_2.setFont(new Font("Times New Roman", Font.PLAIN, 20));
		textField_2.setColumns(10);
		textField_2.setBounds(214, 313, 135, 24);
		contentPane.add(textField_2);
		
		JLabel lblNewLabel_2_1_1 = new JLabel("Phone No :");
		lblNewLabel_2_1_1.setFont(new Font("Times New Roman", Font.PLAIN, 20));
		lblNewLabel_2_1_1.setBounds(446, 313, 117, 24);
		contentPane.add(lblNewLabel_2_1_1);
		
		textField_3 = new JTextField();
		textField_3.setFont(new Font("Times New Roman", Font.PLAIN, 20));
		textField_3.setColumns(10);
		textField_3.setBounds(657, 313, 135, 24);
		contentPane.add(textField_3);
		
		JLabel lblNewLabel_3_1_1 = new JLabel("Email ID :");
		lblNewLabel_3_1_1.setFont(new Font("Times New Roman", Font.PLAIN, 20));
		lblNewLabel_3_1_1.setBounds(79, 373, 88, 24);
		contentPane.add(lblNewLabel_3_1_1);
		
		textField_4 = new JTextField();
		textField_4.setFont(new Font("Times New Roman", Font.PLAIN, 20));
		textField_4.setColumns(10);
		textField_4.setBounds(214, 373, 135, 24);
		contentPane.add(textField_4);
		
		JLabel lblNewLabel_2_1_1_1 = new JLabel("Class 10 % :");
		lblNewLabel_2_1_1_1.setFont(new Font("Times New Roman", Font.PLAIN, 20));
		lblNewLabel_2_1_1_1.setBounds(446, 373, 117, 24);
		contentPane.add(lblNewLabel_2_1_1_1);
		
		textField_5 = new JTextField();
		textField_5.setFont(new Font("Times New Roman", Font.PLAIN, 20));
		textField_5.setColumns(10);
		textField_5.setBounds(657, 373, 135, 24);
		contentPane.add(textField_5);
		
		JLabel lblNewLabel_3_1_1_1 = new JLabel("Class 12 % :");
		lblNewLabel_3_1_1_1.setFont(new Font("Times New Roman", Font.PLAIN, 20));
		lblNewLabel_3_1_1_1.setBounds(79, 430, 106, 24);
		contentPane.add(lblNewLabel_3_1_1_1);
		
		textField_6 = new JTextField();
		textField_6.setFont(new Font("Times New Roman", Font.PLAIN, 20));
		textField_6.setColumns(10);
		textField_6.setBounds(214, 430, 135, 24);
		contentPane.add(textField_6);
		
		JLabel lblNewLabel_2_1_1_1_1 = new JLabel("Aadhar Number :");
		lblNewLabel_2_1_1_1_1.setFont(new Font("Times New Roman", Font.PLAIN, 20));
		lblNewLabel_2_1_1_1_1.setBounds(439, 430, 146, 24);
		contentPane.add(lblNewLabel_2_1_1_1_1);
		
		textField_7 = new JTextField();
		textField_7.setFont(new Font("Times New Roman", Font.PLAIN, 20));
		textField_7.setColumns(10);
		textField_7.setBounds(657, 430, 135, 24);
		contentPane.add(textField_7);
		
		JLabel lblNewLabel_3_1_1_1_1 = new JLabel("Course :");
		lblNewLabel_3_1_1_1_1.setFont(new Font("Times New Roman", Font.PLAIN, 20));
		lblNewLabel_3_1_1_1_1.setBounds(79, 491, 88, 24);
		contentPane.add(lblNewLabel_3_1_1_1_1);
		
		@SuppressWarnings("rawtypes")
		JComboBox comboBox = new JComboBox();
		comboBox.setModel(new DefaultComboBoxModel(new String[] {"B.Tech", "M.Tech", "MCA", "BCA", "Diploma"}));
		comboBox.setBounds(214, 493, 135, 24);
		contentPane.add(comboBox);
		
		JComboBox comboBox_1 = new JComboBox();
		comboBox_1.setModel(new DefaultComboBoxModel(new String[] {"Computer Science", "Information Technology", "Civil Engineering", "Electronics Engineering", "Artificial Intelligence ", "Electrical Engineering", "Mechnical Engineering"}));
		comboBox_1.setBounds(656, 493, 174, 24);
		contentPane.add(comboBox_1);
		
		JLabel lblNewLabel_2_1_1_1_1_1 = new JLabel("Branch :");
		lblNewLabel_2_1_1_1_1_1.setFont(new Font("Times New Roman", Font.PLAIN, 20));
		lblNewLabel_2_1_1_1_1_1.setBounds(457, 491, 106, 24);
		contentPane.add(lblNewLabel_2_1_1_1_1_1);
		
		JButton btnNewButton = new JButton("Submit");
		btnNewButton.setForeground(new Color(255, 255, 255));
		btnNewButton.setBackground(Color.BLACK);
		btnNewButton.setFont(new Font("Times New Roman", Font.BOLD, 20));
		btnNewButton.setBounds(302, 568, 106, 33);
		btnNewButton.addActionListener(this);
		contentPane.add(btnNewButton);
		
		



		
		JButton btnNewButton_1 = new JButton("Cancel");
		btnNewButton_1.setBackground(Color.BLACK);
		btnNewButton_1.setForeground(new Color(255, 255, 255));
		btnNewButton_1.setFont(new Font("Times New Roman", Font.BOLD, 20));
		btnNewButton_1.setBounds(479, 568, 106, 33);
		btnNewButton_1.addActionListener(this);
		btnNewButton_1.addActionListener(new ActionListener() {
		    @Override
		    public void actionPerformed(ActionEvent e) {
		        
		        dispose();
		    }
		});

		contentPane.add(btnNewButton_1);
		
		JLabel lblNewLabel_2_2 = new JLabel(" Sur Name :");
		lblNewLabel_2_2.setFont(new Font("Times New Roman", Font.PLAIN, 20));
		lblNewLabel_2_2.setBounds(446, 122, 117, 24);
		contentPane.add(lblNewLabel_2_2);
		
		textField_8 = new JTextField();
		textField_8.setFont(new Font("Times New Roman", Font.PLAIN, 20));
		textField_8.setColumns(10);
		textField_8.setBounds(657, 127, 135, 24);
		contentPane.add(textField_8);
		
		JLabel lblNewLabel_1_1 = new JLabel("Middle Name :");
		lblNewLabel_1_1.setFont(new Font("Times New Roman", Font.PLAIN, 20));
		lblNewLabel_1_1.setBounds(61, 181, 125, 24);
		contentPane.add(lblNewLabel_1_1);
		
		textField_9 = new JTextField();
		textField_9.setFont(new Font("Times New Roman", Font.PLAIN, 20));
		textField_9.setColumns(10);
		textField_9.setBounds(214, 181, 135, 24);
		contentPane.add(textField_9);
		
		
		btnNewButton.addActionListener(new ActionListener() {
			private static userData data=new userinfo();
		    @Override
		    public void actionPerformed(ActionEvent e) {
		    	try {
		    	    // Retrieve values from the form
		    	    String firstname = textField.getText().trim();                
		    	    String middleName = textField_9.getText().trim();        
		    	    String surname = textField_8.getText().trim();           
		    	    int prn = Integer.parseInt(textField_1.getText().trim());            
		    	    String address = textField_2.getText().trim();           
		    	    long phone = Long.parseLong(textField_3.getText().trim());          
		    	    String email = textField_4.getText().trim();             
		    	    float class10 = Float.parseFloat(textField_5.getText().trim());        
		    	    float class12 = Float.parseFloat(textField_6.getText().trim());        
		    	    long aadharStr = Long.parseLong(textField_7.getText().trim());         
		    	    String motherName = textField50.getText().trim();       
		    	    java.util.Date dd=dateChooser.getDate();
		    	    java.sql.Date sqlDate=new java.sql.Date(dd.getTime());
		    	    
		    	    String selectedCourse = (String) comboBox.getSelectedItem();
		            String selectedBranch = (String) comboBox_1.getSelectedItem();

		    	   
		            data.insertStudent(firstname,middleName,surname,prn,address,phone,email,class10,class12,aadharStr,motherName,sqlDate,selectedCourse,selectedBranch);
		    	    

		    	    

		    	} catch (NumberFormatException nfe) {
		    	    nfe.printStackTrace();
		    	    JOptionPane.showMessageDialog(null, "Error: " + nfe.getMessage());
		    	} catch (Exception ex) {
		    	    ex.printStackTrace();
		    	    JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage());
		    	}
		    }
          
		});

		
		
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		 
	    
		
	}

	
	
}
