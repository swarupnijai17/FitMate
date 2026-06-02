/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package fitmate_project;
import fitmate.usersession.UserSession;
import fitmate.dao.DailyTrackingDAO;
import fitmate.model.DailyData;
import java.awt.Dimension;
import javax.swing.ScrollPaneConstants;
import fitmate_project.LoginPage;
/**
 *
 * @author SAHIL PAWAR
 */
public class FitMate_Dashboard extends javax.swing.JFrame {

    /**
     * Creates new form FitMate_Dashboard
     */
     private javax.swing.JLabel activeLabel = null;
     
      // --- Panels for each section ---
    DashboardPanel dashboardPanel=new DashboardPanel();
    MealsPanel mealsPanel=new MealsPanel();
    WorkoutPanel workoutPanel=new WorkoutPanel();
    TrackingPanel trackingPanel;
    ProgressPanel progressPanel=new ProgressPanel();
    ProfilePanel profilePanel=new ProfilePanel();
    
  public FitMate_Dashboard() {
    initComponents();

    // Remove contentPanel from sidebar (NetBeans added it inside)
    hdsidebarPanel.remove(contentPanel);

    // Use BorderLayout for frame
    setLayout(new java.awt.BorderLayout());

    // Sidebar fixed width
    hdsidebarPanel.setPreferredSize(new java.awt.Dimension(300, 0));
    add(hdsidebarPanel, java.awt.BorderLayout.WEST);

    // Content area center
    contentPanel.setLayout(new java.awt.BorderLayout());
    add(contentPanel, java.awt.BorderLayout.CENTER);

    // Add scroll ONLY once
    javax.swing.JScrollPane scrollPane =
            new javax.swing.JScrollPane(dashboardPanel);

    scrollPane.setBorder(null);
    scrollPane.getViewport().setBackground(
            new java.awt.Color(10, 14, 39)
    );

    scrollPane.getVerticalScrollBar().setUnitIncrement(16);
    scrollPane.setHorizontalScrollBarPolicy(
            javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_AS_NEEDED
    );

    contentPanel.add(scrollPane, java.awt.BorderLayout.CENTER);
    
    javax.swing.SwingUtilities.invokeLater(() -> {
    dashboardPanel.refreshDashboard();
});

    // Maximize properly
    setExtendedState(javax.swing.JFrame.MAXIMIZED_BOTH);
    setResizable(true);

    // Menu effects
    addMenuEffect(dashboardTxt);
    addMenuEffect(mealsTxt);
    addMenuEffect(workoutTxt);
    addMenuEffect(trackingTxt);
    addMenuEffect(progressTxt);
    addMenuEffect(profileTxt);
    addLogoutEffect(logoutTxt);
}
    
    // Method to display any panel inside ContentPanel
 private void showPanel(javax.swing.JPanel panel) {

    contentPanel.removeAll();

    javax.swing.JScrollPane scrollPane = new javax.swing.JScrollPane(panel);

    scrollPane.setBorder(null);
    scrollPane.getVerticalScrollBar().setUnitIncrement(16);

    // 🔥 CRITICAL FIX
    scrollPane.setHorizontalScrollBarPolicy(
    ScrollPaneConstants.HORIZONTAL_SCROLLBAR_AS_NEEDED
);


    scrollPane.getViewport().setBackground(new java.awt.Color(10, 14, 39));

    contentPanel.add(scrollPane, java.awt.BorderLayout.CENTER);

    contentPanel.revalidate();
    contentPanel.repaint();
}



