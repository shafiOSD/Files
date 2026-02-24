import java.sql.*;

public class BankBranch{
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
            rs = stmnt.executeQuery("SELECT * FROM bank_branch");

            while (rs.next()) {
                System.out.println("Branch_ID: " + rs.getInt(1)+
                                 ", Branch_Name: " + rs.getString(2)+
                                 ", Location: " +rs.getString(3) +
                                 ", Account_ID: "+ rs.getInt(4)
                );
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
