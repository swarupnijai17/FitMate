package fitmate.dao;

import fitmate.database.DBConnection;
import fitmate.usersession.UserSession;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;


public class LoginDAO {

    public static boolean authenticate(String email, String password) {

        String sql =
        "SELECT * FROM users WHERE email = ? AND password = ?";

    try (Connection con = DBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setString(1, email);
        ps.setString(2, password);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {

            UserSession.userId = rs.getInt("user_id");
            UserSession.name = rs.getString("name");
            UserSession.goal = rs.getString("fitness_goal");
            UserSession.activityLevel = rs.getString("activity_level");
            UserSession.workoutDays = rs.getInt("workout_days");
            UserSession.weight = rs.getDouble("weight");
UserSession.height = rs.getDouble("height");
UserSession.age = rs.getInt("age");
UserSession.gender = rs.getString("gender");


            return true;
        }

        return false;

    } catch (Exception e) {
        e.printStackTrace();
        return false;
    }
    }
    
    public static fitmate.model.User getUserByEmail(String email) {

    fitmate.model.User user = null;

    try (java.sql.Connection conn = fitmate.database.DBConnection.getConnection();
         java.sql.PreparedStatement ps =
            conn.prepareStatement("SELECT * FROM users WHERE email=?")) {

        ps.setString(1, email);

        java.sql.ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            user = new fitmate.model.User();

            user.setUserId(rs.getInt("user_id"));
            user.setName(rs.getString("name"));
            user.setAge(rs.getInt("age"));
            user.setHeight(rs.getDouble("height"));
            user.setWeight(rs.getDouble("weight"));
            user.setGender(rs.getString("gender"));
            user.setActivityLevel(rs.getString("activity_level"));
            user.setFitnessGoal(rs.getString("fitness_goal"));
            user.setFoodPreference(rs.getString("food_preference"));
            user.setWorkoutDays(rs.getInt("workout_days"));
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return user;
}
}