    //Hover and Forground Effect :
    // Sidebar Menu Effect (WHITE → GREEN → ACTIVE GREEN)
private void addMenuEffect(javax.swing.JLabel label) {

    java.awt.Color defaultColor = java.awt.Color.WHITE;
    java.awt.Color hoverColor   = new java.awt.Color(2, 210, 118);   // green
    java.awt.Color activeColor  = new java.awt.Color(2, 210, 118);  // green

    label.setForeground(defaultColor);
    label.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

    label.addMouseListener(new java.awt.event.MouseAdapter() {

        @Override
        public void mouseEntered(java.awt.event.MouseEvent e) {
            if (label != activeLabel) {
                label.setForeground(hoverColor);
            }
        }

        @Override
        public void mouseExited(java.awt.event.MouseEvent e) {
            if (label != activeLabel) {
                label.setForeground(defaultColor);
            }
        }

        @Override
        public void mouseClicked(java.awt.event.MouseEvent e) {

            // reset old active
            if (activeLabel != null) {
                activeLabel.setForeground(defaultColor);
            }

            // set new active
            activeLabel = label;
            label.setForeground(activeColor);
        }
    });
}

    //Logout Hover Effect :
    // Logout hover & click effect (RED theme)
private void addLogoutEffect(javax.swing.JLabel label) {

    java.awt.Color defaultColor = new java.awt.Color(255, 51, 51);   // red
    java.awt.Color hoverColor   = new java.awt.Color(200, 0, 0);    // dark red
    java.awt.Color activeColor  = new java.awt.Color(160, 0, 0);    // deeper red

    label.setForeground(defaultColor);
    label.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

    label.addMouseListener(new java.awt.event.MouseAdapter() {

        @Override
        public void mouseEntered(java.awt.event.MouseEvent e) {
            label.setForeground(hoverColor);
        }

        @Override
        public void mouseExited(java.awt.event.MouseEvent e) {
            label.setForeground(defaultColor);
        }

        @Override
        public void mouseClicked(java.awt.event.MouseEvent e) {
            label.setForeground(activeColor);

            // OPTIONAL: confirmation dialog
            int choice = javax.swing.JOptionPane.showConfirmDialog(
                    FitMate_Dashboard.this,
                    "Are you sure you want to logout?",
                    "Logout Confirmation",
                    javax.swing.JOptionPane.YES_NO_OPTION
            );

            if (choice == javax.swing.JOptionPane.YES_OPTION) {
                 fitmate.usersession.UserSession.userId = 0;
                 
                 new LoginPage().setVisible(true);

                 FitMate_Dashboard.this.dispose(); // or open login screen
            } else {
                label.setForeground(defaultColor);
            }
        }
    });
}

private void loadDashboardData() {

    DailyData data =
        DailyTrackingDAO.getTodayData(UserSession.userId);

    if (data == null) {
        System.out.println("No tracking data for today.");
        return;
    }

    System.out.println("Today's Calories: " + data.getCalories());
    System.out.println("Protein: " + data.getProtein());
    System.out.println("Carbs: " + data.getCarbs());
    System.out.println("Fats: " + data.getFats());
}


    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        hdsidebarPanel = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        dashboardTxt = new javax.swing.JLabel();
        mealsTxt = new javax.swing.JLabel();
        workoutTxt = new javax.swing.JLabel();
        trackingTxt = new javax.swing.JLabel();
        progressTxt = new javax.swing.JLabel();
        profileTxt = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        logoutTxt = new javax.swing.JLabel();
        contentPanel = new javax.swing.JPanel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("FitMate Dashboard");

