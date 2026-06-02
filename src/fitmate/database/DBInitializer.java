package fitmate.database;

import java.sql.Connection;
import java.sql.Statement;

public class DBInitializer {

    public static void initialize() {

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement()) {

            // USERS TABLE
// TEMP DEBUG: drop and recreate users table
//st.execute("DROP TABLE IF EXISTS users");

String usersTable =
    "CREATE TABLE IF NOT EXISTS users ("
  + "user_id INTEGER PRIMARY KEY AUTOINCREMENT, "
  + "name TEXT NOT NULL, "
  + "email TEXT, "
  + "password TEXT, "
  + "age INTEGER, "
  + "gender TEXT, "
  + "height REAL, "
  + "weight REAL, "
  + "activity_level TEXT, "
  + "food_preference TEXT, "
  + "fitness_goal TEXT, "
  + "workout_days INTEGER, "
  + "created_at DATETIME DEFAULT CURRENT_TIMESTAMP"
  + ");";

st.execute(usersTable);


            // DAILY TRACKING TABLE
         String trackingTable = "CREATE TABLE IF NOT EXISTS daily_tracking ("
    + "user_id INTEGER,"
    + "track_date TEXT,"

    + "protein REAL DEFAULT 0,"
    + "carbs REAL DEFAULT 0,"
    + "fats REAL DEFAULT 0,"
    + "calories REAL DEFAULT 0,"

    + "water REAL DEFAULT 0,"
    + "sleep REAL DEFAULT 0,"

    + "workout_done INTEGER DEFAULT 0,"
    + "step_done INTEGER DEFAULT 0,"

    + "breakfast_done INTEGER DEFAULT 0,"
    + "lunch_done INTEGER DEFAULT 0,"
    + "dinner_done INTEGER DEFAULT 0,"
    + "snacks_done INTEGER DEFAULT 0,"

    + "calorie_target REAL DEFAULT 0,"
    + "protein_target REAL DEFAULT 0,"
    + "carbs_target REAL DEFAULT 0,"
    + "fats_target REAL DEFAULT 0,"

    + "PRIMARY KEY (user_id, track_date)"
    + ");";


            st.execute(trackingTable);
            
            
           String mealsTable = "CREATE TABLE IF NOT EXISTS meals_selected ("
    + "id INTEGER PRIMARY KEY AUTOINCREMENT, "
    + "user_id INTEGER, "
    + "meal_date TEXT, "
    + "meal_type TEXT, "
    + "meal_id INTEGER, "

    + "meal_name TEXT, "
    + "calories REAL, "
    + "protein REAL, "
    + "carbs REAL, "
    + "fats REAL, "

    + "is_locked INTEGER DEFAULT 1, "

    + "UNIQUE(user_id, meal_date, meal_type)"
    + ");";

st.execute(mealsTable);

            // EMAIL LOG TABLE
            String emailTable =
                    "CREATE TABLE IF NOT EXISTS email_log ("
                  + "email_id INTEGER PRIMARY KEY AUTOINCREMENT, "
                  + "user_id INTEGER, "
                  + "email TEXT, "
                  + "subject TEXT, "
                  + "status TEXT, "
                  + "created_at DATETIME DEFAULT CURRENT_TIMESTAMP"
                  + ");";

            st.execute(emailTable);

            System.out.println("✅ Database tables created / verified");

        } catch (Exception e) {
            e.printStackTrace();
        }
        
        String mealSelectionTable =
    "CREATE TABLE IF NOT EXISTS meal_selection (" +
    "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
    "user_id INTEGER NOT NULL, " +
    "date TEXT NOT NULL, " +
    "meal_type TEXT NOT NULL, " +
    "meal_id TEXT NOT NULL, " +
    "meal_name TEXT, " +
    "calories REAL, " +
    "protein REAL, " +
    "carbs REAL, " +
    "fats REAL, " +
    "is_locked INTEGER DEFAULT 1, " +
    "UNIQUE(user_id, date, meal_type)" +
    ");";
        
    }
}
