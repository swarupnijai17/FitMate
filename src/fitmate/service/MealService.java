package fitmate.service;

import fitmate.model.MealOption;
import java.util.*;

public class MealService {

    public static List<MealOption> getMeals(String goal, String mealType, String foodPreference) {

        goal = goal == null ? "" : goal.trim();
        mealType = mealType == null ? "" : mealType.trim();
        foodPreference = foodPreference == null ? "Non-Vegetarian" : foodPreference.trim();

        List<MealOption> meals = new ArrayList<>();

        // ================= MUSCLE GAIN =================
        if ("Muscle Gain".equalsIgnoreCase(goal) || "Bulking".equalsIgnoreCase(goal)) {

            if ("Breakfast".equalsIgnoreCase(mealType)) {

                // VEG
                meals.add(new MealOption(101,"Oats + Milk","50g Oats\n250ml Milk",15,46,12,"VEG",320));
                meals.add(new MealOption(107,"Paneer Sandwich","2 Bread\n50g Paneer",20,40,12,"VEG",450));
                meals.add(new MealOption(109,"Besan Chilla","2 Chilla(100g)\n50g Curd",18,35,10,"VEG",350));
                meals.add(new MealOption(110,"Upma","1 Plate Upma",12,45,10,"VEG",350));

                // NON VEG
                meals.add(new MealOption(102,"Egg Toast Meal","3 Eggs\n2 Toast",25,40,15,"NON_VEG",400));
                meals.add(new MealOption(108,"Omelette Meal","3 Eggs\nVeggies",24,5,14,"NON_VEG",350));

                // VEGAN
                meals.add(new MealOption(105,"Vegan Oats","50g Oats\n250 ml Almond Milk\nBanana",12,50,10,"VEGAN",350));
                meals.add(new MealOption(106,"Peanut Toast","2 Bread\n2 TBSP Peanut Butter\nBanana",14,45,12,"VEGAN",380));
            }

            if ("Lunch".equalsIgnoreCase(mealType)) {

                // NON VEG
                meals.add(new MealOption(201,"Egg Rice","4 Eggs\n200g Rice\nSalad",25,60,20,"NON_VEG",700));
                meals.add(new MealOption(208,"Chicken Rice","100g Chicken\n200g Rice",30,60,8,"NON_VEG",560));

                // VEG
                meals.add(new MealOption(202,"Paneer Rice","100g Paneer\n200g Rice\nCurd",23,66,27,"VEG",800));
                meals.add(new MealOption(209,"Dal Rice","Dal\n200g Rice\n 100g Panner",20,70,10,"VEG",600));
                meals.add(new MealOption(210,"Rajma Rice","100g Rajma(raw weight)\n150g Rice",20,65,10,"VEG",600));
                meals.add(new MealOption(211,"Chole Rice","100g Chole(Raw weight)\n150g Rice",18,70,10,"VEG",620));

                // VEGAN
                meals.add(new MealOption(205,"Tofu Bowl","100g Tofu\n200g Rice",22,65,15,"VEGAN",600));
                meals.add(new MealOption(206,"Chickpea Rice","70g Chana(Raw weight)\n200g Rice",18,70,10,"VEGAN",580));
            }

            if ("Dinner".equalsIgnoreCase(mealType)) {

                // NON VEG
                meals.add(new MealOption(301,"Chicken Meal","100g Chicken\n200g Rice",25,60,5,"NON_VEG",600));
                meals.add(new MealOption(308,"Egg Curry","4 Eggs\n 200g Rice",22,50,10,"NON_VEG",550));

                // VEG
                meals.add(new MealOption(302,"Paneer Meal","100g Paneer\n150g Rice",20,45,25,"VEG",650));
                meals.add(new MealOption(309,"Dal Roti","100g Dal(raw weight)\nRoti",18,45,8,"VEG",550));
                meals.add(new MealOption(310,"Vegetable Khichdi","Rice\n100g Dal(raw weight)\nVeggies",18,55,8,"VEG",500));
                meals.add(new MealOption(311,"Paneer Bhurji","100g Paneer\n2 Roti",20,40,15,"VEG",550));

                // VEGAN
                meals.add(new MealOption(305,"Tofu Fry","150g Tofu\nVeggies",20,30,10,"VEGAN",500));
                meals.add(new MealOption(306,"Dal Meal","100g Dal(raw weight)\nVeggies",18,40,8,"VEGAN",500));
            }

            if ("Snacks".equalsIgnoreCase(mealType)) {

                // NON VEG
                meals.add(new MealOption(401,"Banana +1 scoop Whey","Banana\nWhey",25,27,2,"NON_VEG",240));
                meals.add(new MealOption(402,"Egg Snack","2 Eggs",12,2,10,"NON_VEG",144));

                // VEG
                meals.add(new MealOption(410,"Yogurt","150g Yogurt",15,8,5,"VEG",150));
                meals.add(new MealOption(411,"Paneer Snack","50g Paneer",12,5,10,"VEG",200));

                // VEGAN
                meals.add(new MealOption(405,"Smoothie","Banana\n 150ml Almond Milk",10,30,12,"VEGAN",250));
                meals.add(new MealOption(406,"Chana","50g Chana",12,30,5,"VEGAN",280));
            }
        }

       // ================= WEIGHT LOSS =================
else if ("Weight Loss".equalsIgnoreCase(goal)) {

    if ("Breakfast".equalsIgnoreCase(mealType)) {

        // VEG
        meals.add(new MealOption(501,"Oats + Fruits","40g Oats\n100g Fruits",12,35,8,"VEG",300));
        meals.add(new MealOption(502,"Paneer Lite","50g Paneer\nVeggies",15,10,10,"VEG",250));
        meals.add(new MealOption(507,"Besan Chilla","2 Chilla(80g)\nCurd",16,30,8,"VEG",280));

        // NON VEG
        meals.add(new MealOption(503,"Egg Whites","4 Egg Whites\n1 Toast",20,15,5,"NON_VEG",250));
        meals.add(new MealOption(504,"Boiled Eggs","2 Eggs\nTea",18,5,10,"NON_VEG",220));

        // VEGAN
        meals.add(new MealOption(505,"Vegan Oats","40g Oats\n200ml Almond Milk",10,35,7,"VEGAN",280));
        meals.add(new MealOption(506,"Fruit Bowl","150g Fruits",5,30,2,"VEGAN",200));
    }

    if ("Lunch".equalsIgnoreCase(mealType)) {

        // VEG
        meals.add(new MealOption(511,"Paneer Salad","80g Paneer\nSalad",20,10,12,"VEG",300));
        meals.add(new MealOption(512,"Dal Bowl","70g Dal(raw)\nSalad",18,25,5,"VEG",280));

        // NON VEG
        meals.add(new MealOption(513,"Chicken Salad","100g Chicken\nSalad",30,10,5,"NON_VEG",300));
        meals.add(new MealOption(514,"Egg Salad","3 Eggs\nSalad",22,8,10,"NON_VEG",280));

        // VEGAN
        meals.add(new MealOption(515,"Tofu Salad","100g Tofu\nVeggies",20,15,8,"VEGAN",280));
        meals.add(new MealOption(516,"Chickpea Salad","70g Chana(raw)\nVeggies",15,30,5,"VEGAN",300));
    }

    if ("Dinner".equalsIgnoreCase(mealType)) {

        // VEG
        meals.add(new MealOption(521,"Paneer Light","80g Paneer\nVeggies",18,10,12,"VEG",280));
        meals.add(new MealOption(522,"Dal Soup","60g Dal(raw)\nVeg",15,20,5,"VEG",250));

        // NON VEG
        meals.add(new MealOption(523,"Grilled Chicken","100g Chicken\nVeg",30,5,5,"NON_VEG",250));
        meals.add(new MealOption(524,"Egg Dinner","2 Eggs\nVeg",18,5,10,"NON_VEG",220));

        // VEGAN
        meals.add(new MealOption(525,"Tofu Stir Fry","100g Tofu\nVeggies",18,15,8,"VEGAN",260));
        meals.add(new MealOption(526,"Veg Soup","Vegetable Soup",10,20,3,"VEGAN",200));
    }

    if ("Snacks".equalsIgnoreCase(mealType)) {

        // VEG
        meals.add(new MealOption(531,"Yogurt","150g Low Fat Yogurt",10,8,3,"VEG",150));
        meals.add(new MealOption(532,"Paneer Snack","40g Paneer",10,5,8,"VEG",180));

        // NON VEG
        meals.add(new MealOption(533,"Egg Snack","2 Eggs",12,2,10,"NON_VEG",200));
        meals.add(new MealOption(534,"Whey Shake","1 Scoop Whey",20,5,2,"NON_VEG",150));

        // VEGAN
        meals.add(new MealOption(535,"Almonds","10 Almonds",5,5,10,"VEGAN",150));
        meals.add(new MealOption(536,"Fruit Snack","100g Fruits",5,25,2,"VEGAN",150));
    }
}

        // ================= MAINTENANCE =================
else if ("Maintenance".equalsIgnoreCase(goal)) {

    if ("Breakfast".equalsIgnoreCase(mealType)) {

        // VEG
        meals.add(new MealOption(601,"Oats + Milk","50g Oats\n250ml Milk",14,45,10,"VEG",320));
        meals.add(new MealOption(602,"Poha","1 Plate Poha\nPeanuts",10,50,12,"VEG",350));
        meals.add(new MealOption(603,"Upma","1 Plate Upma",12,45,10,"VEG",330));

        // NON VEG
        meals.add(new MealOption(604,"Egg Toast","2 Eggs\n2 Toast",18,30,12,"NON_VEG",320));
        meals.add(new MealOption(605,"Omelette","3 Eggs\nVeggies",22,25,14,"NON_VEG",350));

        // VEGAN
        meals.add(new MealOption(606,"Vegan Oats","50g Oats\n200ml Almond Milk",12,45,8,"VEGAN",300));
        meals.add(new MealOption(607,"Peanut Toast","2 Bread\nPeanut Butter",14,40,12,"VEGAN",350));
    }

    if ("Lunch".equalsIgnoreCase(mealType)) {

        // VEG
        meals.add(new MealOption(611,"Dal Rice","80g Dal(raw)\n200g Rice",18,60,8,"VEG",500));
        meals.add(new MealOption(612,"Rajma Rice","100g Rajma(raw)\n150g Rice",20,65,10,"VEG",550));

        // NON VEG
        meals.add(new MealOption(614,"Chicken Rice","100g Chicken\n200g Rice",25,60,8,"NON_VEG",550));
        meals.add(new MealOption(615,"Egg Curry","3 Eggs\n150g Rice",22,55,12,"NON_VEG",520));

        // VEGAN
        meals.add(new MealOption(616,"Chana Rice","70g Chana(raw)\n200g Rice",18,65,8,"VEGAN",520));
        meals.add(new MealOption(617,"Tofu Rice","100g Tofu\n200g Rice",20,60,10,"VEGAN",500));
    }

    if ("Dinner".equalsIgnoreCase(mealType)) {

        // VEG
        meals.add(new MealOption(621,"Dal Roti","70g Dal(raw)\n2 Roti",18,45,8,"VEG",450));
        meals.add(new MealOption(622,"Paneer Veg","80g Paneer\nVeggies",20,20,15,"VEG",400));

        // NON VEG
        meals.add(new MealOption(623,"Chicken Dinner","100g Chicken\n2 Roti",25,40,5,"NON_VEG",450));
        meals.add(new MealOption(624,"Egg Dinner","3 Eggs\nVeggies",20,30,10,"NON_VEG",400));

        // VEGAN
        meals.add(new MealOption(625,"Tofu Veg","100g Tofu\nVeggies",18,25,8,"VEGAN",380));
        meals.add(new MealOption(626,"Dal Veg","60g Dal(raw)\nVeggies",16,40,6,"VEGAN",420));
    }

    if ("Snacks".equalsIgnoreCase(mealType)) {

        // VEG
        meals.add(new MealOption(631,"Yogurt","150g Curd",10,8,3,"VEG",120));
        meals.add(new MealOption(632,"Makhana","30g Roasted Makhana",10,15,5,"VEG",150));

        // NON VEG
        meals.add(new MealOption(633,"Egg Snack","2 Eggs",12,2,10,"NON_VEG",200));
        meals.add(new MealOption(634,"Whey Shake","1 Scoop Whey",20,5,2,"NON_VEG",150));

        // VEGAN
        meals.add(new MealOption(635,"Almonds","10 Almonds",5,5,10,"VEGAN",150));
        meals.add(new MealOption(636,"Fruit Bowl","100g Fruits",5,25,2,"VEGAN",150));
    }
}

        // ================= FILTER =================
        List<MealOption> filtered = new ArrayList<>();

        for (MealOption meal : meals) {

            if ("Vegetarian".equalsIgnoreCase(foodPreference)) {
                if ("VEG".equals(meal.getType())) filtered.add(meal);

            } else if ("Vegan".equalsIgnoreCase(foodPreference)) {
                if ("VEGAN".equals(meal.getType())) filtered.add(meal);

            } else {
                filtered.add(meal);
            }
        }

        if (filtered.isEmpty()) {
            filtered.addAll(meals);
        }

        // ================= CALORIE SCALING =================
        double total = fitmate.usersession.UserSession.calorieTarget;

        double target = 500;
        if ("Breakfast".equalsIgnoreCase(mealType)) target = total * 0.25;
        if ("Lunch".equalsIgnoreCase(mealType)) target = total * 0.30;
        if ("Dinner".equalsIgnoreCase(mealType)) target = total * 0.30;
        if ("Snacks".equalsIgnoreCase(mealType)) target = total * 0.15;

        // ================= SMART SELECTION =================
        List<MealOption> result = new ArrayList<>();

        MealOption best1 = null, best2 = null;
        double diff1 = Double.MAX_VALUE, diff2 = Double.MAX_VALUE;

        for (MealOption m : filtered) {

            double base = m.getBaseCalories() <= 0 ? 500 : m.getBaseCalories();
            double scale = target / base;

            if (Double.isNaN(scale) || Double.isInfinite(scale) || scale <= 0) scale = 1;

            double protein = m.getProtein() * scale;
            double carbs = m.getCarbs() * scale;
            double fats = m.getFats() * scale;

            double calories = (protein * 4) + (carbs * 4) + (fats * 9);
            double diff = Math.abs(calories - target);

            MealOption scaled = new MealOption(
                    m.getId(),
                    m.getName(),
                    scaleIngredients(m.getIngredients(), scale),
                    fitmate.util.NumberUtils.round0(protein),
                    fitmate.util.NumberUtils.round0(carbs),
                    fitmate.util.NumberUtils.round1(fats),
                    m.getType(),
                    fitmate.util.NumberUtils.round0(calories)
            );

            if (diff < diff1) {
                best2 = best1;
                diff2 = diff1;
                best1 = scaled;
                diff1 = diff;
            } else if (diff < diff2) {
                best2 = scaled;
                diff2 = diff;
            }
        }

        if (best1 != null) result.add(best1);
        if (best2 != null && best2.getId() != best1.getId()) result.add(best2);

        if (result.isEmpty() && !filtered.isEmpty()) {
            result.add(filtered.get(0));
        }

        if (result.size() == 1 && filtered.size() > 1) {
            for (MealOption m : filtered) {
                if (m.getId() != result.get(0).getId()) {
                    result.add(m);
                    break;
                }
            }
        }

        return result;
    }

    private static String scaleIngredients(String ingredients, double scale) {

        if (ingredients == null) return "No ingredients";

        StringBuilder result = new StringBuilder();

        for (String line : ingredients.split("\n")) {
            try {
                if (line.matches(".*\\d+.*")) {
                    double val = Double.parseDouble(line.replaceAll("[^0-9]", ""));
                    val = fitmate.util.NumberUtils.round0(val * scale);
                    line = line.replaceFirst("\\d+", String.valueOf((int) val));
                }
            } catch (Exception ignored) {}

            result.append(line).append("\n");
        }

        return result.toString().trim();
    }
}