/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package fitmate_project;
import fitmate.dao.DailyTrackingDAO;
import  fitmate.usersession.UserSession;
import java.awt.Color;
import fitmate.model.DailyData;
import fitmate.service.TrackingService;


/**
 *
 * @author SAHIL PAWAR
 */
public class TrackingPanel extends javax.swing.JPanel {
// ====== STATE VARIABLES ======
private int waterCount = 0;
private int proteinValue = 0;
private int sleepHours = 0;
private boolean workoutCompleted = false;
private boolean stepCompleted = false;
private boolean isLoading = false;

private boolean breakfastDone = false;
private boolean lunchDone = false;
private boolean dinnerDone = false;
private boolean snacksDone = false;
    /**
     * Creates new form TrackingPanel
     */
    public TrackingPanel() {
        initComponents();
       
       javax.swing.SwingUtilities.invokeLater(() -> {
    loadTodayTracking();
    });
       
        jSlider1.addChangeListener(e -> {
    proteinValue = jSlider1.getValue();
    jLabel4.setText(proteinValue + "/150g");

    if (!jSlider1.getValueIsAdjusting()) {
        saveTodayTracking();
    }
});


        jSlider2.setMaximum(10);

jSlider2.addChangeListener(e -> {
    sleepHours = jSlider2.getValue();
    jLabel8.setText(sleepHours + "/8h");

    if (!jSlider2.getValueIsAdjusting()) {
        saveTodayTracking();
    }
});



        
    addBlueEffect(w1,1);
    addBlueEffect(w2,2);
    addBlueEffect(w3,3);
    addBlueEffect(w4,4);
    addBlueEffect(w5,5);
    addBlueEffect(w6,6);
    addBlueEffect(w7,7);
    addBlueEffect(w8,8);

    addGreenEffect(breakfastTxt, "meal");
    addGreenEffect(lunchTxt, "meal");
    addGreenEffect(dinnerTxt, "meal");
    addGreenEffect(snaksTxt, "meal");

    addGreenEffect(workoutTxt, "workout");
    addGreenEffect(stepTxt, "step");
    }
    
    public void saveTodayTracking() {

    if (isLoading) return; // 🚫 block during load

    int userId = UserSession.userId;

    TrackingService service = new TrackingService();

    service.saveDailyTracking(
    userId,
    waterCount,
    proteinValue,
    sleepHours,
    workoutCompleted,
    stepCompleted,
    breakfastDone,
    lunchDone,
    dinnerDone,
    snacksDone
);
}

    
    
