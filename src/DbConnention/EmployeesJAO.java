package EmployeesJAO

import utils.DbConnention;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class EmployeesJAO {
}
public void addEmployees(String empName, int age, Double salary, int deptId)throws SQLException {


    Connection connection = DBConnection.getCOnnection();

    String query = "INSERT INTO employees(name, age, salary, dept_id) VALUES(?,?,?,?)";

    PreparedStatement preparedStatement = connection.prepareStatement(query);

    preparedStatement.setString(1,empName);
    preparedStatement.setInt(2, age);
    preparedStatement.setDouble(3,salary);
    preparedStatement.setInt(4, deptId);
    int i = preparedStatement.executeUpdate();

    System.out.println("Employees added Successfull!");

}
}