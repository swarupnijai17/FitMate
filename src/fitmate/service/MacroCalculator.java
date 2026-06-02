package fitmate.service;

public class MacroCalculator {

    public static double calculateBMR(double weight, double height, int age, String gender) {
if (gender != null && gender.equalsIgnoreCase("Male")) {
    return 10 * weight + 6.25 * height - 5 * age + 5;
} else {
    return 10 * weight + 6.25 * height - 5 * age - 161;
}
    }

    public static double calculateTDEE(double bmr, String activity) {

    if (activity == null) {
        return bmr;  // fallback protection
    }

    switch (activity) {
        case "Sedentary":
            return bmr * 1.2;

        case "Moderate":
            return bmr * 1.55;

        case "Active":
            return bmr * 1.725;

        default:
            return bmr;
    }
}


    public static double adjustCalories(double tdee, String goal) {
        switch (goal) {
            case "Weight Loss": return tdee - 400;
            case "Bulking": return tdee + 300;
            default: return tdee;
        }
    }

    public static double calculateProtein(double weight) {
        return weight * 2;
    }

    public static double calculateCarbs(double calories) {
        return (calories * 0.50) / 4;
    }

    public static double calculateFats(double calories) {
        return (calories * 0.25) / 9;
    }
    
    public static double calculateCalories(fitmate.model.User user) {

    double bmr = calculateBMR(
            user.getWeight(),
            user.getHeight(),
            user.getAge(),
            user.getGender()
    );

    double tdee = calculateTDEE(bmr, user.getActivityLevel());

    double finalCalories = adjustCalories(tdee, user.getFitnessGoal());

    return finalCalories;
}
}
