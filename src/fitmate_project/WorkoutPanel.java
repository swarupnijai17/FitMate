/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package fitmate_project;

import javax.swing.SwingUtilities;

/**
 *
 * @author SAHIL PAWAR
 */
public class WorkoutPanel extends javax.swing.JPanel {

    /**
     * Creates new form WorkoutPanel
     */
    public WorkoutPanel() {
        initComponents();
         initializeWorkoutPlan();
         GlobalRefresh.register(() -> {
    SwingUtilities.invokeLater(() -> {
        initializeWorkoutPlan();
        revalidate();
        repaint();
    });
});



    addWorkoutBorderHover(mondayworkoutTxt);
    addWorkoutBorderHover(tueworkoutTxt);
    addWorkoutBorderHover(wedworkoutTxt);
    addWorkoutBorderHover(thusworkoutTxt);
    addWorkoutBorderHover(friworkoutTxt);
    addWorkoutBorderHover(satworkoutTxt);
    addWorkoutBorderHover(sunworkoutTxt);
        
         addWorkoutBorderHover(mondayworkoutTxt);
         addWorkoutBorderHover(tueworkoutTxt);
         addWorkoutBorderHover(wedworkoutTxt);
         addWorkoutBorderHover(thusworkoutTxt);
         addWorkoutBorderHover(friworkoutTxt);
         addWorkoutBorderHover(satworkoutTxt);
         addWorkoutBorderHover(sunworkoutTxt);
    }
    
    private void initializeWorkoutPlan() {

    int workoutDays = fitmate.usersession.UserSession.workoutDays;

    java.time.DayOfWeek today = java.time.LocalDate.now().getDayOfWeek();
    int dayIndex = today.getValue(); // 1 = Monday ... 7 = Sunday

    String[] weeklyPlan = getWeeklyPlan(workoutDays);

    // 🔥 Update Weekly Cards
    mondayworkoutTxt.setText(formatCard("Monday", weeklyPlan[0]));
    tueworkoutTxt.setText(formatCard("Tuesday", weeklyPlan[1]));
    wedworkoutTxt.setText(formatCard("Wednesday", weeklyPlan[2]));
    thusworkoutTxt.setText(formatCard("Thursday", weeklyPlan[3]));
    friworkoutTxt.setText(formatCard("Friday", weeklyPlan[4]));
    satworkoutTxt.setText(formatCard("Saturday", weeklyPlan[5]));
    sunworkoutTxt.setText(formatCard("Sunday", weeklyPlan[6]));

    // 🔥 Update Today's Workout
    String todayWorkout = weeklyPlan[dayIndex - 1];

    jLabel7.setText(todayWorkout); // "Upper Body" label

    updateWorkoutExercises(todayWorkout);
}

    
    private String[] getWeeklyPlan(int days) {

    switch (days) {

        case 3:
            return new String[]{
                "Upper Body",
                "Rest/Cardio",
                "Lower Body",
                "Rest",
                "Full Body",
                "Rest",
                "Rest"
            };

        case 4:
            return new String[]{
                "Upper Body",
                "Lower Body",
                "Rest",
                "Arms",
                "Upper Body",
                "Rest",
                "Rest"
            };

        case 5:
            return new String[]{
                "Upper Body",
                "Lower Body",
                "Rest/Cardio",
                "Arms",
                "Upper Body",
                "Legs & Biceps-Triceps",
                "Rest"
            };

        case 6:
            return new String[]{
                "Upper Body",
                "Lower Body",
                "Push",
                "Pull",
                "Legs",
                "Arms",
                "Rest"
            };

        default:
            return new String[]{
                "Rest","Rest","Rest","Rest","Rest","Rest","Rest"
            };
    }
}

    private String formatCard(String day, String workout) {
    return "<html>" + day + "<br><br>" + workout + "<br><html>";
}

    
    private void updateWorkoutExercises(String workoutType) {

    if (workoutType.equals("Upper Body")) {

        jLabel6.setText("1. Back :");
        jLabel9.setText("2. Chest :");
        jLabel11.setText("3. Shoulder :");

        jLabel12.setText("<html>1. Lat pull down - 2 sets<br>"
                + "2. Chest supported rows - 2 sets<br>"
                + "3. Hyper extensions - 2 sets</html>");

        jLabel8.setText("<html>1. Incline dumbbell press - 2 sets<br>"
                + "2. Flat chest press - 2 sets<br>"
                + "3. Pec deck flys - 2 sets</html>");

        jLabel10.setText("<html>1. Overhead press - 2 sets<br>"
                + "2. Reverse pec deck flys - 2 sets</html>");
    }

    else if (workoutType.equals("Lower Body")) {

        jLabel6.setText("1. Quads :");
        jLabel9.setText("2. Hamstrings :");
        jLabel11.setText("3. Calves :");

        jLabel12.setText("<html>1. Squats - 3 sets<br>"
                + "2. Leg press - 3 sets</html>");

        jLabel8.setText("<html>1. Romanian deadlift - 3 sets<br>"
                + "2. Leg curls - 3 sets</html>");

        jLabel10.setText("<html>1. Standing calf raises - 3 sets</html>");
    }

    else if (workoutType.contains("Rest")) {

        jLabel6.setText("");
        jLabel9.setText("");
        jLabel11.setText("");

        jLabel12.setText("<html><center>Rest Day<br>Light walking or stretching</center></html>");
        jLabel8.setText("");
        jLabel10.setText("");
    }
}


