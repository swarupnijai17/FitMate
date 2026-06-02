package fitmate.dao;

import fitmate.database.DBConnection;
import java.sql.*;
import java.util.HashMap;
import java.util.Map;

public class MealSelectionDAO {

    public static void saveMealSelection(int userId, String mealType, int mealId) {
        String sql = "INSERT OR REPLACE INTO meals_selected(user_id, meal_date, meal_type, meal_id) VALUES (?, date('now'), ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ps.setString(2, mealType);
            ps.setInt(3, mealId);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static Map<String, Integer> getTodaySelections(int userId) {
        Map<String, Integer> map = new HashMap<>();

        String sql = "SELECT meal_type, meal_id FROM meals_selected WHERE user_id=? AND meal_date=date('now')";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                map.put(rs.getString("meal_type"), rs.getInt("meal_id"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return map;
    }

    public static boolean isMealsConfirmed(int userId) {
        String sql = "SELECT COUNT(*) FROM meals_selected WHERE user_id=? AND meal_date=date('now')";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getInt(1) >= 4; // breakfast, lunch, dinner, snacks
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }
    
    public static void saveFullMeal(int userId, String mealType, fitmate.model.MealOption meal) {

    String sql = "INSERT OR REPLACE INTO meals_selected " +
            "(user_id, meal_date, meal_type, meal_id, meal_name, calories, protein, carbs, fats, is_locked) " +
            "VALUES (?, date('now'), ?, ?, ?, ?, ?, ?, ?, 1)";

    try (Connection conn = DBConnection.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {

        ps.setInt(1, userId);
        ps.setString(2, mealType);
        ps.setInt(3,meal.getId()); // assuming id is String
        ps.setString(4, meal.getName());
        ps.setDouble(5, meal.getCalories());
        ps.setDouble(6, meal.getProtein());
        ps.setDouble(7, meal.getCarbs());
        ps.setDouble(8, meal.getFats());

        ps.executeUpdate();

    } catch (Exception e) {
        e.printStackTrace();
    }
}
    
    public static void saveFullDayMeals(int userId, java.util.List<fitmate.model.MealOption> meals) {

    for (fitmate.model.MealOption meal : meals) {
        saveFullMeal(userId, meal.getType(), meal);
    }
}
    
    public static java.util.List<fitmate.model.MealOption> getTodayFullMeals(int userId) {

    java.util.List<fitmate.model.MealOption> meals = new java.util.ArrayList<>();

    String sql = "SELECT * FROM meals_selected WHERE user_id=? AND meal_date=date('now')";

    try (Connection conn = DBConnection.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {

        ps.setInt(1, userId);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {

            fitmate.model.MealOption meal = new fitmate.model.MealOption(
            rs.getInt("meal_id"),                 // int id ✅
            rs.getString("meal_name"),            // name
            "",                                   // ingredients (not stored → keep empty)
            rs.getDouble("protein"),
            rs.getDouble("carbs"),
            rs.getDouble("fats"),
            rs.getString("meal_type"),
            rs.getDouble("calories")
            );

            meals.add(meal);
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return meals;
}
}