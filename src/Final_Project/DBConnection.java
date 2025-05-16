package Final_Project;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    public static Connection getConnection() throws SQLException {
        try {
            String DB_Driver = "com.mysql.cj.jdbc.Driver";
            Class.forName(DB_Driver);
            String url = "jdbc:mysql://localhost:3306/library_management_system";
            String username = "root";
            String password = "root";

            return DriverManager.getConnection(url, username, password);
        }
        catch (Exception e){
            e.printStackTrace();
            return null;
        }

    }

}