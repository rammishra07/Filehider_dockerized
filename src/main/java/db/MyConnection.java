package db;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class MyConnection {
    static Connection connection = null;

    public static Connection getConnection() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection = DriverManager.getConnection(
                "jdbc:mysql://mysql:3306/fileHider?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC",
                "root",
                "Nimi@114"
            );
        } catch(ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        }

        if(connection != null) {
            System.out.println("Connected Successfully");
        }

        return connection;
    }

    public static void closeConnection() {
        if(connection != null) {
            try {
                connection.close();
            } catch(SQLException e) {
                e.printStackTrace();
            }
        }
    }
}
