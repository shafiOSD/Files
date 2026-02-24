import java.sql.*;

public class Customer{
    public static void main(String[] args) {
        String username = "root";
        String password = "";
        String url = "jdbc:mysql://localhost:3306/online_banking_management_system";
        
        Connection conn = null;
        Statement stmnt = null;
        ResultSet rs = null;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection(url, username, password);
            System.out.println("Connected!!!");
            stmnt = conn.createStatement();
            rs = stmnt.executeQuery("SELECT * FROM Customer");

            while (rs.next()) {
                System.out.println("Customer_ID: " + rs.getInt(1)+
                                 ", Phone_Number: " + rs.getString(2)+
                                 ", Name: " +rs.getString(3) +
                                 ", Address: "+ rs.getString(4)+
                                 ", email: "+rs.getString(5)+
                                 ", Date_Of_Birth: "+rs.getDate(6)+
                                 ", Transaction_ID: "+rs.getInt(7)
                         );
                System.out.println();
            }
        } 
        catch (ClassNotFoundException e) {
            System.err.println("JDBC Driver not found: " + e.getMessage());
        } 
        catch (SQLException e) {
            System.err.println("SQL Exception: " + e.getMessage());
        } 
        finally {
            try {
                if (rs != null) rs.close();
                if (stmnt != null) stmnt.close();
                if (conn != null) conn.close();
            } 
            catch (SQLException e) {
                System.err.println("Error closing resources: " + e.getMessage());
            }
    }
    }
} 

