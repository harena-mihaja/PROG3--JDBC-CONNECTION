import java.sql.Connection;
import java.sql.SQLException;

public class Main {
    public static void main(String[] args) {
        DataBase db = new DataBase();
        try {
            Connection con = db.getConnection();
            if (!con.isClosed())
                System.out.println("Connected successfully!");
            con.close();
            if(con.isClosed())
                System.out.println("Connection closed successfully!");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
