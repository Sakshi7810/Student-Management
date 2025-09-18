package student.management.system;

import java.awt.EventQueue;

import javax.swing.ImageIcon;
import java.awt.Image;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JMenuItem;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import java.awt.event.*;
import java.awt.Font;
import java.awt.Color;

public class Project extends JFrame implements ActionListener {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Project frame = new Project();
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
	public Project() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(0, 0, 1540, 825);
		contentPane = new JPanel();
//		contentPane.setToolTipText("New Information");
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		 JMenuBar menuBar = new JMenuBar();
	        setJMenuBar(menuBar);

	        // Create the "New Information" menu
	        JMenu mnFile = new JMenu("New Information    ");
	        mnFile.setForeground(Color.RED);
	        mnFile.setFont(new Font("Times New Roman", Font.BOLD, 20));
	        menuBar.add(mnFile);

	        

	        JMenuItem mntmOpen = new JMenuItem("New Student Information");
	        mntmOpen.setBackground(Color.WHITE);
	        mntmOpen.setFont(new Font("Times New Roman", Font.PLAIN, 15));
	        mntmOpen.addActionListener(this);
	        mnFile.add(mntmOpen);

	        

	        // Create the "Details" menu
	        JMenu mnEdit = new JMenu("View Details  ");
	        mnEdit.setForeground(Color.RED);
	        mnEdit.setFont(new Font("Times New Roman", Font.BOLD, 20));
	        menuBar.add(mnEdit);

	        // Add menu items to "view student details" menu
	        JMenuItem mntmCut = new JMenuItem("View Student Details");
	        mntmCut.setBackground(Color.WHITE);
	        mntmCut.setFont(new Font("Times New Roman",  Font.PLAIN, 15));
	        mntmCut.addActionListener(this);
	        mnEdit.add(mntmCut);

//	       
//	        JMenu mnLeave= new JMenu("Delete Student Info  ");
//	        mnLeave.setForeground(Color.RED);
//	        mnLeave.setFont(new Font("Times New Roman", Font.BOLD, 20));
//	        menuBar.add(mnLeave);

	      
	        // Create the "Exam" menu
	        JMenu mnexam = new JMenu("Examination  ");
	        mnexam .setForeground(Color.RED);
	        mnexam .setFont(new Font("Times New Roman", Font.BOLD, 20));
	        mnexam.addActionListener(this);
	        menuBar.add(mnexam );

	        // Add menu items to "examination result" menu
	        JMenuItem mntmExamination = new JMenuItem("Examination Result");
	        mntmExamination.setFont(new Font("Times New Roman",  Font.PLAIN, 15));
	        mntmExamination.addActionListener(this);
	        mnexam .add(mntmExamination);
	        
	        JMenuItem mntmEntermarks = new JMenuItem("Enter Marks");
	        mntmEntermarks.setFont(new Font("Times New Roman",  Font.PLAIN, 15));
	        mntmEntermarks.addActionListener(this);
	        mnexam .add(mntmEntermarks);
	        
		 
	        // Create the "updateinfo" menu
	        JMenu mnUpdateInfo = new JMenu("UpdateInfo  ");
	        mnUpdateInfo .setForeground(Color.RED);
	        mnUpdateInfo.setFont(new Font("Times New Roman", Font.BOLD, 20));
	        menuBar.add(mnUpdateInfo );

	        
	        JMenuItem mntmupdatestudentinfo = new JMenuItem("Update Student Details");
	        mntmupdatestudentinfo.setFont(new Font("Times New Roman",  Font.PLAIN, 15));
	        mntmupdatestudentinfo.addActionListener(this);
	        mnUpdateInfo.add(mntmupdatestudentinfo);
	        