    // Workout label border hover effect (GREY → GREEN)
private void addWorkoutBorderHover(javax.swing.JLabel label) {

    javax.swing.border.Border defaultBorder =
            javax.swing.BorderFactory.createLineBorder(
                    new java.awt.Color(120, 120, 120), // GREY
                    1
            );

    javax.swing.border.Border hoverBorder =
            javax.swing.BorderFactory.createLineBorder(
                    new java.awt.Color(2, 210, 118), // FitMate green
                    2
            );

    label.setBorder(defaultBorder);
    label.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
    label.setOpaque(false);

    label.addMouseListener(new java.awt.event.MouseAdapter() {

        @Override
        public void mouseEntered(java.awt.event.MouseEvent e) {
            label.setBorder(hoverBorder);
        }

        @Override
        public void mouseExited(java.awt.event.MouseEvent e) {
            label.setBorder(defaultBorder);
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

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        mondayworkoutTxt = new javax.swing.JLabel();
        tueworkoutTxt = new javax.swing.JLabel();
        wedworkoutTxt = new javax.swing.JLabel();
        thusworkoutTxt = new javax.swing.JLabel();
        friworkoutTxt = new javax.swing.JLabel();
        satworkoutTxt = new javax.swing.JLabel();
        sunworkoutTxt = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();

        setBackground(new java.awt.Color(10, 14, 39));
        setBorder(javax.swing.BorderFactory.createMatteBorder(0, 1, 0, 0, new java.awt.Color(204, 204, 204)));

        jLabel1.setFont(new java.awt.Font("Verdana", 0, 48)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("Workout Plan");

        jLabel2.setFont(new java.awt.Font("Verdana", 0, 18)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(204, 204, 204));
        jLabel2.setText("Your personalized 5-day weekly workout schedule  ");

        jPanel1.setBackground(new java.awt.Color(11, 49, 81));

        jLabel3.setFont(new java.awt.Font("Verdana", 1, 24)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/DashBoard_Icons/icons8-gym-70.png"))); // NOI18N
        jLabel3.setText("  Today's Workout :");

        jLabel6.setFont(new java.awt.Font("Verdana", 1, 20)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(255, 255, 255));
        jLabel6.setText("1. Back :");

        jLabel7.setFont(new java.awt.Font("Verdana", 1, 24)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(255, 255, 255));
        jLabel7.setText("Upper Body");

        jLabel8.setFont(new java.awt.Font("Verdana", 1, 16)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(255, 255, 255));
        jLabel8.setText("<html>1. Incline dumbell press - 2 sets<br>\n2. Flat chest press -2 sets<br>\n3. Peck deck flys -2 sets</html>");

        jLabel9.setFont(new java.awt.Font("Verdana", 1, 20)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(255, 255, 255));
        jLabel9.setText("2. Chest :");

        jLabel10.setFont(new java.awt.Font("Verdana", 1, 16)); // NOI18N
        jLabel10.setForeground(new java.awt.Color(255, 255, 255));
        jLabel10.setText("<html>1.Over head press - 2 sets<br>\n2. Reverse peck deck flys -2 sets<br></html>");

        jLabel11.setFont(new java.awt.Font("Verdana", 1, 20)); // NOI18N
        jLabel11.setForeground(new java.awt.Color(255, 255, 255));
        jLabel11.setText("3. Shoulder :");

        jLabel12.setFont(new java.awt.Font("Verdana", 1, 16)); // NOI18N
        jLabel12.setForeground(new java.awt.Color(255, 255, 255));
        jLabel12.setText("<html>1. Lat pull down - 2 sets<br>\n2. Chest supported dumbell rows -2 sets<br>\n3. Hyper extensions -2 sets</html>");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(37, 37, 37)
                        .addComponent(jLabel3)
                        .addGap(26, 26, 26)
                        .addComponent(jLabel7))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(89, 89, 89)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel6)
                            .addComponent(jLabel12, javax.swing.GroupLayout.PREFERRED_SIZE, 412, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 412, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel9))
                        .addGap(13, 13, 13)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(8, 8, 8)
                                .addComponent(jLabel11))
                            .addComponent(jLabel10, javax.swing.GroupLayout.PREFERRED_SIZE, 412, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(443, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(jLabel7))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6)
                    .addComponent(jLabel9)
                    .addComponent(jLabel11))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel10, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel12, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(37, Short.MAX_VALUE))
        );

        jLabel4.setFont(new java.awt.Font("Verdana", 1, 24)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(255, 255, 255));
        jLabel4.setText("Weekly Schedule");

        mondayworkoutTxt.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        mondayworkoutTxt.setForeground(new java.awt.Color(255, 255, 255));
        mondayworkoutTxt.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        mondayworkoutTxt.setText("<html>Monday<br><br>Upper body <br><html>");

        tueworkoutTxt.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        tueworkoutTxt.setForeground(new java.awt.Color(255, 255, 255));
        tueworkoutTxt.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        tueworkoutTxt.setText("<html>Tuesday<br><br>Lower body <br> <html>");

        wedworkoutTxt.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        wedworkoutTxt.setForeground(new java.awt.Color(255, 255, 255));
        wedworkoutTxt.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        wedworkoutTxt.setText("<html>Wednesday<br><br>Rest/Cardio <br> <html>");

        thusworkoutTxt.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        thusworkoutTxt.setForeground(new java.awt.Color(255, 255, 255));
        thusworkoutTxt.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        thusworkoutTxt.setText("<html>Thursday<br><br>Arms <br> <html>");

        friworkoutTxt.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        friworkoutTxt.setForeground(new java.awt.Color(255, 255, 255));
        friworkoutTxt.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        friworkoutTxt.setText("<html>Friday<br><br>Upper body <br><html>");

        satworkoutTxt.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        satworkoutTxt.setForeground(new java.awt.Color(255, 255, 255));
        satworkoutTxt.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        satworkoutTxt.setText("<html>Saturday<br><br>Legs & bicep-tricep<br> <html>");

        sunworkoutTxt.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        sunworkoutTxt.setForeground(new java.awt.Color(255, 255, 255));
        sunworkoutTxt.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        sunworkoutTxt.setText("<html>Sunday<br><br>Rest/Cardio<br><html>");

        jLabel5.setFont(new java.awt.Font("Verdana", 1, 30)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(255, 255, 255));
        jLabel5.setText("Daily Step Goal: 7000");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(48, 48, 48)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(mondayworkoutTxt, javax.swing.GroupLayout.DEFAULT_SIZE, 306, Short.MAX_VALUE)
                                    .addComponent(friworkoutTxt))
                                .addGap(27, 27, 27)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(satworkoutTxt, javax.swing.GroupLayout.DEFAULT_SIZE, 278, Short.MAX_VALUE)
                                    .addComponent(tueworkoutTxt))
                                .addGap(26, 26, 26)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(wedworkoutTxt, javax.swing.GroupLayout.DEFAULT_SIZE, 277, Short.MAX_VALUE)
                                    .addComponent(sunworkoutTxt))
                                .addGap(26, 26, 26)
                                .addComponent(thusworkoutTxt, javax.swing.GroupLayout.PREFERRED_SIZE, 280, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(jLabel5)))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(50, 50, 50)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel2)
                            .addComponent(jLabel1)
                            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel4))))
                .addContainerGap(24, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(50, 50, 50)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel2)
                .addGap(31, 31, 31)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(40, 40, 40)
                .addComponent(jLabel4)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(181, 181, 181)
                        .addComponent(friworkoutTxt, javax.swing.GroupLayout.PREFERRED_SIZE, 139, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(mondayworkoutTxt, javax.swing.GroupLayout.PREFERRED_SIZE, 139, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(tueworkoutTxt, javax.swing.GroupLayout.PREFERRED_SIZE, 139, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(wedworkoutTxt, javax.swing.GroupLayout.PREFERRED_SIZE, 139, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(thusworkoutTxt, javax.swing.GroupLayout.PREFERRED_SIZE, 139, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(satworkoutTxt, javax.swing.GroupLayout.PREFERRED_SIZE, 139, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(sunworkoutTxt, javax.swing.GroupLayout.PREFERRED_SIZE, 139, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGap(18, 18, 18)
                .addComponent(jLabel5)
                .addContainerGap(122, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel friworkoutTxt;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JLabel mondayworkoutTxt;
    private javax.swing.JLabel satworkoutTxt;
    private javax.swing.JLabel sunworkoutTxt;
    private javax.swing.JLabel thusworkoutTxt;
    private javax.swing.JLabel tueworkoutTxt;
    private javax.swing.JLabel wedworkoutTxt;
    // End of variables declaration//GEN-END:variables



}
