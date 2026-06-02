package fitmate_project;

import fitmate.dao.UserDAO;
import fitmate.model.User;
import fitmate.service.MacroCalculator;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.*;
import java.util.*;

public class EditProfile extends JDialog {

    private User user;
    private Runnable refreshCallback;

    private JTextField ageField;
    private JTextField heightField;
    private JTextField weightField;
    private JTextField workoutDaysField;


    private JLabel bmrLabel;

    private Map<String, String> selections = new HashMap<>();
    private Map<String, java.util.List<JPanel>> groups = new HashMap<>();

    public EditProfile(int userId, Runnable refreshCallback) {

        this.user = new UserDAO().getUserById(userId);
        this.refreshCallback = refreshCallback;

        setTitle("Edit Profile");
        setSize(1300, 950);
        setMinimumSize(new Dimension(1200, 850));
        setLocationRelativeTo(null);
        setModal(true);

        buildUI();
    }

    // ================= UI =================

    private void buildUI() {

        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(new Color(7, 12, 32));
        root.setBorder(new EmptyBorder(30, 60, 30, 60));

        root.add(createContainer(), BorderLayout.CENTER);

        setContentPane(root);
    }

    private JPanel createContainer() {

        JPanel container = new JPanel(new BorderLayout());
        container.setBackground(new Color(14, 22, 40));

        container.add(createScrollableBody(), BorderLayout.CENTER);
        container.add(createFooter(), BorderLayout.SOUTH);

        return container;
    }

    private JScrollPane createScrollableBody() {

        JPanel body = new JPanel(new GridLayout(1, 2, 80, 0));
        body.setOpaque(false);
        body.setBorder(new EmptyBorder(40, 60, 40, 60));

        body.add(createPhysicalStats());
        body.add(createGoalsSection());

        JScrollPane scroll = new JScrollPane(body);
        scroll.setBorder(null);
        scroll.getViewport().setBackground(new Color(14, 22, 40));

        return scroll;
    }

    // ================= LEFT COLUMN =================

  private JPanel createPhysicalStats() {

    JPanel panel = new JPanel();
    panel.setOpaque(false);
    panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

    panel.add(sectionTitle("Physical Stats"));
    panel.add(Box.createVerticalStrut(20));

    ageField = inputField(String.valueOf(user.getAge()));
    heightField = inputField(String.valueOf(user.getHeight()));
    weightField = inputField(String.valueOf(user.getWeight()));
    workoutDaysField = inputField(String.valueOf(user.getWorkoutDays()));

    addLiveListener(ageField);
    addLiveListener(heightField);
    addLiveListener(weightField);

    panel.add(labeled("Age", ageField));
    panel.add(labeled("Height", heightField));
    panel.add(labeled("Weight", weightField));
    panel.add(labeled("Workout Days / Week", workoutDaysField));

    panel.add(Box.createVerticalStrut(25));
    panel.add(sectionTitle("Activity Level"));
    panel.add(Box.createVerticalStrut(15));

    panel.add(selectCard("Sedentary", "activity"));
    panel.add(Box.createVerticalStrut(10));
    panel.add(selectCard("Moderate", "activity"));
    panel.add(Box.createVerticalStrut(10));
    panel.add(selectCard("Active", "activity"));

    setSelectedValue("activity", user.getActivityLevel());

    return panel;
}

    // ================= RIGHT COLUMN =================

    private JPanel createGoalsSection() {

        JPanel panel = new JPanel();
        panel.setOpaque(false);
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        panel.add(sectionTitle("Food Preference"));
        panel.add(Box.createVerticalStrut(15));

        panel.add(selectCard("Vegetarian", "food"));
        panel.add(Box.createVerticalStrut(10));
        panel.add(selectCard("Non Vegetarian", "food"));
        panel.add(Box.createVerticalStrut(10));
        panel.add(selectCard("Vegan", "food"));

        setSelectedValue("food", user.getFoodPreference());

        panel.add(Box.createVerticalStrut(25));
        panel.add(sectionTitle("Fitness Goal"));
        panel.add(Box.createVerticalStrut(15));

        panel.add(selectCard("Weight Loss", "goal"));
        panel.add(Box.createVerticalStrut(10));
        panel.add(selectCard("Muscle Gain", "goal"));
        panel.add(Box.createVerticalStrut(10));
        panel.add(selectCard("Maintenance", "goal"));

        setSelectedValue("goal", user.getFitnessGoal());

        panel.add(Box.createVerticalStrut(30));
        panel.add(sectionTitle("Calculated Metrics"));
        panel.add(Box.createVerticalStrut(10));

        bmrLabel = new JLabel();
        bmrLabel.setForeground(new Color(0,255,136));
        panel.add(bmrLabel);

        updateBMR();

        return panel;
    }

    // ================= FOOTER =================

