package org.example.util;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;
public class DBConnUtil {
    public static Connection getConnection(Properties props) throws SQLException, ClassNotFoundException {
        String driver = props.getProperty("driver");
        String url = props.getProperty("url");
        String user = props.getProperty("username");
        String pass = props.getProperty("password");
        if(driver != null) Class.forName(driver);
        return DriverManager.getConnection(url, user, pass);
    }
}
