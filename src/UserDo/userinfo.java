package UserDo;

import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import javax.swing.JComboBox;
import javax.swing.JOptionPane;

import java.sql.Connection;

public class userinfo implements userData {
public void insertStudent(String firstname,String middleName,String surname,int prn,String Address,long phn,String email,Float class10,Float class12,long Adhaar,String mothername,Date sDate,String cmb,String cmb1)
 {
	String query="INSERT INTO students (firstname, middleName, surname, prn, Address, phn, email, class10, class12, Adhaar, mothername, sDate, course, branch) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
	try(Connection connection = user.getConnection()){
		PreparedStatement pstmt=connection.prepareStatement(query);
		pstmt.setString(1, firstname);       // Set firstname
		pstmt.setString(2, middleName);      // Set middleName
		pstmt.setString(3, surname);         // Set surname
		pstmt.setInt(4, prn);                // Set PRN number (int)
		pstmt.setString(5, Address);         // Set address
		pstmt.setLong(6, phn);               // Set phone number (long)
		pstmt.setString(7, email);           // Set email
		pstmt.setFloat(8, class10);          // Set class 10 percentage (Float)
		pstmt.setFloat(9, class12);          // Set class 12 percentage (Float)
		pstmt.setLong(10, Adhaar);           // Set Aadhar number (long)
		pstmt.setString(11, mothername);     // Set mothername
		pstmt.setDate(12, new java.sql.Date(sDate.getTime()));  // Set date of birth (java.sql.Date)
		pstmt.setString(13, cmb);            // Set course (String from JComboBox)
		pstmt.setString(14, cmb1); 
		
		int affectedRows=pstmt.executeUpdate();
		if(affectedRows>0) {
			JOptionPane.showInternalMessageDialog(null, "Student Added Successfully");
		}else {
			JOptionPane.showInternalMessageDialog(null, "Student not Added Successfully");

		}
		} catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
}

@Override
public void insertStudents(String firstname, String middleName, String surname, JComboBox<String> prn, String address,
		long phone, String email, float class10, float class12, long aadhar, Date sqlDate, String course,
		String branch) {
	// TODO Auto-generated method stub
	
}
}
