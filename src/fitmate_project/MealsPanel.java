/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package fitmate_project;
import fitmate.model.MealOption;
import fitmate.service.TrackingService;
import fitmate.usersession.UserSession;
import java.util.Map;
import javax.swing.SwingUtilities;
import fitmate.util.GlobalRefresh;
import java.util.List;

/**
 *
 * @author SAHIL PAWAR
 */
public class MealsPanel extends javax.swing.JPanel {
private String selectedMealType = "Breakfast";
private MealOption currentOption1;
private MealOption currentOption2;
private javax.swing.JLabel previewLabel;
private javax.swing.JLabel selectedMealPreviewLabel;
private javax.swing.JLabel activeMealLabel = null;
private java.util.Map<String, MealOption> selectedMealsMap =
        new java.util.HashMap<>();
private javax.swing.JPanel selectedOptionPanel = null;
private java.util.Map<String, javax.swing.JPanel> selectedPanelsMap = new java.util.HashMap<>();

    /**
     * Creates new form MealsPanel
     */
    public MealsPanel() {
        initComponents();
        boolean locked = fitmate.dao.MealSelectionDAO
        .isMealsConfirmed(fitmate.usersession.UserSession.userId);

if (locked) {
    jButton1.setEnabled(false);
    jButton2.setEnabled(false);
    jButton3.setEnabled(false);
}
        loadDailyNutritionSummary();
        
      GlobalRefresh.register(() -> {
    SwingUtilities.invokeLater(() -> {
        loadDailyNutritionSummary();
        int userId = UserSession.userId;

if (fitmate.dao.MealSelectionDAO.isMealsConfirmed(userId)) {

    List<MealOption> meals = fitmate.dao.MealSelectionDAO.getTodayFullMeals(userId);

    // 🔥 VERY IMPORTANT → restore UI
    restoreSelectedMeals(meals);

    disableMealSelectionUI();

} else {
    loadMeals(selectedMealType); // your existing logic
}
        revalidate();
        repaint();
    });
});

      
        previewLabel = new javax.swing.JLabel();
previewLabel.setForeground(java.awt.Color.WHITE);
previewLabel.setFont(new java.awt.Font("Tahoma", 0, 16));
jPanel3.add(previewLabel);


        // Meal cards
    addMealHoverEffect(breakfast);
    addMealHoverEffect(lunch);
    addMealHoverEffect(dinner);
    addMealHoverEffect(snacks);
    
    // Option panels
    addOptionPanelHoverEffect(option1Panel);
    addOptionPanelHoverEffect(option2Panel);
    
    jButton2.addActionListener(e -> {
    selectMeal(currentOption1);
});

jButton1.addActionListener(e -> {
    selectMeal(currentOption2);
});

    
    breakfast.addMouseListener(new java.awt.event.MouseAdapter() {
    public void mouseClicked(java.awt.event.MouseEvent evt) {
        setActiveMeal(breakfast);
        loadMeals("Breakfast");
    }
});

lunch.addMouseListener(new java.awt.event.MouseAdapter() {
    public void mouseClicked(java.awt.event.MouseEvent evt) {
        setActiveMeal(lunch);
        loadMeals("Lunch");
    }
});

dinner.addMouseListener(new java.awt.event.MouseAdapter() {
    public void mouseClicked(java.awt.event.MouseEvent evt) {
        setActiveMeal(dinner);
        loadMeals("Dinner");
    }
});

snacks.addMouseListener(new java.awt.event.MouseAdapter() {
    public void mouseClicked(java.awt.event.MouseEvent evt) {
        setActiveMeal(snacks);
        loadMeals("Snacks");
    }
});

int userId = UserSession.userId;

if (!fitmate.dao.MealSelectionDAO.isMealsConfirmed(userId)) {
    loadMeals("Breakfast");
}

setActiveMeal(breakfast);



    }
    
private void loadMeals(String mealType) {

    Map<String, Integer> savedMeals =
    fitmate.dao.MealSelectionDAO.getTodaySelections(
        fitmate.usersession.UserSession.userId
    );
    
    

if (savedMeals == null) {
    savedMeals = new java.util.HashMap<>();
}

Integer selectedId = savedMeals.get(mealType);
    
    // Enable buttons if not already selected
if (!selectedMealsMap.containsKey(mealType)) {
    jButton1.setEnabled(true);
    jButton2.setEnabled(true);
} else {
    jButton1.setEnabled(false);
    jButton2.setEnabled(false);
}

    selectedMealType = mealType;
    
    

if (selectedId != null) {
    jButton1.setEnabled(false);
    jButton2.setEnabled(false);
} else {
    jButton1.setEnabled(true);
    jButton2.setEnabled(true);
}

List<MealOption> meals =
    fitmate.service.MealService.getMeals(
        UserSession.goal,
        mealType,
        UserSession.foodPreference
);

if (meals == null || meals.isEmpty()) {

    option1MacrosLabel.setText("No meals available");
    option2MacrosLabel.setText("No meals available");

    currentOption1 = null;
    currentOption2 = null;

    return;
}

if (meals.size() == 1) {
    currentOption1 = meals.get(0);
    currentOption2 = meals.get(0); // duplicate safely
}
    
    if (meals.size() >= 1) {

        currentOption1 = meals.get(0);
        currentOption2 = meals.size() > 1 ? meals.get(1) : meals.get(0);

if (currentOption1 == null || currentOption2 == null) {
    option1MacrosLabel.setText("Meal data error");
    option2MacrosLabel.setText("Meal data error");
    return;
}

    

if (selectedId != null) {

    if (currentOption1.getId() == selectedId) {
        selectedMealsMap.put(mealType, currentOption1);
        selectedPanelsMap.put(mealType, option1Panel);
    } 
    else if (currentOption2.getId() == selectedId) {
        selectedMealsMap.put(mealType, currentOption2);
        selectedPanelsMap.put(mealType, option2Panel);
    }

    // Disable selection buttons
    jButton1.setEnabled(false);
    jButton2.setEnabled(false);
}
        
        
        jLabel4.setText("Option 1 - " + currentOption1.getName());
        jLabel3.setText("Option 2 - " + currentOption2.getName());

        
        option1MacrosLabel.setText(
    "<html>" +
    "<b>Ingredients:</b><br>" +
    safeText(currentOption1.getIngredients()).replace("\n", "<br>") + "<br><br>" +

    "<b>Nutrition:</b><br>" +
    "Calories: " + safe(currentOption1.getCalories()) + " kcal<br>" +
    "Protein: " + safe(currentOption1.getProtein()) + "g | " +
    "Carbs: " + safe(currentOption1.getCarbs()) + "g | " +
    "Fats: " + safe(currentOption1.getFats()) + "g" +
    "</html>"
);

        option2MacrosLabel.setText(
    "<html>" +
    "<b>Ingredients:</b><br>" +
    safeText(currentOption2.getIngredients()).replace("\n", "<br>") + "<br><br>" +

    "<b>Nutrition:</b><br>" +
    "Calories: " + safe(currentOption2.getCalories()) + " kcal<br>" +
    "Protein: " + safe(currentOption2.getProtein()) + "g | " +
    "Carbs: " + safe(currentOption2.getCarbs()) + "g | " +
    "Fats: " + safe(currentOption2.getFats()) + "g" +
    "</html>"
);
    }
    
    // Reset borders when switching meal type
javax.swing.border.Border defaultBorder =
        javax.swing.BorderFactory.createLineBorder(
                new java.awt.Color(120,120,120), 1);

option1Panel.setBorder(defaultBorder);
option2Panel.setBorder(defaultBorder);

// If this meal type was already selected earlier → restore border
javax.swing.JPanel previouslySelected =
        selectedPanelsMap.get(mealType);

if (previouslySelected != null) {

    javax.swing.border.Border selectedBorder =
            javax.swing.BorderFactory.createLineBorder(
                    new java.awt.Color(2,210,118), 3);

    previouslySelected.setBorder(selectedBorder);
}

System.out.println("Meal 1 Calories: " + currentOption1.getCalories());
System.out.println("Meal 2 Calories: " + currentOption2.getCalories());


System.out.println("Meals size: " + meals.size());
System.out.println("Goal: " + UserSession.goal);
System.out.println("FoodPref: " + UserSession.foodPreference);
System.out.println("MealType: " + mealType);
}




