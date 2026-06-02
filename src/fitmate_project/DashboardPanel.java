/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package fitmate_project;
import fitmate.dao.DailyTrackingDAO;
import fitmate.model.DailyData;
import fitmate.usersession.UserSession;
import fitmate.ui.components.CircularProgressBar;
import java.awt.Dimension;
import java.awt.BorderLayout;
import fitmate.service.MacroCalculator;
import javax.swing.SwingUtilities;




/**
 *
 * @author SAHIL PAWAR
 */
public class DashboardPanel extends javax.swing.JPanel {

    private CircularProgressBar calorieRing;
    private javax.swing.JLabel targetValueLabel;

public void reloadData() {
    loadDashboardData();
}

    
    /**
     * Creates new form DashboardPanel
     */
    public DashboardPanel() {
        initComponents();
        GlobalRefresh.register(() -> {
    refreshDashboard();
});
        
        
        // Set dynamic welcome name
if (UserSession.name != null && !UserSession.name.isEmpty()) {
    jLabel1.setText("Welcome back, " + UserSession.name + "!");
}

        
        
        // Remove NetBeans GroupLayout
this.removeAll();
this.setLayout(new BorderLayout());
javax.swing.JPanel mainContainer = new javax.swing.JPanel();
mainContainer.setOpaque(false);
mainContainer.setLayout(new javax.swing.BoxLayout(mainContainer, javax.swing.BoxLayout.Y_AXIS));

// Control width (important)
mainContainer.setMaximumSize(
    new java.awt.Dimension(Integer.MAX_VALUE, Integer.MAX_VALUE)
);

mainContainer.setAlignmentX(0.0f);


javax.swing.JPanel topRow = new javax.swing.JPanel(new java.awt.GridLayout(1, 2, 40, 0));
topRow.setOpaque(false);
topRow.setAlignmentX(0.0f);

topRow.add(jPanel2); // Calories
topRow.add(jPanel3); // Macros


mainContainer.add(jPanel1);
jPanel1.setAlignmentX(0.0f);
mainContainer.add(javax.swing.Box.createVerticalStrut(30));

mainContainer.add(topRow);
mainContainer.add(javax.swing.Box.createVerticalStrut(30));

javax.swing.JPanel statsRow = new javax.swing.JPanel(new java.awt.GridLayout(1,4,30,0));
statsRow.setOpaque(false);
statsRow.setAlignmentX(0.0f);

statsRow.add(jPanel4);
statsRow.add(jPanel5);
statsRow.add(jPanel6);
statsRow.add(jPanel7);

mainContainer.add(statsRow);
mainContainer.add(javax.swing.Box.createVerticalStrut(30));

javax.swing.JPanel bottomRow = new javax.swing.JPanel(new java.awt.GridLayout(1,3,30,0));
bottomRow.setOpaque(false);
bottomRow.setAlignmentX(0.0f);

bottomRow.add(jPanel11);
bottomRow.add(jPanel8);
bottomRow.add(jPanel12);

mainContainer.add(bottomRow);


        
setBorder(javax.swing.BorderFactory.createEmptyBorder(20, 20, 20, 20));

        initializeCustomComponents();
        loadDashboardData();
        
        this.add(mainContainer, BorderLayout.CENTER);
        this.revalidate();
this.repaint();
this.setPreferredSize(new Dimension(1600, 1100));




         // Panel → Label hover bindings
    addPanelHoverEffect(
        jPanel12, 
        trackProgreeTxt, 
        new java.awt.Color(255, 153, 0) // ORANGE
    );

    addPanelHoverEffect(
        jPanel11, 
        viewMealTxt, 
        new java.awt.Color(2, 210, 118) // GREEN
    );

    addPanelHoverEffect(
        jPanel8, 
        workoutPlanTxt, 
        new java.awt.Color(0, 153, 255) // BLUE
    );
    }
    
    public Dimension getPreferredSize() {
    return new Dimension(1600, 1100);
}
    
