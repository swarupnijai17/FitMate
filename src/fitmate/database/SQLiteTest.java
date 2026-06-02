package fitmate.database;

import java.sql.Connection;

public class SQLiteTest {

    public static void main(String[] args) {
        try (Connection con = DBConnection.getConnection()) {
            System.out.println("SQLite connection successful!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
