package fitmate.dao;

import fitmate.database.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import fitmate.model.User;

public class UserDAO {

   public static int registerUser(
        String name,
        String email,
        String password,
        int age,
        String gender,
        double height,
        double weight,
        String activityLevel,
        String foodPreference,
        String fitnessGoal,
        int workoutDays) {

    String sql = "INSERT INTO users " +
            "(name, email, password, age, gender, height, weight, activity_level, food_preference, fitness_goal, workout_days) " +
            "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

    try (Connection con = DBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

        ps.setString(1, name);
        ps.setString(2, email);
        ps.setString(3, password);
        ps.setInt(4, age);
        ps.setString(5, gender);
        ps.setDouble(6, height);
        ps.setDouble(7, weight);
        ps.setString(8, activityLevel);
        ps.setString(9, foodPreference);
        ps.setString(10, fitnessGoal);
        ps.setInt(11, workoutDays);

        int rows = ps.executeUpdate();

        if (rows > 0) {
            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) {
                return rs.getInt(1); // 🔥 Return user_id
            }
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return -1;
}



public User getUserById(int userId) {

    String sql = "SELECT * FROM users WHERE user_id = ?";

    try (Connection conn = DBConnection.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {

        ps.setInt(1, userId);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {

            User user = new User();

            user.setUserId(rs.getInt("user_id"));
            user.setName(rs.getString("name"));
            user.setEmail(rs.getString("email"));
            user.setAge(rs.getInt("age"));
            user.setGender(rs.getString("gender"));
            user.setHeight(rs.getDouble("height"));
            user.setWeight(rs.getDouble("weight"));
            user.setActivityLevel(rs.getString("activity_level"));
            user.setFoodPreference(rs.getString("food_preference"));
            user.setFitnessGoal(rs.getString("fitness_goal"));
            user.setWorkoutDays(rs.getInt("workout_days"));

            return user;
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return null;
}


public void updateUser(User user) {
    try (Connection con = DBConnection.getConnection()) {

        String sql = "UPDATE users SET name=?, gender=?, age=?, height=?, weight=?, activity_level=?, fitness_goal=?, food_preference=?, workout_days=? WHERE user_id=?";

        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, user.getName());
        ps.setString(2, user.getGender());
        ps.setInt(3, user.getAge());
        ps.setDouble(4, user.getHeight());
        ps.setDouble(5, user.getWeight());
        ps.setString(6, user.getActivityLevel());
        ps.setString(7, user.getFitnessGoal());
        ps.setString(8, user.getFoodPreference());
        ps.setInt(9, user.getWorkoutDays());
        ps.setInt(10, user.getUserId());

        ps.executeUpdate();

    } catch (Exception e) {
        e.printStackTrace();
    }
}

}
