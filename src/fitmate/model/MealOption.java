/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package fitmate.model;

/**
 *
 * @author BHARGAV NIJAI
 */
public class MealOption {

    private int id;
    private String name;

    private String ingredients;
    private String type;
    private double baseCalories;
    private double protein;
    private double carbs;
    private double fats;
    private double calories;

public MealOption(int id, String name, String ingredients,
                  double protein, double carbs, double fats,
                  String type, double baseCalories) {

    this.id = id;
    this.name = name;
    this.ingredients = ingredients;
    this.protein = protein;
    this.carbs = carbs;
    this.fats = fats;
    this.type = type;
    this.baseCalories = baseCalories;
    this.calories = baseCalories;
}

    public int getId() { return id; }
    public String getName() { return name; }
    public String getIngredients() {
    return ingredients;}
    public double getProtein() { return protein; }
    public double getCarbs() { return carbs; }
    public double getFats() { return fats; }
    public double getCalories() { return calories; }
    public String getType() {
    return type;
}
    public double getBaseCalories() {
    return baseCalories;
}
}

