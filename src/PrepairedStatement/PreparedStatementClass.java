package PrepairedStatement;

import java.sql.SQLOutput;

public class PreparedStatementClass {

      public static void main(String[] args) throws SQLexception {

          Scanner input = new Scanner(System.in);

          System.out.print(" Please enter the Employees id: ");
          int id = input.nextInt();

          Connection connection = Utils.getConnection();

          String query = "SELECT * FROM employee WHERE emp_id = ?";

          PreparedStatement preparedStatement = connection.preparedStatement(query);

          preparedStatement.setInt(1, id);
          ResultSet resultSet = preparedStatement.executequery();

          while (resultSet.next()) {
              System.out.println(resultSet.getString("name"));

          }
      }
}