    // Meal label hover effect (GREY border → GREEN border + GREEN text)
private void addMealHoverEffect(javax.swing.JLabel label) {

    java.awt.Color defaultText = java.awt.Color.WHITE;
    java.awt.Color hoverText   = new java.awt.Color(2, 210, 118);

    javax.swing.border.Border defaultBorder =
            javax.swing.BorderFactory.createLineBorder(
                    new java.awt.Color(120, 120, 120), 1);

    javax.swing.border.Border hoverBorder =
            javax.swing.BorderFactory.createLineBorder(
                    new java.awt.Color(2, 210, 118), 2);

    label.setForeground(defaultText);
    label.setBorder(defaultBorder);
    label.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

    label.addMouseListener(new java.awt.event.MouseAdapter() {

        @Override
        public void mouseEntered(java.awt.event.MouseEvent e) {
            if (label != activeMealLabel) {
                label.setForeground(hoverText);
                label.setBorder(hoverBorder);
            }
        }

        @Override
        public void mouseExited(java.awt.event.MouseEvent e) {
            if (label != activeMealLabel) {
                label.setForeground(defaultText);
                label.setBorder(defaultBorder);
            }
        }
    });
}


// Option panel hover effect (GREY → GREEN border)
private void addOptionPanelHoverEffect(javax.swing.JPanel panel) {

    javax.swing.border.Border defaultBorder =
            javax.swing.BorderFactory.createLineBorder(
                    new java.awt.Color(120,120,120), 1);

    javax.swing.border.Border hoverBorder =
            javax.swing.BorderFactory.createLineBorder(
                    new java.awt.Color(2,210,118), 2);

    panel.setBorder(defaultBorder);
    panel.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

    panel.addMouseListener(new java.awt.event.MouseAdapter() {

        @Override
        public void mouseEntered(java.awt.event.MouseEvent e) {

            javax.swing.JPanel selectedPanel =
                    selectedPanelsMap.get(selectedMealType);

            if (panel != selectedPanel) {
                panel.setBorder(hoverBorder);
            }
        }

        @Override
        public void mouseExited(java.awt.event.MouseEvent e) {

            javax.swing.JPanel selectedPanel =
                    selectedPanelsMap.get(selectedMealType);

            if (panel != selectedPanel) {
                panel.setBorder(defaultBorder);
            }
        }
    });
}



private void selectMeal(MealOption meal) {

    if (meal == null) return;

    if (selectedMealsMap.containsKey(selectedMealType)) {

        javax.swing.JOptionPane.showMessageDialog(
                this,
                selectedMealType + " already selected for today.",
                "Meal Already Selected",
                javax.swing.JOptionPane.WARNING_MESSAGE
        );
        return;
    }

    selectedMealsMap.put(selectedMealType, meal);

    javax.swing.border.Border selectedBorder =
            javax.swing.BorderFactory.createLineBorder(
                    new java.awt.Color(2,210,118), 3);

    javax.swing.JPanel selectedPanel;

    if (meal == currentOption1) {
        selectedPanel = option1Panel;
    } else {
        selectedPanel = option2Panel;
    }

    selectedPanel.setBorder(selectedBorder);

    selectedPanelsMap.put(selectedMealType, selectedPanel);

    // ✅ Only ONE safe preview call
    showMealPreview(meal);
}







private void showMealPreview(MealOption meal) {

    if (meal == null || previewLabel == null) return;

    previewLabel.setText(
    "<html>" +
    "<b>Selected Meal:</b><br>" +
    meal.getName() + "<br><br>" +
    meal.getIngredients().replace("\n", "<br>") + "<br><br>" +
    "Calories: " + meal.getCalories() + " kcal<br>" +
    "Protein: " + meal.getProtein() + "g<br>" +
    "Carbs: " + meal.getCarbs() + "g<br>" +
    "Fats: " + meal.getFats() + "g" +
    "</html>"
);
}





private void loadDailyNutritionSummary() {

    fitmate.model.DailyData data =
            fitmate.dao.DailyTrackingDAO.getTodayData(
                    fitmate.usersession.UserSession.userId
            );

    if (data == null) return;

    dailySummaryLabel.setForeground(java.awt.Color.WHITE);

    dailySummaryLabel.setText(
        "<html>" +
        "<b>Daily Target:</b><br><br>" +
        "Calories: " + data.getCalorieTarget() + " kcal<br>" +
        "Protein: " + data.getProteinTarget() + "g<br>" +
        "Carbs: " + data.getCarbsTarget() + "g<br>" +
        "Fats: " + data.getFatsTarget() + "g" +
        "</html>"
    );
}


private void setActiveMeal(javax.swing.JLabel label) {

    java.awt.Color defaultBorderColor = new java.awt.Color(120, 120, 120);
    java.awt.Color activeColor = new java.awt.Color(2, 210, 118);

    javax.swing.border.Border defaultBorder =
            javax.swing.BorderFactory.createLineBorder(defaultBorderColor, 1);

    javax.swing.border.Border activeBorder =
            javax.swing.BorderFactory.createLineBorder(activeColor, 3);

    // Reset previous
    if (activeMealLabel != null) {
        activeMealLabel.setBorder(defaultBorder);
        activeMealLabel.setForeground(java.awt.Color.WHITE);
    }

    // Set new active
    activeMealLabel = label;
    activeMealLabel.setBorder(activeBorder);
    activeMealLabel.setForeground(activeColor);
}

private void confirmTodayMeals() {
    int userId = UserSession.userId;
    boolean alreadyConfirmed = fitmate.dao.MealSelectionDAO.isMealsConfirmed(userId);

    if (alreadyConfirmed) {
        javax.swing.JOptionPane.showMessageDialog(
                this,
                "Meals already confirmed for today."
        );
        return;
    }

    

    Map<String, MealOption> selectedMeals = selectedMealsMap;

    if (selectedMeals.isEmpty()) {
        javax.swing.JOptionPane.showMessageDialog(
                this,
                "Please select meals before confirming."
        );
        return;
    }

    double totalProtein = 0;
    double totalCarbs = 0;
    double totalFats = 0;
    double totalCalories = 0;

    for (MealOption meal : selectedMeals.values()) {
        totalCarbs += meal.getCarbs();
        totalFats += meal.getFats();
        totalCalories += meal.getCalories();
    }

    TrackingService service = new TrackingService();

//  NEW LOCK SYSTEM
service.lockMealsAdvanced(userId,new java.util.ArrayList<>(selectedMeals.values()));

    // 🔥 STEP 5 — Refresh Dashboard
    java.awt.Window window =
            javax.swing.SwingUtilities.getWindowAncestor(this);

    if (window instanceof FitMate_Dashboard) {
        ((FitMate_Dashboard) window).refreshDashboard();
    }

    javax.swing.JOptionPane.showMessageDialog(
            this,
            "Meals confirmed successfully!"
    );
    
    jButton3.setEnabled(false);
jButton1.setEnabled(false);
jButton2.setEnabled(false);
}



    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        breakfast = new javax.swing.JLabel();
        lunch = new javax.swing.JLabel();
        dinner = new javax.swing.JLabel();
        snacks = new javax.swing.JLabel();
        option2Panel = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        option2MacrosLabel = new javax.swing.JLabel();
        option1Panel = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        jButton2 = new javax.swing.JButton();
        option1MacrosLabel = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        jLabel5 = new javax.swing.JLabel();
        dailySummaryLabel = new javax.swing.JLabel();
        jButton3 = new javax.swing.JButton();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();

