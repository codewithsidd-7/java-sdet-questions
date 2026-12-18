import java.sql.*;

public class DbConnectionDemo {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/testdb";
        String user = "root";
        String pass = "password";
        String sql = "select name,lastname from employee where id =?";

        try (Connection con = DriverManager.getConnection(url, user, pass);
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, 23);
            ResultSet rs = ps.executeQuery();

            rs.next();   // moves the cursor to the first row
            System.out.println(rs.getString("name") + " " + rs.getString("lastname"));

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
