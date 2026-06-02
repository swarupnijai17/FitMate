package fitmate.service;

import fitmate.dao.DailyTrackingDAO;
import fitmate.dao.MealSelectionDAO;
import fitmate.model.MealOption;
import java.util.HashMap;
import java.util.Map;

public class TrackingService {

    private final DailyTrackingDAO dao = new DailyTrackingDAO();

   public void saveDailyTracking(int userId,
                              int water,
                              int protein,
                              int sleep,
                              boolean workoutDone,
                              boolean stepDone,
                              boolean breakfastDone,
                              boolean lunchDone,
                              boolean dinnerDone,
                              boolean snacksDone) {

    dao.upsertTracking(userId, water, protein, sleep,
                       workoutDone, stepDone,
                       breakfastDone, lunchDone, dinnerDone, snacksDone);

    dao.recalculateCalories(userId);

    fitmate.util.GlobalRefresh.triggerRefresh();
}

    public void commitMeals(int userId,
                            double carbs,
                            double fats) {

        // ensure today's row exists
        dao.upsertTodayTargets(userId, 0, 0, 0, 0);

        dao.addMealToToday(userId, carbs, fats);
        dao.recalculateCalories(userId);
    }



public void commitMealsAdvanced(int userId, Map<String, fitmate.model.MealOption> selectedMeals) {
    double totalCarbs = 0;
    double totalFats = 0;
    
    for (Map.Entry<String, fitmate.model.MealOption> entry : selectedMeals.entrySet()) {

        fitmate.model.MealOption meal = entry.getValue();

        // ✅ Save selection (NEW)
        fitmate.dao.MealSelectionDAO.saveMealSelection(
                userId,
                entry.getKey(),
                meal.getId()
        );

        // ✅ Aggregate macros
        totalCarbs += meal.getCarbs();
        totalFats += meal.getFats();
    }

    // Existing flow (reuse your system)
    dao.upsertTodayTargets(userId, 0, 0, 0, 0);
    dao.resetMealsForToday(userId);
    dao.addMealToToday(userId, totalCarbs, totalFats);
    dao.recalculateCalories(userId);

    // 🔥 IMPORTANT: instant UI sync
    fitmate.util.GlobalRefresh.triggerRefresh();
}


public void lockMealsAdvanced(int userId, java.util.List<MealOption> meals) {

    // prevent duplicate lock
    if (MealSelectionDAO.isMealsConfirmed(userId)) {
        return;
    }

    // ✅ STEP 1: Save full meals (ONLY ONCE)
    MealSelectionDAO.saveFullDayMeals(userId, meals);

    // ✅ STEP 2: Calculate totals (NO DB yet)
    double totalCalories = 0;
    double totalProtein = 0;
    double totalCarbs = 0;
    double totalFats = 0;

    for (MealOption meal : meals) {
        totalCalories += meal.getCalories();
        totalProtein += meal.getProtein();
        totalCarbs += meal.getCarbs();
        totalFats += meal.getFats();
    }

    // ✅ STEP 3: Single DB update (VERY IMPORTANT)
    dao.updateMealMacros(userId, totalCalories, totalProtein, totalCarbs, totalFats);

    // 🔥 UI refresh
    fitmate.util.GlobalRefresh.triggerRefresh();
}
}