        setBackground(new java.awt.Color(10, 14, 39));
        setBorder(javax.swing.BorderFactory.createMatteBorder(0, 1, 0, 0, new java.awt.Color(204, 204, 204)));

        jLabel1.setFont(new java.awt.Font("Verdana", 0, 48)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("Meal Plan");

        jLabel2.setFont(new java.awt.Font("Verdana", 0, 18)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(204, 204, 204));
        jLabel2.setText("Your personalized daily nutrition plan based on your goals   ");

        breakfast.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        breakfast.setForeground(new java.awt.Color(255, 255, 255));
        breakfast.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        breakfast.setIcon(new javax.swing.ImageIcon(getClass().getResource("/DashBoard_Icons/icons8-mug-45.png"))); // NOI18N
        breakfast.setText("<html>BreakFast<br>8:00 AM</html>");

        lunch.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        lunch.setForeground(new java.awt.Color(255, 255, 255));
        lunch.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lunch.setIcon(new javax.swing.ImageIcon(getClass().getResource("/DashBoard_Icons/icons8-sun-45.png"))); // NOI18N
        lunch.setText("<html>Lunch\n<br>1:00 PM</html>");

        dinner.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        dinner.setForeground(new java.awt.Color(255, 255, 255));
        dinner.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        dinner.setIcon(new javax.swing.ImageIcon(getClass().getResource("/DashBoard_Icons/icons8-moon-45.png"))); // NOI18N
        dinner.setText("<html>Dinner<br>7:00 PM\n</html>");

        snacks.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        snacks.setForeground(new java.awt.Color(255, 255, 255));
        snacks.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        snacks.setIcon(new javax.swing.ImageIcon(getClass().getResource("/DashBoard_Icons/icons8-apple-45_1.png"))); // NOI18N
        snacks.setText("<html>Snacks\n<br>Anythime</html>");

        option2Panel.setBackground(new java.awt.Color(19, 24, 41));

        jLabel3.setFont(new java.awt.Font("Verdana", 1, 24)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setText("Option 2");

        jButton1.setBackground(new java.awt.Color(0, 255, 136));
        jButton1.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        jButton1.setForeground(new java.awt.Color(19, 24, 41));
        jButton1.setText("Select this Meal");

        option2MacrosLabel.setFont(new java.awt.Font("Verdana", 0, 16)); // NOI18N
        option2MacrosLabel.setForeground(new java.awt.Color(255, 255, 255));

        javax.swing.GroupLayout option2PanelLayout = new javax.swing.GroupLayout(option2Panel);
        option2Panel.setLayout(option2PanelLayout);
        option2PanelLayout.setHorizontalGroup(
            option2PanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(option2PanelLayout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addGroup(option2PanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(option2MacrosLabel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jButton1, javax.swing.GroupLayout.DEFAULT_SIZE, 615, Short.MAX_VALUE)
                    .addComponent(jLabel3))
                .addContainerGap(33, Short.MAX_VALUE))
        );
        option2PanelLayout.setVerticalGroup(
            option2PanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(option2PanelLayout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addComponent(jLabel3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 245, Short.MAX_VALUE)
                .addComponent(option2MacrosLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 186, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(34, 34, 34))
        );

        option1Panel.setBackground(new java.awt.Color(19, 24, 41));

        jLabel4.setFont(new java.awt.Font("Verdana", 1, 24)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(255, 255, 255));
        jLabel4.setText("Option 1");

        jButton2.setBackground(new java.awt.Color(0, 255, 136));
        jButton2.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        jButton2.setForeground(new java.awt.Color(19, 24, 41));
        jButton2.setText("Select this Meal");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });

        option1MacrosLabel.setFont(new java.awt.Font("Verdana", 0, 16)); // NOI18N
        option1MacrosLabel.setForeground(new java.awt.Color(255, 255, 255));

        javax.swing.GroupLayout option1PanelLayout = new javax.swing.GroupLayout(option1Panel);
        option1Panel.setLayout(option1PanelLayout);
        option1PanelLayout.setHorizontalGroup(
            option1PanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(option1PanelLayout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addGroup(option1PanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 615, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel4))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, option1PanelLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(option1MacrosLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 615, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        option1PanelLayout.setVerticalGroup(
            option1PanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(option1PanelLayout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addComponent(jLabel4)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(option1MacrosLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 186, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(34, 34, 34))
        );

        jPanel3.setBackground(new java.awt.Color(8, 51, 78));

        jLabel5.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(153, 153, 153));
        jLabel5.setText("Daily Nutrition Summary");

        dailySummaryLabel.setFont(new java.awt.Font("Verdana", 0, 18)); // NOI18N
        dailySummaryLabel.setForeground(new java.awt.Color(255, 255, 255));

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(dailySummaryLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 1327, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel5))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addComponent(jLabel5)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(dailySummaryLabel, javax.swing.GroupLayout.DEFAULT_SIZE, 110, Short.MAX_VALUE)
                .addGap(18, 18, 18))
        );

