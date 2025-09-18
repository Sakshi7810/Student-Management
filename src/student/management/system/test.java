package student.management.system;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.*;
public class test {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/class";
        String user = "root";
        String password = "sakshi@7810";
                try {
String sql="select * from user";
            Connection connection = DriverManager.getConnection(url, user, password);
            PreparedStatement statement=connection.prepareStatement(sql);
            ResultSet set=statement.executeQuery();
while(set.next()){
System.out.println(set.getInt("id"));
}
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
