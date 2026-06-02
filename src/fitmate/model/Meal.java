package fitmate.model;

public class Meal {

    private int id;
    private String name;
    private double protein;
    private double carbs;
    private double fats;
    private double calories;

    public Meal(int id, String name, double protein, double carbs, double fats) {
        this.id = id;
        this.name = name;
        this.protein = protein;
        this.carbs = carbs;
        this.fats = fats;
        this.calories = (protein * 4) + (carbs * 4) + (fats * 9);
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public double getProtein() { return protein; }
    public double getCarbs() { return carbs; }
    public double getFats() { return fats; }
    public double getCalories() { return calories; }
}