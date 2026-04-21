package PrepairedStatement;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class CreateConnection {

  public static Connection getconnection() throws SQLException {

      Connection connection = DriverManager.getConnection(

             "jdbc:mysql://localhost:3306/db","root", "Anas#2005"

              );
      return connection;

    }
}
