import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class TestJDBC {

    public static void main(String[] args) throws Exception {

        // Load PostgreSQL JDBC driver
        Class.forName("org.postgresql.Driver");

        // Connect to PostgreSQL database
        Connection cx = DriverManager.getConnection(
                "jdbc:postgresql://localhost:5432/jdbc_demo",
                "postgres",
                "dia123"
        );

        // Create statement
        Statement st = cx.createStatement();

        // Execute query
        ResultSet rs = st.executeQuery("SELECT * FROM students");

        // Read result
        while (rs.next()) {
            String name = rs.getString("name");
            String email = rs.getString("email");
            System.out.println(name + " - " + email);
        }

        // Close everything
        rs.close();
        st.close();
        cx.close();
    }
}
