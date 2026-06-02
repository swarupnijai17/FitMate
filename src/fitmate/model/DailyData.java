package fitmate.model;

public class DailyData {

    private double protein;
    private double carbs;
    private double fats;
    private double calories;
    private double water;
    private double sleep;
    private boolean workoutDone;
    
    private double proteinTarget;
    private double carbsTarget;
    private double fatsTarget;
    private double calorieTarget;

    private boolean breakfastDone;
    private boolean lunchDone;
    private boolean dinnerDone;
    private boolean snacksDone;
    // ========================
    // Getters and Setters
    // ========================

    public double getProtein() {
        return protein;
    }

    public void setProtein(double protein) {
        this.protein = protein;
    }

    public double getCarbs() {
        return carbs;
    }

    public void setCarbs(double carbs) {
        this.carbs = carbs;
    }

    public double getFats() {
        return fats;
    }

    public void setFats(double fats) {
        this.fats = fats;
    }

    public double getCalories() {
        return calories;
    }

    public void setCalories(double calories) {
        this.calories = calories;
    }

    public double getWater() {
        return water;
    }

    public void setWater(double water) {
        this.water = water;
    }

    public double getSleep() {
        return sleep;
    }

    public void setSleep(double sleep) {
        this.sleep = sleep;
    }

    public boolean isWorkoutDone() {
        return workoutDone;
    }

    public void setWorkoutDone(boolean workoutDone) {
        this.workoutDone = workoutDone;
    }
    
    public double getProteinTarget() {
    return proteinTarget;
}

public void setProteinTarget(double proteinTarget) {
    this.proteinTarget = proteinTarget;
}

public double getCarbsTarget() {
    return carbsTarget;
}

public void setCarbsTarget(double carbsTarget) {
    this.carbsTarget = carbsTarget;
}

public double getFatsTarget() {
    return fatsTarget;
}

public void setFatsTarget(double fatsTarget) {
    this.fatsTarget = fatsTarget;
}

public double getCalorieTarget() {
    return calorieTarget;
}

public void setCalorieTarget(double calorieTarget) {
    this.calorieTarget = calorieTarget;
}

    private boolean stepDone;

public boolean isStepDone() {
    return stepDone;
}

public void setStepDone(boolean stepDone) {
    this.stepDone = stepDone;
}


public boolean isBreakfastDone() { return breakfastDone; }
public boolean isLunchDone() { return lunchDone; }
public boolean isDinnerDone() { return dinnerDone; }
public boolean isSnacksDone() { return snacksDone; }

public void setBreakfastDone(boolean b) { this.breakfastDone = b; }
public void setLunchDone(boolean b) { this.lunchDone = b; }
public void setDinnerDone(boolean b) { this.dinnerDone = b; }
public void setSnacksDone(boolean b) { this.snacksDone = b; }
}