    // Water label: hover BLUE border, click toggle BLUE background
private void addBlueEffect(javax.swing.JLabel label, int index) {

    Color normalColor = new Color(10, 14, 39);
    Color selectedColor = new Color(0, 102, 204);

    label.setOpaque(true);
    label.setBackground(normalColor);

    label.addMouseListener(new java.awt.event.MouseAdapter() {

        @Override
        public void mouseClicked(java.awt.event.MouseEvent e) {

            if (waterCount >= index) {
                waterCount = index - 1;
            } else {
                waterCount = index;
            }

            updateWaterUI();
        }
    });
}

private void updateWaterUI() {

    javax.swing.JLabel[] waters = {w1, w2, w3, w4, w5, w6, w7, w8};

    Color normalColor = new Color(10, 14, 39);
    Color selectedColor = new Color(0, 102, 204);

    for (int i = 0; i < waters.length; i++) {
        if (i < waterCount) {
            waters[i].setBackground(selectedColor);
        } else {
            waters[i].setBackground(normalColor);
        }
    }
    if (!isLoading) {
    saveTodayTracking();
    }
}


// Meal tracking: hover GREEN border, click LIGHT GREEN bg
private void addGreenEffect(javax.swing.JLabel label, String type) {

    Color normalColor = new Color(10, 14, 39);
    Color selectedColor = new Color(0, 204, 0);

    label.setOpaque(true);
    label.setBackground(normalColor);

    label.addMouseListener(new java.awt.event.MouseAdapter() {

        @Override
        public void mouseClicked(java.awt.event.MouseEvent e) {

            if (type.equals("workout")) {
    workoutCompleted = !workoutCompleted;
    label.setBackground(workoutCompleted ? selectedColor : normalColor);
    saveTodayTracking();  // ← ADD
}

            else if (type.equals("step")) {
    stepCompleted = !stepCompleted;
    label.setBackground(stepCompleted ? selectedColor : normalColor);
    saveTodayTracking();  // ← ADD
}

else {

    boolean isSelected = label.getBackground().getGreen() == 204;
    boolean newState = !isSelected;

    label.setBackground(newState ? selectedColor : normalColor);

    if (label == breakfastTxt) breakfastDone = newState;
    if (label == lunchTxt) lunchDone = newState;
    if (label == dinnerTxt) dinnerDone = newState;
    if (label == snaksTxt) snacksDone = newState;

    saveTodayTracking(); 
}
        }
    });
}

public void loadTodayTracking() {

    

Color normal = new Color(10,14,39);
Color selected = new Color(0,204,0);

breakfastTxt.setBackground(breakfastDone ? selected : normal);
lunchTxt.setBackground(lunchDone ? selected : normal);
dinnerTxt.setBackground(dinnerDone ? selected : normal);
snaksTxt.setBackground(snacksDone ? selected : normal);
    
    isLoading = true;

    int userId = UserSession.userId;

    DailyTrackingDAO dao = new DailyTrackingDAO();
    DailyData data = dao.getTodayTracking(userId);

    if (data != null) {

        breakfastDone = data.isBreakfastDone();
    lunchDone = data.isLunchDone();
    dinnerDone = data.isDinnerDone();
    snacksDone = data.isSnacksDone();
    
    breakfastTxt.setBackground(breakfastDone ? selected : normal);
    lunchTxt.setBackground(lunchDone ? selected : normal);
    dinnerTxt.setBackground(dinnerDone ? selected : normal);
    snaksTxt.setBackground(snacksDone ? selected : normal);
        
        // ✅ WATER
        waterCount = (int) data.getWater();
        updateWaterUI();

        // ✅ PROTEIN
        proteinValue = (int) data.getProtein();
        jSlider1.setValue(proteinValue);
        jLabel4.setText(proteinValue + "/150g");

        // ✅ SLEEP
        sleepHours = (int) data.getSleep();
        jSlider2.setValue(sleepHours);
        jLabel8.setText(sleepHours + "/8h");

        // ✅ WORKOUT
        workoutCompleted = data.isWorkoutDone();
        if (workoutCompleted) {
            workoutTxt.setBackground(new java.awt.Color(0, 204, 0));
        } else {
            workoutTxt.setBackground(new java.awt.Color(10,14,39));
        }

        // ✅ STEPS
        stepCompleted = data.isStepDone();
        if (stepCompleted) {
            stepTxt.setBackground(new java.awt.Color(0, 204, 0));
        } else {
            stepTxt.setBackground(new java.awt.Color(10,14,39));
        }
    }

    isLoading = false;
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
        jLabel3 = new javax.swing.JLabel();
        w1 = new javax.swing.JLabel();
        w2 = new javax.swing.JLabel();
        w3 = new javax.swing.JLabel();
        w5 = new javax.swing.JLabel();
        w4 = new javax.swing.JLabel();
        w6 = new javax.swing.JLabel();
        w8 = new javax.swing.JLabel();
        w7 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jSlider1 = new javax.swing.JSlider();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        snaksTxt = new javax.swing.JLabel();
        dinnerTxt = new javax.swing.JLabel();
        breakfastTxt = new javax.swing.JLabel();
        lunchTxt = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jSlider2 = new javax.swing.JSlider();
        jLabel8 = new javax.swing.JLabel();
        workoutTxt = new javax.swing.JLabel();
        stepTxt = new javax.swing.JLabel();

        setBackground(new java.awt.Color(10, 14, 39));
        setBorder(javax.swing.BorderFactory.createMatteBorder(0, 1, 0, 0, new java.awt.Color(204, 204, 204)));

        jLabel1.setFont(new java.awt.Font("Verdana", 0, 48)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("Daily Tracking");

        jLabel2.setFont(new java.awt.Font("Verdana", 0, 18)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(204, 204, 204));
        jLabel2.setText("Log your daily activities and stay on track");

        jLabel3.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/DashBoard_Icons/icons8-apple-30.png"))); // NOI18N
        jLabel3.setText("Meals Logged");

        w1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        w1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/DashBoard_Icons/icons8-drop-35.png"))); // NOI18N
        w1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255)));

        w2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        w2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/DashBoard_Icons/icons8-drop-35.png"))); // NOI18N
        w2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255)));

        w3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        w3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/DashBoard_Icons/icons8-drop-35.png"))); // NOI18N
        w3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255)));

        w5.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        w5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/DashBoard_Icons/icons8-drop-35.png"))); // NOI18N
        w5.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255)));

        w4.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        w4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/DashBoard_Icons/icons8-drop-35.png"))); // NOI18N
        w4.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255)));

        w6.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        w6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/DashBoard_Icons/icons8-drop-35.png"))); // NOI18N
        w6.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255)));

        w8.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        w8.setIcon(new javax.swing.ImageIcon(getClass().getResource("/DashBoard_Icons/icons8-drop-35.png"))); // NOI18N
        w8.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255)));

        w7.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        w7.setIcon(new javax.swing.ImageIcon(getClass().getResource("/DashBoard_Icons/icons8-drop-35.png"))); // NOI18N
        w7.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255)));

        jLabel4.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(102, 255, 51));
        jLabel4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/DashBoard_Icons/icons8-final-state-30 (1).png"))); // NOI18N
        jLabel4.setText("xxx/150g");

        jSlider1.setMaximum(150);
        jSlider1.setMinorTickSpacing(25);
        jSlider1.setOpaque(false);

        jLabel5.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(255, 255, 255));
        jLabel5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/DashBoard_Icons/icons8-final-state-30 (1).png"))); // NOI18N
        jLabel5.setText("Protein Intake");

        jLabel6.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(255, 255, 255));
        jLabel6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/DashBoard_Icons/icons8-drop-30.png"))); // NOI18N
        jLabel6.setText("Water Intake");

        snaksTxt.setFont(new java.awt.Font("Tahoma", 0, 24)); // NOI18N
        snaksTxt.setForeground(new java.awt.Color(255, 255, 255));
        snaksTxt.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        snaksTxt.setText("Snacks");
        snaksTxt.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255)));

        dinnerTxt.setFont(new java.awt.Font("Tahoma", 0, 24)); // NOI18N
        dinnerTxt.setForeground(new java.awt.Color(255, 255, 255));
        dinnerTxt.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        dinnerTxt.setText("Dinner");
        dinnerTxt.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255)));

        breakfastTxt.setFont(new java.awt.Font("Tahoma", 0, 24)); // NOI18N
        breakfastTxt.setForeground(new java.awt.Color(255, 255, 255));
        breakfastTxt.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        breakfastTxt.setText("Breakfast");
        breakfastTxt.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255)));

        lunchTxt.setFont(new java.awt.Font("Tahoma", 0, 24)); // NOI18N
        lunchTxt.setForeground(new java.awt.Color(255, 255, 255));
        lunchTxt.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lunchTxt.setText("Lunch");
        lunchTxt.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255)));

        jLabel7.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(255, 255, 255));
        jLabel7.setIcon(new javax.swing.ImageIcon(getClass().getResource("/DashBoard_Icons/icons8-moon-symbol-30.png"))); // NOI18N
        jLabel7.setText("Sleep Duration");

        jSlider2.setMaximum(10);
        jSlider2.setMinorTickSpacing(25);
        jSlider2.setOpaque(false);

        jLabel8.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(255, 153, 51));
        jLabel8.setIcon(new javax.swing.ImageIcon(getClass().getResource("/DashBoard_Icons/icons8-moon-symbol-30.png"))); // NOI18N
        jLabel8.setText("xx/8h");

        workoutTxt.setFont(new java.awt.Font("Tahoma", 0, 24)); // NOI18N
        workoutTxt.setForeground(new java.awt.Color(255, 255, 255));
        workoutTxt.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        workoutTxt.setText("Workout Completed");
        workoutTxt.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255)));

        stepTxt.setFont(new java.awt.Font("Tahoma", 0, 24)); // NOI18N
        stepTxt.setForeground(new java.awt.Color(255, 255, 255));
        stepTxt.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        stepTxt.setText("Step Goal Completed");
        stepTxt.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255)));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(70, 70, 70)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(w1, javax.swing.GroupLayout.PREFERRED_SIZE, 136, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(31, 31, 31)
                        .addComponent(w2, javax.swing.GroupLayout.PREFERRED_SIZE, 136, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(31, 31, 31)
                        .addComponent(w3, javax.swing.GroupLayout.PREFERRED_SIZE, 136, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(31, 31, 31)
                        .addComponent(w4, javax.swing.GroupLayout.PREFERRED_SIZE, 136, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(29, 29, 29)
                        .addComponent(w5, javax.swing.GroupLayout.PREFERRED_SIZE, 136, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(33, 33, 33)
                        .addComponent(w6, javax.swing.GroupLayout.PREFERRED_SIZE, 136, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(30, 30, 30)
                        .addComponent(w7, javax.swing.GroupLayout.PREFERRED_SIZE, 136, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(31, 31, 31)
                        .addComponent(w8, javax.swing.GroupLayout.PREFERRED_SIZE, 136, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jLabel2)
                    .addComponent(jLabel1)
                    .addComponent(jSlider1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel4, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(11, 11, 11)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel3)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(dinnerTxt, javax.swing.GroupLayout.PREFERRED_SIZE, 616, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(breakfastTxt, javax.swing.GroupLayout.PREFERRED_SIZE, 616, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(snaksTxt, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 616, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(lunchTxt, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 616, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                    .addComponent(jSlider2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(jLabel7)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel8))
                    .addComponent(workoutTxt, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(stepTxt, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(362, Short.MAX_VALUE))
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addGap(80, 80, 80)
                    .addComponent(jLabel5)
                    .addContainerGap(1511, Short.MAX_VALUE)))
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addGap(80, 80, 80)
                    .addComponent(jLabel6)
                    .addContainerGap(1520, Short.MAX_VALUE)))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(50, 50, 50)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel2)
                .addGap(108, 108, 108)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(w1, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(w2, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(w3, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(w7, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(w8, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(w4, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(w5, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(w6, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(39, 39, 39)
                .addComponent(jLabel4)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jSlider1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(30, 30, 30)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel8)
                    .addComponent(jLabel7))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jSlider2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(30, 30, 30)
                .addComponent(jLabel3)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(29, 29, 29)
                        .addComponent(breakfastTxt, javax.swing.GroupLayout.PREFERRED_SIZE, 56, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(dinnerTxt, javax.swing.GroupLayout.PREFERRED_SIZE, 56, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(26, 26, 26)
                        .addComponent(lunchTxt, javax.swing.GroupLayout.PREFERRED_SIZE, 56, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(snaksTxt, javax.swing.GroupLayout.PREFERRED_SIZE, 56, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(60, 60, 60)
                .addComponent(workoutTxt, javax.swing.GroupLayout.PREFERRED_SIZE, 62, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(60, 60, 60)
                .addComponent(stepTxt, javax.swing.GroupLayout.PREFERRED_SIZE, 62, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(82, Short.MAX_VALUE))
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addGap(356, 356, 356)
                    .addComponent(jLabel5)
                    .addContainerGap(674, Short.MAX_VALUE)))
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addGap(201, 201, 201)
                    .addComponent(jLabel6)
                    .addContainerGap(829, Short.MAX_VALUE)))
        );
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel breakfastTxt;
    private javax.swing.JLabel dinnerTxt;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JSlider jSlider1;
    private javax.swing.JSlider jSlider2;
    private javax.swing.JLabel lunchTxt;
    private javax.swing.JLabel snaksTxt;
    private javax.swing.JLabel stepTxt;
    private javax.swing.JLabel w1;
    private javax.swing.JLabel w2;
    private javax.swing.JLabel w3;
    private javax.swing.JLabel w4;
    private javax.swing.JLabel w5;
    private javax.swing.JLabel w6;
    private javax.swing.JLabel w7;
    private javax.swing.JLabel w8;
    private javax.swing.JLabel workoutTxt;
    // End of variables declaration//GEN-END:variables
}

