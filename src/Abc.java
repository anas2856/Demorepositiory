import java.sql.Connection;
import java.
import java.sql.ResultSet;


public class TypeSCROLLInsensitivity {

            public static void main (String [] args) throws  SQLException {
                Connection connection = Utils.getConnection();

                Statement statement = connection.createStatement(
                       Resultset.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY)
                );

String query = "SELECT * FROM employee";

ResultSet resultset = statement.executeQuery(query);

resultset.first();
                System.out.println(resultset.GetInt("emp_id"));
                System.out.println(resultset.getString("name"));


                resultSet.last();
                System.out.println(resultSet.GetString("name"));

                resultset.absolute(row: 3);
                System.out.println();


    }
}
