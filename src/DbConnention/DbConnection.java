
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

    public class DBConnection {

        public static Connection getCOnnection(){

            Connection connection = null;
            try{
                connection = DriverManager.getConnection(
                        "jdbc:mysql://localhost:3306/jdbc", "root", "Anas@123"
                );
            } catch (SQLException e) {
                System.out.println("FIeld to connect with DB!");
            }

            return connection;
        }
    }
}