        jButton3.setBackground(new java.awt.Color(0, 210, 118));
        jButton3.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        jButton3.setForeground(new java.awt.Color(255, 255, 255));
        jButton3.setText("Confirm Today's Meals");
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });

        jLabel6.setFont(new java.awt.Font("Verdana", 1, 18)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(255, 255, 255));
        jLabel6.setText("<html>\nYou can swap proteins with one another.<br>\n\nNon-veg options to swap:<br>\nChicken | Meat | Fish | Eggs and all other veg and vegan sources too.<br>\n<br>\nVeg options:<br>\nPanner | Whey Protein | Lentils | Legumes | Milk and other dairy products etc.<br>\n<br>\nVegan options:<br>\nLentils | Edimame | Nuts & Seeds | Almond milk etc.");

        jLabel7.setFont(new java.awt.Font("Verdana", 1, 18)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(255, 255, 255));
        jLabel7.setText("<html>You can swap carbohydrates with one another.<br>\nOptions:<br>\n<br>\nRice | Roti | Potatoes | Sweet Potatoes | Oats | Chapati etc.<br>\n<br>\n<br>\nYou can have unlimited veggies during a meal as they have very few calories and mostly water.<br>\nHave atleast 3-4 litres of water for good hydration.<br>\nHave Curd / Yogurt atleast twice a week for good gut health<br>\nIf You have any allergies related to any foods consult your doctor.<br>\nTake good amount of sunlight during daytime (atleast 20 minutes).\n </html>");

        jLabel8.setFont(new java.awt.Font("Verdana", 1, 22)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(255, 255, 255));
        jLabel8.setText("Important Instructions");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(88, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(layout.createSequentialGroup()
                            .addComponent(option1Panel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(option2Panel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel2)
                            .addComponent(jLabel1)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(breakfast, javax.swing.GroupLayout.PREFERRED_SIZE, 299, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(65, 65, 65)
                                .addComponent(lunch, javax.swing.GroupLayout.PREFERRED_SIZE, 299, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(65, 65, 65)
                                .addComponent(dinner, javax.swing.GroupLayout.PREFERRED_SIZE, 299, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(65, 65, 65)
                                .addComponent(snacks, javax.swing.GroupLayout.PREFERRED_SIZE, 299, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 612, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(82, 82, 82)
                        .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 697, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(145, 145, 145))
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(494, 494, 494)
                        .addComponent(jButton3, javax.swing.GroupLayout.PREFERRED_SIZE, 454, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(571, 571, 571)
                        .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 302, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(50, 50, 50)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel2)
                .addGap(41, 41, 41)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(breakfast, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lunch, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(dinner, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(snacks, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(30, 30, 30)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(option2Panel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(option1Panel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(40, 40, 40)
                .addComponent(jButton3, javax.swing.GroupLayout.PREFERRED_SIZE, 54, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(27, 27, 27)
                .addComponent(jLabel8, javax.swing.GroupLayout.DEFAULT_SIZE, 30, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 322, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(4, 4, 4))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 301, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap())))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
confirmTodayMeals();
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton3ActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel breakfast;
    private javax.swing.JLabel dailySummaryLabel;
    private javax.swing.JLabel dinner;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JLabel lunch;
    private javax.swing.JLabel option1MacrosLabel;
    private javax.swing.JPanel option1Panel;
    private javax.swing.JLabel option2MacrosLabel;
    private javax.swing.JPanel option2Panel;
    private javax.swing.JLabel snacks;
    // End of variables declaration//GEN-END:variables


    private String safe(double value) {
    if (Double.isNaN(value) || value <= 0) return "-";
    return String.valueOf(value);
}
    
    private String safeText(String text) {
    if (text == null || text.trim().isEmpty()) {
        return "No data available";
    }
    return text;
}
    
    private void restoreSelectedMeals(List<MealOption> meals) {

    selectedMealsMap.clear();

    for (MealOption meal : meals) {
        selectedMealsMap.put(meal.getType(), meal);
    }

    // 🔥 reload UI properly
    loadMeals(selectedMealType);
}
    
    private void disableMealSelectionUI() {

    jButton1.setEnabled(false);
    jButton2.setEnabled(false);
    jButton3.setEnabled(false);
}
}
