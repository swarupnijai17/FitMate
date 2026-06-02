package fitmate.database;

import java.io.File;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DBConnection {

    private static final String DB_FOLDER =
            System.getProperty("user.home") + File.separator + "FitMate";

    private static final String DB_URL =
            "jdbc:sqlite:" + DB_FOLDER + File.separator + "fitmate.db";

    static {
        try {
            // Create folder if it doesn't exist
            File folder = new File(DB_FOLDER);
            if (!folder.exists()) {
                folder.mkdirs();
            }

            Class.forName("org.sqlite.JDBC");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

   public static synchronized Connection getConnection() throws SQLException {
       System.out.println(new java.io.File("C:/Users/BHARGAV NIJAI/FitMate/fitmate.db").exists());

    Connection conn = DriverManager.getConnection(DB_URL);
    
    
    System.out.println("DB PATH: " + DB_URL);
    Statement stmt = conn.createStatement();
    stmt.execute("PRAGMA busy_timeout = 5000");
    stmt.close();

    return conn;
}
   
}