        hdsidebarPanel.setBackground(new java.awt.Color(19, 24, 41));
        hdsidebarPanel.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 0, 1, new java.awt.Color(204, 204, 204)));
        hdsidebarPanel.setForeground(new java.awt.Color(19, 24, 41));

        jLabel1.setFont(new java.awt.Font("Verdana", 1, 48)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(2, 210, 118));
        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/HomePage_Icons/icons8-activity-70.png"))); // NOI18N
        jLabel1.setText("FitMate");

        jLabel3.setForeground(new java.awt.Color(204, 204, 204));
        jLabel3.setText("__________________________________________________\n\n");

        dashboardTxt.setFont(new java.awt.Font("Verdana", 1, 24)); // NOI18N
        dashboardTxt.setForeground(new java.awt.Color(255, 255, 255));
        dashboardTxt.setIcon(new javax.swing.ImageIcon(getClass().getResource("/DashBoard_Icons/icons8-home-45.png"))); // NOI18N
        dashboardTxt.setText(" Dashboard");
        dashboardTxt.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                dashboardTxtMouseClicked(evt);
            }
        });

        mealsTxt.setFont(new java.awt.Font("Verdana", 1, 24)); // NOI18N
        mealsTxt.setForeground(new java.awt.Color(255, 255, 255));
        mealsTxt.setIcon(new javax.swing.ImageIcon(getClass().getResource("/DashBoard_Icons/icons8-apple-45.png"))); // NOI18N
        mealsTxt.setText(" Meals");
        mealsTxt.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                mealsTxtMouseClicked(evt);
            }
        });

        workoutTxt.setFont(new java.awt.Font("Verdana", 1, 24)); // NOI18N
        workoutTxt.setForeground(new java.awt.Color(255, 255, 255));
        workoutTxt.setIcon(new javax.swing.ImageIcon(getClass().getResource("/DashBoard_Icons/icons8-barbell-45.png"))); // NOI18N
        workoutTxt.setText(" Workout");
        workoutTxt.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                workoutTxtMouseClicked(evt);
            }
        });

        trackingTxt.setFont(new java.awt.Font("Verdana", 1, 24)); // NOI18N
        trackingTxt.setForeground(new java.awt.Color(255, 255, 255));
        trackingTxt.setIcon(new javax.swing.ImageIcon(getClass().getResource("/DashBoard_Icons/icons8-sales-growth-45.png"))); // NOI18N
        trackingTxt.setText(" Tracking");
        trackingTxt.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                trackingTxtMouseClicked(evt);
            }
        });

        progressTxt.setFont(new java.awt.Font("Verdana", 1, 24)); // NOI18N
        progressTxt.setForeground(new java.awt.Color(255, 255, 255));
        progressTxt.setIcon(new javax.swing.ImageIcon(getClass().getResource("/DashBoard_Icons/icons8-graph-45.png"))); // NOI18N
        progressTxt.setText(" Progress");
        progressTxt.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                progressTxtMouseClicked(evt);
            }
        });

        profileTxt.setFont(new java.awt.Font("Verdana", 1, 24)); // NOI18N
        profileTxt.setForeground(new java.awt.Color(255, 255, 255));
        profileTxt.setIcon(new javax.swing.ImageIcon(getClass().getResource("/DashBoard_Icons/icons8-user-45.png"))); // NOI18N
        profileTxt.setText(" Profile");
        profileTxt.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                profileTxtMouseClicked(evt);
            }
        });

        jLabel4.setForeground(new java.awt.Color(204, 204, 204));
        jLabel4.setText("__________________________________________________");

        logoutTxt.setBackground(new java.awt.Color(255, 102, 102));
        logoutTxt.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        logoutTxt.setForeground(new java.awt.Color(255, 51, 51));
        logoutTxt.setText("  Logout");

        contentPanel.setBackground(new java.awt.Color(10, 14, 39));
        contentPanel.setPreferredSize(null);

        javax.swing.GroupLayout contentPanelLayout = new javax.swing.GroupLayout(contentPanel);
        contentPanel.setLayout(contentPanelLayout);
        contentPanelLayout.setHorizontalGroup(
            contentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 1562, Short.MAX_VALUE)
        );
        contentPanelLayout.setVerticalGroup(
            contentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 1061, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout hdsidebarPanelLayout = new javax.swing.GroupLayout(hdsidebarPanel);
        hdsidebarPanel.setLayout(hdsidebarPanelLayout);
        hdsidebarPanelLayout.setHorizontalGroup(
            hdsidebarPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(hdsidebarPanelLayout.createSequentialGroup()
                .addGroup(hdsidebarPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(hdsidebarPanelLayout.createSequentialGroup()
                        .addGap(15, 15, 15)
                        .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(hdsidebarPanelLayout.createSequentialGroup()
                        .addGap(22, 22, 22)
                        .addComponent(logoutTxt, javax.swing.GroupLayout.PREFERRED_SIZE, 221, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(hdsidebarPanelLayout.createSequentialGroup()
                        .addGroup(hdsidebarPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 350, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 350, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(hdsidebarPanelLayout.createSequentialGroup()
                                .addGap(22, 22, 22)
                                .addGroup(hdsidebarPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(dashboardTxt, javax.swing.GroupLayout.PREFERRED_SIZE, 292, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGroup(hdsidebarPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                        .addComponent(progressTxt, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(trackingTxt, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(workoutTxt, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(mealsTxt, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(profileTxt, javax.swing.GroupLayout.PREFERRED_SIZE, 292, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 6, Short.MAX_VALUE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(contentPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        hdsidebarPanelLayout.setVerticalGroup(
            hdsidebarPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(hdsidebarPanelLayout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 14, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(dashboardTxt, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(25, 25, 25)
                .addComponent(mealsTxt, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(25, 25, 25)
                .addComponent(workoutTxt, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(25, 25, 25)
                .addComponent(trackingTxt, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(25, 25, 25)
                .addComponent(progressTxt, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(25, 25, 25)
                .addComponent(profileTxt, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 14, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(logoutTxt, javax.swing.GroupLayout.PREFERRED_SIZE, 53, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(8, 8, 8))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, hdsidebarPanelLayout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(contentPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(hdsidebarPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(hdsidebarPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void dashboardTxtMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_dashboardTxtMouseClicked
        // TODO add your handling code here:
               showPanel(dashboardPanel);
    }//GEN-LAST:event_dashboardTxtMouseClicked

    private void mealsTxtMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_mealsTxtMouseClicked
        // TODO add your handling code here:
        showPanel(mealsPanel);
    }//GEN-LAST:event_mealsTxtMouseClicked

    private void workoutTxtMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_workoutTxtMouseClicked
        // TODO add your handling code here:
        showPanel(workoutPanel);
    }//GEN-LAST:event_workoutTxtMouseClicked

    private void trackingTxtMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_trackingTxtMouseClicked
        // TODO add your handling code here:
    if (trackingPanel == null) {
        trackingPanel = new TrackingPanel();
    }

    showPanel(trackingPanel);

    // 🔥 CRITICAL FIX → LOAD AFTER UI IS VISIBLE
    javax.swing.SwingUtilities.invokeLater(() -> {
        trackingPanel.loadTodayTracking();
    });
    }//GEN-LAST:event_trackingTxtMouseClicked

    private void progressTxtMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_progressTxtMouseClicked
        // TODO add your handling code here:
        showPanel(progressPanel);
    }//GEN-LAST:event_progressTxtMouseClicked

    private void profileTxtMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_profileTxtMouseClicked
        // TODO add your handling code here:
        showPanel(profilePanel);
    }//GEN-LAST:event_profileTxtMouseClicked

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(FitMate_Dashboard.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(FitMate_Dashboard.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(FitMate_Dashboard.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(FitMate_Dashboard.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new FitMate_Dashboard().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel contentPanel;
    private javax.swing.JLabel dashboardTxt;
    private javax.swing.JPanel hdsidebarPanel;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel logoutTxt;
    private javax.swing.JLabel mealsTxt;
    private javax.swing.JLabel profileTxt;
    private javax.swing.JLabel progressTxt;
    private javax.swing.JLabel trackingTxt;
    private javax.swing.JLabel workoutTxt;
    // End of variables declaration//GEN-END:variables



public void refreshDashboard() {

    if (dashboardPanel != null) {
        dashboardPanel.refreshDashboard();
    }
}

}