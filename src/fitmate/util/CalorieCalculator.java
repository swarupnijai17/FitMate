package fitmate.util;

import fitmate.usersession.UserSession;

public class CalorieCalculator {

    // 🔥 Calculate total calorie target
    public static int calculateTargetCalories() {

        double weight = UserSession.weight;
        double height = UserSession.height;
        int age = UserSession.age;
        String gender = UserSession.gender;
        String activity = UserSession.activityLevel;
        String goal = UserSession.goal;

        double bmr;

        // Mifflin-St Jeor Formula
        if (gender.equalsIgnoreCase("Male")) {
            bmr = (10 * weight) + (6.25 * height) - (5 * age) + 5;
        } else {
            bmr = (10 * weight) + (6.25 * height) - (5 * age) - 161;
        }

        double multiplier = 1.2;

        switch (activity) {
            case "Sedentary":
                multiplier = 1.2;
                break;
            case "Moderate":
                multiplier = 1.55;
                break;
            case "Active":
                multiplier = 1.725;
                break;
        }

        double maintenance = bmr * multiplier;

        if (goal.equalsIgnoreCase("Weight Loss")) {
            maintenance -= 500;
        } else if (goal.equalsIgnoreCase("Muscle Gain")) {
            maintenance += 300;
        }

        return (int) maintenance;
    }

    // 🔥 Protein target (2g per kg body weight)
    public static int calculateProteinTarget() {
        return (int) (UserSession.weight * 2);
    }

    // 🔥 Carbs target (50% of total calories)
    public static int calculateCarbsTarget(int totalCalories) {
        return (int) ((totalCalories * 0.50) / 4);
    }

    // 🔥 Fats target (25% of total calories)
    public static int calculateFatsTarget(int totalCalories) {
        return (int) ((totalCalories * 0.25) / 9);
    }
}
