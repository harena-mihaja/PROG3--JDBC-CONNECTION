import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DataBase {

    public Connection getConnection () throws SQLException {
        String url = "jdbc:postgresql://localhost:5432/myDb";
        String user = "postgres";
        String pass = "postgres";
        return DriverManager.getConnection(url, user, pass);
    }

}
