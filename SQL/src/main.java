import java.sql.*;
public class main {
    private static Connection connection;
    public static void main (String [] args) throws SQLException {
        try{
            Class.forName("com.mysql.jdbc.Driver");
            connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/test","root","password");
        }catch (Exception e){
            System.out.println(e);
        }
        connection.close();
    }
}
