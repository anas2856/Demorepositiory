package PrepairedStatement;

public class CreteStudent {

     public static void main (String [] arg) throws SQLException

         Connection connection = Practice.getConnection();

       String query = "CREATE TABLE Student (\n" +
               "id int pprimary key,\n" +
               "age int\n" +
               ")";
       Prepared
}
