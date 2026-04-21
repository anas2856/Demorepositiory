package PrepairedStatement;

public class InsertNEWRecordUsingPrepareSt {

    public static void main(String[] args)throws SQLException  {

        System.out.print("Please enter the emp name : ");
        String name = input.nextLine();
        System.out.println();

        System.out.print("Please enter the emp salary : ");
        int salary = input.nextInt();
        System.out.println();

        System.out.print("Please Enter the dept id : ");
        int deptId= input.nextInt();
        System.out.println();

        Connention connection = Utils.getConnection();
        String query = "INSERT INTO employee(emp_id, name, salary, dept_id) VALUES(?,?,?,?)";

        PreparedStatement preparedStatement = connection.prepareStatement(query);

        preparedStatement.setInt(1, id);
        preparedStatement.setString(2,name);
        preparedStatement.setInt(3, salary);
        preparedStatement.setInt(4, deptId);

        int i = preparedStatement.executeUpdate();
        System.out.println(i);
    }
}
