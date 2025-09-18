package student.management.system;

import java.awt.EventQueue;

import javax.swing.JFrame;
//import javax.swing.JPanel;
import java.sql.Connection;
import java.sql.DriverManager;
//import javax.swing.border.EmptyBorder;
//import java.sql.*;
//import java.sql.Conncetion;

import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.SQLException;
public class Connect extends JFrame {

	private static final long serialVersionUID = 1L;
//	private JPanel contentPane;

	/**
	 * Launch the application.
	 */ public Connection c;
     public Statement s;
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Connect frame = new Connect();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	
	      

	    
	public Connect() {
		
		 
			try {
				Class.forName("com.mysql.cj.jdbc.Driver");
				c= DriverManager.getConnection("jdbc:mysql://localhost:3306/studentmanagementsystem","root","sakshi@7810");
				s= c.createStatement();
			} catch (Exception e) {
				e.printStackTrace();
				
			}
		}
	 
	public ResultSet executeQuery(String query) throws SQLException {
		  return s.executeQuery(query);
	}





	public void close() {
		// TODO Auto-generated method stub
		
	}

}