      private void loadDashboardData() {
          int userId = UserSession.userId;
          
          if (UserSession.userId == 0 ||
    UserSession.activityLevel == null ||
    UserSession.goal == null) {

    System.out.println("Session not initialized. Skipping dashboard load.");
    return;
}

          
          double weight = UserSession.weight;
double height = UserSession.height;
int age = UserSession.age;
String gender = UserSession.gender;
String activity = UserSession.activityLevel;
String goal = UserSession.goal;

double bmr = MacroCalculator.calculateBMR(weight, height, age, gender);
double tdee = MacroCalculator.calculateTDEE(bmr, activity);
double adjustedCalories = MacroCalculator.adjustCalories(tdee, goal);

int target = (int) adjustedCalories;

int proteinTarget = (int) MacroCalculator.calculateProtein(weight);
int carbsTarget = (int) MacroCalculator.calculateCarbs(target);
int fatsTarget = (int) MacroCalculator.calculateFats(target);

DailyData data = DailyTrackingDAO.getTodayData(userId);

// ✅ ONLY INSERT IF NOT EXISTS
if (data == null) {
    DailyTrackingDAO.upsertTodayTargets(
            userId,
            proteinTarget,
            carbsTarget,
            fatsTarget,
            target
    );

    data = DailyTrackingDAO.getTodayData(userId);
}
    
   if (data == null) {
    System.out.println("Critical: today row not created.");
    return;
}
    
 int consumed = (int) data.getCalories();
    targetValueLabel.setText(target + " kcal");
    caloriesValueLabel.setText(consumed + " kcal");

    int remaining = 0;

if (target > 0) {
   remaining = Math.max(0, target - consumed);

}
    caloriesRemainingLabel.setText((int)remaining + " remaining");
    
    // Calculate percentage for circular ring
    int percentage = 0;

if (target > 0) {
    percentage = (int) ((consumed * 100.0) / target);
}

// Prevent overflow
percentage = Math.min(percentage, 100);

// Update UI ring
calorieRing.setProgress(percentage);
   
    // =========================
    // 🔥 WATER
    // =========================
    jLabel8.setText((int)data.getWater() + "/8");


    // =========================
    // 🔥 PROTEIN
    // =========================
    jLabel11.setText((int)data.getProtein() + "g");
    jLabel12.setText("of " + proteinTarget + "g");



    // =========================
    // 🔥 SLEEP
    // =========================
    jLabel14.setText((int)data.getSleep() + "h");


    // =========================
    // 🔥 WORKOUT
    // =========================
    if (data.isWorkoutDone()) {
        jLabel17.setText("Done");
    } else {
        jLabel17.setText("Pending");
    }

setupMacrosPanel(
        (int)data.getProtein(),
        (int)data.getCarbs(),
        (int)data.getFats(), // replace with fats from DB if stored
        proteinTarget,
        carbsTarget,
        fatsTarget
);
}
      
      
      private void setupMacrosPanel(int protein, int carbs, int fats,
                               int proteinTarget, int carbsTarget, int fatsTarget) {

    jPanel3.setLayout(new BorderLayout());
    jPanel3.setBorder(javax.swing.BorderFactory.createEmptyBorder(20,20,20,20));

    // ===== HEADER =====
    javax.swing.JPanel header = new javax.swing.JPanel(new BorderLayout());
    header.setOpaque(false);
    header.add(jLabel7, BorderLayout.WEST); // "Macros"
    header.add(jLabel6, BorderLayout.EAST); // icon

    // ===== CONTENT =====
    javax.swing.JPanel content = new javax.swing.JPanel();
    content.setOpaque(false);
    content.setLayout(new javax.swing.BoxLayout(content, javax.swing.BoxLayout.Y_AXIS));

    content.add(createMacroBar("Protein", protein, proteinTarget,
            new java.awt.Color(0,210,118)));
    content.add(javax.swing.Box.createVerticalStrut(20));

    content.add(createMacroBar("Carbs", carbs, carbsTarget,
            new java.awt.Color(0,150,255)));
    content.add(javax.swing.Box.createVerticalStrut(20));

    content.add(createMacroBar("Fats", fats, fatsTarget,
            new java.awt.Color(255,120,60)));

    jPanel3.removeAll();
    jPanel3.add(header, BorderLayout.NORTH);
    jPanel3.add(content, BorderLayout.CENTER);

    jPanel3.revalidate();
    jPanel3.repaint();
}


      
      