    private JPanel createFooter() {

        JPanel footer = new JPanel(new BorderLayout());
        footer.setOpaque(false);
        footer.setBorder(new EmptyBorder(20, 60, 20, 60));

        JButton cancel = new JButton("Cancel");
        cancel.addActionListener(e -> dispose());

        JButton save = new JButton("Save Changes");
        save.setBackground(new Color(0,255,136));
        save.setForeground(Color.BLACK);
        save.setFocusPainted(false);

        save.addActionListener(e -> saveChanges());

        footer.add(cancel, BorderLayout.WEST);
        footer.add(save, BorderLayout.EAST);

        return footer;
    }

    // ================= SELECTION CARD =================

    private JPanel selectCard(String title, String group) {

        JPanel card = new JPanel() {
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                        RenderingHints.VALUE_ANTIALIAS_ON);

                boolean selected = title.equals(getSelectedValue(group));

                if (selected) {
                    g2.setColor(new Color(0,255,136,40));
                } else {
                    g2.setColor(new Color(35,45,65));
                }

                g2.fillRoundRect(0,0,getWidth(),getHeight(),18,18);

                if (selected) {
                    g2.setColor(new Color(0,255,136));
                    g2.setStroke(new BasicStroke(2));
                    g2.drawRoundRect(0,0,getWidth()-1,getHeight()-1,18,18);
                }
            }
        };

        card.setOpaque(false);
        card.setMaximumSize(new Dimension(Integer.MAX_VALUE, 60));
        card.setLayout(new BorderLayout());
        card.setBorder(new EmptyBorder(15,20,15,20));

        JLabel label = new JLabel(title);
        label.setForeground(Color.WHITE);

        card.add(label, BorderLayout.WEST);

        card.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                setSelectedValue(group, title);
            }
        });

        registerGroupComponent(group, card);

        return card;
    }

    private void setSelectedValue(String group, String value) {
        selections.put(group, value);

        if (groups.containsKey(group)) {
            for (JPanel p : groups.get(group)) {
                p.repaint();
            }
        }
    }

    private String getSelectedValue(String group) {
        return selections.getOrDefault(group, "");
    }

    private void registerGroupComponent(String group, JPanel panel) {
        groups.computeIfAbsent(group, k -> new ArrayList<>()).add(panel);
    }

    // ================= LIVE =================

    private void updateBMR() {
        try {
            int age = Integer.parseInt(ageField.getText());
            double height = Double.parseDouble(heightField.getText());
            double weight = Double.parseDouble(weightField.getText());

            double bmr = MacroCalculator.calculateBMR(weight, height, age, user.getGender());
            bmrLabel.setText("BMR: " + String.format("%.0f cal", bmr));
        } catch (Exception e) {
            bmrLabel.setText("BMR: —");
        }
    }

    private void addLiveListener(JTextField field) {
        field.getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {
            public void insertUpdate(javax.swing.event.DocumentEvent e) { updateBMR(); }
            public void removeUpdate(javax.swing.event.DocumentEvent e) { updateBMR(); }
            public void changedUpdate(javax.swing.event.DocumentEvent e) { updateBMR(); }
        });
    }

    // ================= SAVE =================

   private void saveChanges() {

    try {

        user.setAge(Integer.parseInt(ageField.getText()));
        user.setHeight(Double.parseDouble(heightField.getText()));
        user.setWeight(Double.parseDouble(weightField.getText()));
        user.setWorkoutDays(Integer.parseInt(workoutDaysField.getText()));

        user.setFoodPreference(getSelectedValue("food"));
        user.setFitnessGoal(getSelectedValue("goal"));
        user.setActivityLevel(getSelectedValue("activity"));

        new UserDAO().updateUser(user);

        GlobalRefresh.triggerRefresh();  // 🔥 IMPORTANT

        dispose();

    } catch (Exception ex) {
        JOptionPane.showMessageDialog(this,
                "Invalid numeric values.",
                "Error",
                JOptionPane.ERROR_MESSAGE);
    }
}


    // ================= UTIL =================

    private JLabel sectionTitle(String text) {
        JLabel label = new JLabel(text);
        label.setForeground(Color.WHITE);
        label.setFont(new Font("SansSerif", Font.BOLD, 18));
        return label;
    }

    private JTextField inputField(String value) {
        JTextField field = new JTextField(value);
        field.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        field.setBackground(new Color(35,45,65));
        field.setForeground(Color.WHITE);
        field.setBorder(new EmptyBorder(8,15,8,15));
        return field;
    }

    private JPanel labeled(String label, JComponent comp) {

        JPanel p = new JPanel();
        p.setOpaque(false);
        p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS));

        JLabel l = new JLabel(label);
        l.setForeground(new Color(150,170,190));

        p.add(l);
        p.add(Box.createVerticalStrut(5));
        p.add(comp);
        p.add(Box.createVerticalStrut(15));

        return p;
    }
}
