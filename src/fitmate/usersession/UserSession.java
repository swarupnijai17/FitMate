/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package fitmate.usersession;

/**
 *
 * @author BHARGAV NIJAI
 */
public class UserSession {
public static fitmate.model.Meal selectedMeal;


    public static int userId;
    public static String name;
    public static String goal;
    public static String activityLevel;
    public static int workoutDays;
    public static double weight;
    public static double height;
    public static int age;
    public static String gender;
    public static String foodPreference;
    public static double calorieTarget;

    public static void clear() {
    userId = 0;
    name = null;
    goal = null;
    activityLevel = null;
    workoutDays = 0;
    weight = 0;
    height = 0;
    age = 0;
    gender = null;
}


}
