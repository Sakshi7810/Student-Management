package UserDo;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import javax.swing.JOptionPane;

public class fee {
	public void insertStudent(String course,String semester1,String semester2,String semester3,String semester4,String semester5,String semester6,String semester7,String semester8)
	 {
		String query="INSERT INTO fee (course,semester1,semester2,semester3,semester4,semester5,semester6,semester7,semester8) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
		try(Connection connection = user.getConnection()){
			PreparedStatement pstmt=connection.prepareStatement(query);
			pstmt.setString(1, course);       // Set firstname
			pstmt.setString(2, semester1);      // Set middleName
			pstmt.setString(3, semester2);         // Set surname
			pstmt.setString(4, semester3);                // Set PRN number (int)
			pstmt.setString(5,semester4 );         // Set address
			pstmt.setString(6, semester5);               // Set phone number (long)
			pstmt.setString(7, semester6);           // Set email
			pstmt.setString(8, semester7);          // Set class 10 percentage (Float)
			pstmt.setString(9, semester8);          // Set class 12 percentage (Float)
			
			
			int affectedRows=pstmt.executeUpdate();
			if(affectedRows>0) {
				JOptionPane.showInternalMessageDialog(null, "fee Added Successfully");
			}else {
				JOptionPane.showInternalMessageDialog(null, "fee not Added Successfully");

			}
			} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
