package fitmate.dao;

import fitmate.database.DBConnection;
import fitmate.model.DailyData;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class DailyTrackingDAO {

public static DailyData getTodayData(int userId) {

    String sql = "SELECT * FROM daily_tracking WHERE user_id = ? AND track_date = ?";

    try (Connection conn = DBConnection.getConnection();
     PreparedStatement ps = conn.prepareStatement(sql)) {

        String today = java.time.LocalDate.now().toString();

        System.out.println("Java thinks today is: " + today);

        ps.setInt(1, userId);
        ps.setString(2, today);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {

            DailyData data = new DailyData();
            

            data.setProtein(rs.getDouble("protein"));
            data.setCarbs(rs.getDouble("carbs"));
            data.setFats(rs.getDouble("fats"));
            data.setCalories(rs.getDouble("calories"));
            data.setWater(rs.getDouble("water"));
            data.setSleep(rs.getDouble("sleep"));
            data.setWorkoutDone(rs.getInt("workout_done") == 1);
            data.setCalorieTarget(rs.getDouble("calorie_target"));
data.setProteinTarget(rs.getDouble("protein_target"));
data.setCarbsTarget(rs.getDouble("carbs_target"));
data.setFatsTarget(rs.getDouble("fats_target"));


            return data;
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return null;
}

public static void upsertTodayTargets(int userId,
                                      double proteinTarget,
                                      double carbsTarget,
                                      double fatsTarget,
                                      double calorieTarget) {

    String today = java.time.LocalDate.now().toString();

    String sql =
    "INSERT INTO daily_tracking " +
    "(user_id, track_date, protein, carbs, fats, calories, water, sleep, workout_done, " +
    "protein_target, carbs_target, fats_target, calorie_target) " +
    "VALUES (?, ?, 0, 0, 0, 0, 0, 0, 0, ?, ?, ?, ?) " +
    "ON CONFLICT(user_id, track_date) DO UPDATE SET " +
    "protein_target = excluded.protein_target, " +
    "carbs_target = excluded.carbs_target, " +
    "fats_target = excluded.fats_target, " +
    "calorie_target = excluded.calorie_target;";


    try (Connection con = DBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setInt(1, userId);
        ps.setString(2, today);
        ps.setDouble(3, proteinTarget);
        ps.setDouble(4, carbsTarget);
        ps.setDouble(5, fatsTarget);
        ps.setDouble(6, calorieTarget);

        ps.executeUpdate();

    } catch (Exception e) {
        e.printStackTrace();
    }
}

public static void addMealToToday(
        int userId,
        double carbs,
        double fats
) {

    String sql =
        "UPDATE daily_tracking " +
        "SET carbs = carbs + ?, " +
        "fats = fats + ?, " +
        "calories = (protein * 4) + ((carbs + ?) * 4) + ((fats + ?) * 9) " +
        "WHERE user_id = ? " +
        "AND track_date = ?";

    try (Connection con = DBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setDouble(1, carbs);
        ps.setDouble(2, fats);
        ps.setDouble(3, carbs);
        ps.setDouble(4, fats);
        ps.setInt(5, userId);
        ps.setString(6, java.time.LocalDate.now().toString());

        ps.executeUpdate();

    } catch (Exception e) {
        e.printStackTrace();
    }
}



public void upsertTracking(int userId,
               int water,
               int protein,
               int sleep,
               boolean workoutDone,
               boolean stepDone,
               boolean breakfastDone,
               boolean lunchDone,
               boolean dinnerDone,
               boolean snacksDone) {

    String today = LocalDate.now().toString();

   String sql =
    "INSERT INTO daily_tracking " +
    "(user_id, track_date, water, protein, sleep, workout_done, step_done, " +
    "breakfast_done, lunch_done, dinner_done, snacks_done) " +
    "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?) " +
    "ON CONFLICT(user_id, track_date) DO UPDATE SET " +
    "water = excluded.water, " +
    "protein = excluded.protein, " +
    "sleep = excluded.sleep, " +
    "workout_done = excluded.workout_done, " +
    "step_done = excluded.step_done, " +
    "breakfast_done = excluded.breakfast_done, " +
    "lunch_done = excluded.lunch_done, " +
    "dinner_done = excluded.dinner_done, " +
    "snacks_done = excluded.snacks_done";

    try (Connection conn = DBConnection.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {

        ps.setInt(1, userId);
        ps.setString(2, today);
        ps.setInt(3, water);
        ps.setInt(4, protein);
        ps.setInt(5, sleep);
        ps.setInt(6, workoutDone ? 1 : 0);
        ps.setInt(7, stepDone ? 1 : 0);
        ps.setInt(8, breakfastDone ? 1 : 0);
        ps.setInt(9, lunchDone ? 1 : 0);
        ps.setInt(10, dinnerDone ? 1 : 0);
        ps.setInt(11, snacksDone ? 1 : 0);

        ps.executeUpdate();

    } catch (Exception e) {
        e.printStackTrace();
    }
}



public DailyData getTodayTracking(int userId) {

    String sql =
    "SELECT water, protein, sleep, workout_done, step_done, " +
    "breakfast_done, lunch_done, dinner_done, snacks_done " +
    "FROM daily_tracking " +
    "WHERE user_id = ? AND track_date = ?";

    try (Connection conn = DBConnection.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {

        ps.setInt(1, userId);
        ps.setString(2, java.time.LocalDate.now().toString());

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {

            DailyData data = new DailyData();
            data.setWater(rs.getDouble("water"));
            data.setProtein(rs.getDouble("protein"));
            data.setSleep(rs.getDouble("sleep"));
            data.setWorkoutDone(rs.getInt("workout_done") == 1);
            data.setStepDone(rs.getInt("step_done") == 1);
            
            data.setBreakfastDone(rs.getInt("breakfast_done") == 1);
            data.setLunchDone(rs.getInt("lunch_done") == 1);
            data.setDinnerDone(rs.getInt("dinner_done") == 1);
            data.setSnacksDone(rs.getInt("snacks_done") == 1);

            return data;
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return null;
}

public void recalculateCalories(int userId) {

    String sql =
        "UPDATE daily_tracking SET " +
        "calories = (protein * 4) + (carbs * 4) + (fats * 9) " +
        "WHERE user_id = ? AND track_date = ?";

    try (Connection con = DBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setInt(1, userId);
        ps.setString(2, LocalDate.now().toString());

        ps.executeUpdate();

    } catch (Exception e) {
        e.printStackTrace();
    }
}




public List<DailyData> getLastNDays(int userId, int days) {

    List<DailyData> list = new ArrayList<>();

    LocalDate startDate = LocalDate.now().minusDays(days - 1);

    String sql =
        "SELECT * FROM daily_tracking " +
        "WHERE user_id = ? " +
        "AND track_date >= ? " +
        "ORDER BY track_date ASC";

    try (Connection conn = DBConnection.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {

        ps.setInt(1, userId);
        ps.setString(2, startDate.toString());

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {

            DailyData data = new DailyData();

            data.setCalories(rs.getDouble("calories"));
            data.setProtein(rs.getDouble("protein"));
            data.setCarbs(rs.getDouble("carbs"));
            data.setFats(rs.getDouble("fats"));
            data.setWater(rs.getDouble("water"));
            data.setSleep(rs.getDouble("sleep"));
            data.setWorkoutDone(rs.getInt("workout_done") == 1);

            list.add(data);
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return list;
}

public double getAverageCalories(int userId, int days) {

    LocalDate startDate = LocalDate.now().minusDays(days - 1);

    String sql =
        "SELECT AVG(calories) as avg_cal " +
        "FROM daily_tracking " +
        "WHERE user_id = ? " +
        "AND track_date >= ?";

    try (Connection conn = DBConnection.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {

        ps.setInt(1, userId);
        ps.setString(2, startDate.toString());

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            return rs.getDouble("avg_cal");
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return 0;
}




public double getWorkoutConsistency(int userId, int days) {

    LocalDate startDate = LocalDate.now().minusDays(days - 1);

    String sql =
        "SELECT COUNT(*) as total, " +
        "SUM(workout_done) as done " +
        "FROM daily_tracking " +
        "WHERE user_id = ? " +
        "AND track_date >= ?";

    try (Connection conn = DBConnection.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {

        ps.setInt(1, userId);
        ps.setString(2, startDate.toString());

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {

            int total = rs.getInt("total");
            int done = rs.getInt("done");

            if (total == 0) return 0;

            return (done * 100.0) / total;
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return 0;
}

public void resetMealsForToday(int userId) {

    String sql = "UPDATE daily_tracking SET carbs=0, fats=0 " + "WHERE user_id=? AND track_date=?";

    try (Connection conn = DBConnection.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {

        ps.setInt(1, userId);
        ps.setString(2, java.time.LocalDate.now().toString());

        ps.executeUpdate();

    } catch (Exception e) {
        e.printStackTrace();
    }
}


public void updateMealMacros(int userId,
        double calories,
        double protein,
        double carbs,
        double fats) {

    String sql =
        "UPDATE daily_tracking SET " +
        "calories = ?, " +
        "protein = ?, " +
        "carbs = ?, " +
        "fats = ? " +
        "WHERE user_id = ? AND track_date = ?";

    try (Connection conn = DBConnection.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {

        ps.setDouble(1, calories);
        ps.setDouble(2, protein);
        ps.setDouble(3, carbs);
        ps.setDouble(4, fats);
        ps.setInt(5, userId);
        ps.setString(6, java.time.LocalDate.now().toString());

        ps.executeUpdate();

    } catch (Exception e) {
        e.printStackTrace();
    }
}
}
