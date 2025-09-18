package UserDo;

import java.sql.Date;

import javax.swing.JComboBox;

public interface userData {
	public void insertStudent(String firstname,String middleName,String surname,int prn,String Address,long phn,String email,Float class10,Float class12,long Adhaar,String mothername,Date sDate,String cmb,String cmb1);

	public void insertStudents(String firstname, String middleName, String surname, JComboBox<String> prn,
			String address, long phone, String email, float class10, float class12, long aadhar, Date sqlDate,
			String course, String branch);

	

}