	        // Create the "Fee" menu
	        JMenu mnFee = new JMenu("Fee Details  ");
	        mnFee .setForeground(Color.RED);
	        mnFee.setFont(new Font("Times New Roman", Font.BOLD, 20));
	        menuBar.add(mnFee);

	       
	        JMenuItem mntmFeestructure = new JMenuItem("Fee Structure");
	        mntmFeestructure.setFont(new Font("Times New Roman",  Font.PLAIN, 15));
	        mntmFeestructure.addActionListener(this);
	        mnFee .add(mntmFeestructure);
	        
	        JMenuItem mntmFeeForm = new JMenuItem("Student Fee Form");
	        mntmFeeForm.setFont(new Font("Times New Roman",  Font.PLAIN, 15));
	        mntmFeeForm.addActionListener(this);
	        mnFee.add(mntmFeeForm);
	        

	        JMenu mnUtility = new JMenu("Utility  ");
	        mnUtility .setForeground(Color.RED);
	        mnUtility.setFont(new Font("Times New Roman", Font.BOLD, 20));
	        menuBar.add(mnUtility);

	        
	        JMenuItem mntmnotepad = new JMenuItem("Notepad");
	        mntmnotepad.setFont(new Font("Times New Roman",  Font.PLAIN, 15));
	        mntmnotepad.addActionListener(this);
	        mnUtility .add(mntmnotepad);
	        
	        JMenuItem mntmcal = new JMenuItem("Calculator");
	        mntmcal.setFont(new Font("Times New Roman",  Font.PLAIN, 15));
	        mntmcal.addActionListener(this);
	        mnUtility.add(mntmcal);

	     
	        JMenu mnExit = new JMenu("Exit");
	        mnExit .setForeground(Color.RED);
	        mnExit.setFont(new Font("Times New Roman", Font.BOLD, 20));
	        menuBar.add(mnExit);

	        
	        JMenuItem mntmexit = new JMenuItem("Exit");
	        mntmexit.setFont(new Font("Times New Roman",  Font.PLAIN, 15));
	        mntmexit.addActionListener(this);
	        mnExit .add(mntmexit);
	        
	        
		ImageIcon i1 = new ImageIcon("C:\\Users\\Sakshi\\eclipse-workspace\\Student.management.system\\icons\\Campus View of Dr JJ Magdum College of Engineering Jaysingpur_Campus-View.jpg");

		 Image img = i1.getImage();
	        Image scaledImg = img.getScaledInstance(1540, 800, Image.SCALE_SMOOTH); 
	        
	        ImageIcon scaledIcon = new ImageIcon(scaledImg);
	        JLabel image = new JLabel(scaledIcon);
        image.setBounds(0, 0, 1540, 800);  
        contentPane.add(image);
        
	}
	
	@Override
	
	public void actionPerformed(ActionEvent e) {
	    String command = e.getActionCommand();
	    
	    if (command.equals("Exit")) {
	        setVisible(false); 
	    } else if (command.equals("Calculator")) {
	        try {
	            Runtime.getRuntime().exec("calc.exe");  
	        } catch (Exception ex) {
	            ex.printStackTrace();
	        }
	    } else if (command.equals("Notepad")) {
	        try {
	            Runtime.getRuntime().exec("notepad.exe"); 
	        } catch (Exception ex) {
	            ex.printStackTrace();
	        }
	    } else if (command.equals("Enter Marks")) {
	        new EnterMarks().setVisible(true);
	    }
	        else if (command.equals("Examination Result")) {
		        new  ExaminationDetails().setVisible(true);
		       
	    } else if (command.equals("New Student Information")) {
	        new  AddStudent().setVisible(true);  
	    }
	    else if (command.equals("View Student Details")) {
	        new  StudentDetails().setVisible(true);
	    }
	    
	    else if (command.equals("Update Student Details")) {
	        new  UpdateStudent().setVisible(true);
	    }
	    else if (command.equals("Fee Structure")) {
	        new  FeeStructure().setVisible(true);
	    }
	    else if (command.equals("Student Fee Form")) {
	        new  StudentFeeForm().setVisible(true);
	    }
	}

}

	    	  
	    	  
	    	  
	    	  
	    	  
	       