    private void initializeCustomComponents() {

    calorieRing = new CircularProgressBar();
    calorieRing.setPreferredSize(new Dimension(160, 160));
    calorieRing.setOpaque(false);

    // ====== Main layout of jPanel2 ======
    jPanel2.setLayout(new BorderLayout());
    jPanel2.setBorder(javax.swing.BorderFactory.createEmptyBorder(20, 20, 20, 20));

    // ---------- HEADER (keep existing title + icon) ----------
    javax.swing.JPanel header = new javax.swing.JPanel(new BorderLayout());
    header.setOpaque(false);
    header.add(jLabel3, BorderLayout.WEST);  // "Daily Calories"
    header.add(jLabel4, BorderLayout.EAST);  // Fire icon

    // ---------- CONTENT ----------
    javax.swing.JPanel content = new javax.swing.JPanel(new BorderLayout(30, 0));
    content.setOpaque(false);

    // LEFT → Ring
    javax.swing.JPanel leftPanel = new javax.swing.JPanel();
    leftPanel.setOpaque(false);
    leftPanel.add(calorieRing);

    // RIGHT → Stats
    javax.swing.JPanel rightPanel = new javax.swing.JPanel();
    rightPanel.setOpaque(false);
    rightPanel.setLayout(new javax.swing.BoxLayout(rightPanel, javax.swing.BoxLayout.Y_AXIS));

    javax.swing.JLabel consumedLabel = new javax.swing.JLabel("Consumed");
    javax.swing.JLabel targetLabel = new javax.swing.JLabel("Target");
    javax.swing.JLabel remainingLabelTitle = new javax.swing.JLabel("Remaining");

    consumedLabel.setForeground(new java.awt.Color(160, 180, 200));
    targetLabel.setForeground(new java.awt.Color(160, 180, 200));
    remainingLabelTitle.setForeground(new java.awt.Color(160, 180, 200));

    caloriesRemainingLabel.setForeground(new java.awt.Color(0, 210, 118));

    javax.swing.JLabel targetValue = new javax.swing.JLabel();
    targetValue.setForeground(java.awt.Color.WHITE);
    targetValue.setFont(caloriesValueLabel.getFont());
    this.targetValueLabel = targetValue;

    rightPanel.add(consumedLabel);
    rightPanel.add(caloriesValueLabel);
    rightPanel.add(javax.swing.Box.createVerticalStrut(10));
    rightPanel.add(targetLabel);
    rightPanel.add(targetValue);
    rightPanel.add(javax.swing.Box.createVerticalStrut(10));
    rightPanel.add(remainingLabelTitle);
    rightPanel.add(caloriesRemainingLabel);

    content.add(leftPanel, BorderLayout.WEST);
    content.add(rightPanel, BorderLayout.CENTER);

    // ====== FINAL ADD ======
    jPanel2.removeAll();
    jPanel2.add(header, BorderLayout.NORTH);
    jPanel2.add(content, BorderLayout.CENTER);

    jPanel2.revalidate();
    jPanel2.repaint();
}

    
    private javax.swing.JPanel createMacroBar(String name, int value, int target, java.awt.Color color) {

    javax.swing.JPanel panel = new javax.swing.JPanel();
    panel.setOpaque(false);
    panel.setLayout(new BorderLayout(10, 5));

    javax.swing.JLabel label = new javax.swing.JLabel(name);
    label.setForeground(java.awt.Color.WHITE);

    javax.swing.JLabel valueLabel = new javax.swing.JLabel(value + "g / " + target + "g");
    valueLabel.setForeground(java.awt.Color.WHITE);

    javax.swing.JPanel top = new javax.swing.JPanel(new BorderLayout());
    top.setOpaque(false);
    top.add(label, BorderLayout.WEST);
    top.add(valueLabel, BorderLayout.EAST);

    javax.swing.JProgressBar bar = new javax.swing.JProgressBar(0, target);
    bar.setValue(value);
    bar.setForeground(color);
    bar.setBackground(new java.awt.Color(45, 55, 80));
    bar.setBorderPainted(false);
    bar.setStringPainted(false);
    
    


    panel.add(top, BorderLayout.NORTH);
    panel.add(bar, BorderLayout.SOUTH);

    return panel;
}





    
    // Panel hover effect → changes label color
private void addPanelHoverEffect(
        javax.swing.JPanel panel,
        javax.swing.JLabel label,
        java.awt.Color hoverColor
) {
    java.awt.Color defaultColor = java.awt.Color.WHITE;

    label.setForeground(defaultColor);
    panel.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

    panel.addMouseListener(new java.awt.event.MouseAdapter() {

        @Override
        public void mouseEntered(java.awt.event.MouseEvent e) {
            label.setForeground(hoverColor);
        }

        @Override
        public void mouseExited(java.awt.event.MouseEvent e) {
            label.setForeground(defaultColor);
        }
    });
}


    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        caloriesValueLabel = new javax.swing.JLabel();
        caloriesRemainingLabel = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jPanel4 = new javax.swing.JPanel();
        jLabel5 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jPanel5 = new javax.swing.JPanel();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        jPanel6 = new javax.swing.JPanel();
        jLabel13 = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        jLabel15 = new javax.swing.JLabel();
        jPanel7 = new javax.swing.JPanel();
        jLabel16 = new javax.swing.JLabel();
        jLabel17 = new javax.swing.JLabel();
        jLabel18 = new javax.swing.JLabel();
        jPanel8 = new javax.swing.JPanel();
        workoutPlanTxt = new javax.swing.JLabel();
        jLabel20 = new javax.swing.JLabel();
        jLabel21 = new javax.swing.JLabel();
        jPanel11 = new javax.swing.JPanel();
        viewMealTxt = new javax.swing.JLabel();
        jLabel29 = new javax.swing.JLabel();
        jLabel30 = new javax.swing.JLabel();
        jPanel12 = new javax.swing.JPanel();
        trackProgreeTxt = new javax.swing.JLabel();
        jLabel32 = new javax.swing.JLabel();
        jLabel33 = new javax.swing.JLabel();

        setBackground(new java.awt.Color(10, 14, 39));
        setBorder(javax.swing.BorderFactory.createMatteBorder(0, 1, 0, 0, new java.awt.Color(204, 204, 204)));

        jPanel1.setBackground(new java.awt.Color(24, 48, 78));

        jLabel1.setFont(new java.awt.Font("Verdana", 1, 36)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("Welcome back, User!");

        jLabel2.setFont(new java.awt.Font("Verdana", 0, 18)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(204, 204, 204));
        jLabel2.setText("Let's make today count. Track your progress and stay on target.");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(28, 28, 28)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel2)
                    .addComponent(jLabel1))
                .addContainerGap(878, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel2)
                .addGap(25, 25, 25))
        );

        jPanel2.setBackground(new java.awt.Color(19, 24, 41));

        jLabel3.setFont(new java.awt.Font("Verdana", 1, 24)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setText("Daily Calories");

        jLabel4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/DashBoard_Icons/icons8-fire-50.png"))); // NOI18N

        caloriesValueLabel.setFont(new java.awt.Font("Verdana", 0, 36)); // NOI18N
        caloriesValueLabel.setForeground(new java.awt.Color(255, 255, 255));
        caloriesValueLabel.setRequestFocusEnabled(false);

        caloriesRemainingLabel.setFont(new java.awt.Font("Verdana", 0, 36)); // NOI18N
        caloriesRemainingLabel.setForeground(new java.awt.Color(204, 204, 204));
        caloriesRemainingLabel.setText("0 remaining");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addComponent(jLabel3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 424, Short.MAX_VALUE)
                .addComponent(jLabel4)
                .addGap(39, 39, 39))
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(54, 54, 54)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(caloriesRemainingLabel)
                    .addComponent(caloriesValueLabel))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(jLabel4))
                .addGap(18, 18, 18)
                .addComponent(caloriesValueLabel)
                .addGap(18, 18, 18)
                .addComponent(caloriesRemainingLabel)
                .addContainerGap(204, Short.MAX_VALUE))
        );

        jPanel3.setBackground(new java.awt.Color(19, 24, 41));

        jLabel6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/DashBoard_Icons/icons8-saturation-50.png"))); // NOI18N

        jLabel7.setFont(new java.awt.Font("Verdana", 1, 24)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(255, 255, 255));
        jLabel7.setText("Macros");

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(28, 28, 28)
                .addComponent(jLabel7)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 509, Short.MAX_VALUE)
                .addComponent(jLabel6)
                .addGap(39, 39, 39))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(23, 23, 23)
                        .addComponent(jLabel6))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(25, 25, 25)
                        .addComponent(jLabel7)))
                .addContainerGap(280, Short.MAX_VALUE))
        );

        jPanel4.setBackground(new java.awt.Color(19, 24, 41));

        jLabel5.setFont(new java.awt.Font("Verdana", 1, 18)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(204, 204, 204));
        jLabel5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/DashBoard_Icons/icons8-drop-30.png"))); // NOI18N
        jLabel5.setText(" Water");

        jLabel8.setFont(new java.awt.Font("Verdana", 1, 36)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(255, 255, 255));
        jLabel8.setText("6/8");

        jLabel9.setFont(new java.awt.Font("Verdana", 0, 18)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(204, 204, 204));
        jLabel9.setText("glasses");

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 141, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel5)
                    .addComponent(jLabel9))
                .addContainerGap(197, Short.MAX_VALUE))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(jLabel5)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 54, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0)
                .addComponent(jLabel9)
                .addContainerGap(26, Short.MAX_VALUE))
        );

        jPanel5.setBackground(new java.awt.Color(19, 24, 41));

        jLabel10.setFont(new java.awt.Font("Verdana", 1, 18)); // NOI18N
        jLabel10.setForeground(new java.awt.Color(204, 204, 204));
        jLabel10.setIcon(new javax.swing.ImageIcon(getClass().getResource("/DashBoard_Icons/icons8-final-state-30 (1).png"))); // NOI18N
        jLabel10.setText("Protein");

        jLabel11.setFont(new java.awt.Font("Verdana", 1, 36)); // NOI18N
        jLabel11.setForeground(new java.awt.Color(255, 255, 255));
        jLabel11.setText("120g");

        jLabel12.setFont(new java.awt.Font("Verdana", 0, 18)); // NOI18N
        jLabel12.setForeground(new java.awt.Color(204, 204, 204));
        jLabel12.setText("of 150g  ");

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel11, javax.swing.GroupLayout.PREFERRED_SIZE, 141, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel10)
                    .addComponent(jLabel12))
                .addContainerGap(197, Short.MAX_VALUE))
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(jLabel10)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel11, javax.swing.GroupLayout.PREFERRED_SIZE, 54, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0)
                .addComponent(jLabel12)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel6.setBackground(new java.awt.Color(19, 24, 41));

        jLabel13.setFont(new java.awt.Font("Verdana", 1, 18)); // NOI18N
        jLabel13.setForeground(new java.awt.Color(204, 204, 204));
        jLabel13.setIcon(new javax.swing.ImageIcon(getClass().getResource("/DashBoard_Icons/icons8-moon-symbol-30.png"))); // NOI18N
        jLabel13.setText("sleep");

        jLabel14.setFont(new java.awt.Font("Verdana", 1, 36)); // NOI18N
        jLabel14.setForeground(new java.awt.Color(255, 255, 255));
        jLabel14.setText("7h");

        jLabel15.setFont(new java.awt.Font("Verdana", 0, 18)); // NOI18N
        jLabel15.setForeground(new java.awt.Color(204, 204, 204));
        jLabel15.setText("last night  ");

        javax.swing.GroupLayout jPanel6Layout = new javax.swing.GroupLayout(jPanel6);
        jPanel6.setLayout(jPanel6Layout);
        jPanel6Layout.setHorizontalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel14, javax.swing.GroupLayout.PREFERRED_SIZE, 141, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel13)
                    .addComponent(jLabel15))
                .addContainerGap(197, Short.MAX_VALUE))
        );
        jPanel6Layout.setVerticalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(jLabel13)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel14, javax.swing.GroupLayout.PREFERRED_SIZE, 54, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0)
                .addComponent(jLabel15)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel7.setBackground(new java.awt.Color(19, 24, 41));

        jLabel16.setFont(new java.awt.Font("Verdana", 1, 18)); // NOI18N
        jLabel16.setForeground(new java.awt.Color(204, 204, 204));
        jLabel16.setIcon(new javax.swing.ImageIcon(getClass().getResource("/DashBoard_Icons/icons8-gym-30.png"))); // NOI18N
        jLabel16.setText(" Workout");

        jLabel17.setFont(new java.awt.Font("Verdana", 1, 36)); // NOI18N
        jLabel17.setForeground(new java.awt.Color(255, 255, 255));
        jLabel17.setText("Done");

        jLabel18.setFont(new java.awt.Font("Verdana", 0, 18)); // NOI18N
        jLabel18.setForeground(new java.awt.Color(204, 204, 204));
        jLabel18.setText("Completed  ");

        javax.swing.GroupLayout jPanel7Layout = new javax.swing.GroupLayout(jPanel7);
        jPanel7.setLayout(jPanel7Layout);
        jPanel7Layout.setHorizontalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel7Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel17, javax.swing.GroupLayout.PREFERRED_SIZE, 141, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel16)
                    .addComponent(jLabel18))
                .addContainerGap(197, Short.MAX_VALUE))
        );
        jPanel7Layout.setVerticalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel7Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(jLabel16)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel17, javax.swing.GroupLayout.PREFERRED_SIZE, 54, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0)
                .addComponent(jLabel18)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel8.setBackground(new java.awt.Color(8, 43, 74));

        workoutPlanTxt.setFont(new java.awt.Font("Verdana", 0, 36)); // NOI18N
        workoutPlanTxt.setForeground(new java.awt.Color(255, 255, 255));
        workoutPlanTxt.setText("Workout Plan");

        jLabel20.setFont(new java.awt.Font("Verdana", 0, 18)); // NOI18N
        jLabel20.setForeground(new java.awt.Color(204, 204, 204));
        jLabel20.setText("View today's exercise routine");

        jLabel21.setIcon(new javax.swing.ImageIcon(getClass().getResource("/DashBoard_Icons/icons8-heavy-dumbbell-65.png"))); // NOI18N

        javax.swing.GroupLayout jPanel8Layout = new javax.swing.GroupLayout(jPanel8);
        jPanel8.setLayout(jPanel8Layout);
        jPanel8Layout.setHorizontalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel8Layout.createSequentialGroup()
                .addGap(35, 35, 35)
                .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel21, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(workoutPlanTxt)
                    .addComponent(jLabel20))
                .addContainerGap(170, Short.MAX_VALUE))
        );
        jPanel8Layout.setVerticalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel8Layout.createSequentialGroup()
                .addGap(28, 28, 28)
                .addComponent(jLabel21, javax.swing.GroupLayout.PREFERRED_SIZE, 81, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(workoutPlanTxt)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel20)
                .addContainerGap(29, Short.MAX_VALUE))
        );

        jPanel11.setBackground(new java.awt.Color(8, 54, 58));

        viewMealTxt.setFont(new java.awt.Font("Verdana", 0, 36)); // NOI18N
        viewMealTxt.setForeground(new java.awt.Color(255, 255, 255));
        viewMealTxt.setText("View Meal Plan");

        jLabel29.setFont(new java.awt.Font("Verdana", 0, 18)); // NOI18N
        jLabel29.setForeground(new java.awt.Color(204, 204, 204));
        jLabel29.setText("Check your daily meals and nutrition");

        jLabel30.setIcon(new javax.swing.ImageIcon(getClass().getResource("/DashBoard_Icons/icons8-apple-65.png"))); // NOI18N

        javax.swing.GroupLayout jPanel11Layout = new javax.swing.GroupLayout(jPanel11);
        jPanel11.setLayout(jPanel11Layout);
        jPanel11Layout.setHorizontalGroup(
            jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel11Layout.createSequentialGroup()
                .addGap(35, 35, 35)
                .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel30, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(viewMealTxt)
                    .addComponent(jLabel29))
                .addContainerGap(103, Short.MAX_VALUE))
        );
        jPanel11Layout.setVerticalGroup(
            jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel11Layout.createSequentialGroup()
                .addGap(28, 28, 28)
                .addComponent(jLabel30, javax.swing.GroupLayout.PREFERRED_SIZE, 81, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(viewMealTxt)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel29)
                .addContainerGap(29, Short.MAX_VALUE))
        );

        jPanel12.setBackground(new java.awt.Color(47, 21, 41));

        trackProgreeTxt.setFont(new java.awt.Font("Verdana", 0, 36)); // NOI18N
        trackProgreeTxt.setForeground(new java.awt.Color(255, 255, 255));
        trackProgreeTxt.setText("Track Progress");

        jLabel32.setFont(new java.awt.Font("Verdana", 0, 18)); // NOI18N
        jLabel32.setForeground(new java.awt.Color(204, 204, 204));
        jLabel32.setText("Log your daily activities");

        jLabel33.setIcon(new javax.swing.ImageIcon(getClass().getResource("/DashBoard_Icons/icons8-curved-arrow-65.png"))); // NOI18N

        javax.swing.GroupLayout jPanel12Layout = new javax.swing.GroupLayout(jPanel12);
        jPanel12.setLayout(jPanel12Layout);
        jPanel12Layout.setHorizontalGroup(
            jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel12Layout.createSequentialGroup()
                .addGap(35, 35, 35)
                .addGroup(jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel33, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel32, javax.swing.GroupLayout.PREFERRED_SIZE, 249, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(trackProgreeTxt))
                .addContainerGap(168, Short.MAX_VALUE))
        );
        jPanel12Layout.setVerticalGroup(
            jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel12Layout.createSequentialGroup()
                .addGap(28, 28, 28)
                .addComponent(jLabel33, javax.swing.GroupLayout.PREFERRED_SIZE, 81, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(trackProgreeTxt)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel32)
                .addContainerGap(29, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(35, 35, 35)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(58, 58, 58)
                                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(48, 48, 48)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jPanel11, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(32, 32, 32)
                                .addComponent(jPanel8, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jPanel12, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(30, 30, 30)
                                .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(40, 40, 40)
                                .addComponent(jPanel6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(30, 30, 30)
                                .addComponent(jPanel7, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(50, 50, 50)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(30, 30, 30)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel7, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(30, 30, 30)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel8, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel11, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel12, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(29, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel caloriesRemainingLabel;
    private javax.swing.JLabel caloriesValueLabel;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel21;
    private javax.swing.JLabel jLabel29;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel30;
    private javax.swing.JLabel jLabel32;
    private javax.swing.JLabel jLabel33;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel11;
    private javax.swing.JPanel jPanel12;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JLabel trackProgreeTxt;
    private javax.swing.JLabel viewMealTxt;
    private javax.swing.JLabel workoutPlanTxt;
    // End of variables declaration//GEN-END:variables

   public void refreshDashboard() {
    javax.swing.SwingUtilities.invokeLater(() -> {
        loadDashboardData();
    });
}

}

class GradientPanel extends javax.swing.JPanel {
    protected void paintComponent(java.awt.Graphics g) {
        super.paintComponent(g);
        java.awt.Graphics2D g2 = (java.awt.Graphics2D) g;
        java.awt.GradientPaint gp = new java.awt.GradientPaint(
                0, 0, new java.awt.Color(0, 80, 80),
                getWidth(), getHeight(), new java.awt.Color(60, 20, 40));
        g2.setPaint(gp);
        g2.fillRoundRect(0, 0, getWidth(), getHeight(), 30, 30);
    }
}


