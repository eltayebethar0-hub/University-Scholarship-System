package gui;

import managers.ScholarshipManager;
import models.*;
import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {
    private ScholarshipManager manager;
    private JTextArea outputArea;

    public MainFrame() {
        manager = new ScholarshipManager();
        setTitle("University Scholarship Management System");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel menuPanel = createMenuPanel();
        add(menuPanel, BorderLayout.NORTH);

        outputArea = new JTextArea();
        outputArea.setEditable(false);
        outputArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane scrollPane = new JScrollPane(outputArea);
        add(scrollPane, BorderLayout.CENTER);

        outputArea.append("Welcome to University Scholarship Management System!\n");
        outputArea.append("================================================\n\n");
    }

    private JPanel createMenuPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(2, 4, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JButton addApplicantBtn = new JButton("Add Applicant");
        JButton addScholarshipBtn = new JButton("Add Scholarship");
        JButton processBtn = new JButton("Process Applications");
        JButton resultsBtn = new JButton("View Results");
        JButton clearBtn = new JButton("Clear Output");
        JButton exitBtn = new JButton("Exit");

        addApplicantBtn.addActionListener(e -> showAddApplicantDialog());
        addScholarshipBtn.addActionListener(e -> showAddScholarshipDialog());
        processBtn.addActionListener(e -> processApplications());
        resultsBtn.addActionListener(e -> viewResults());
        clearBtn.addActionListener(e -> outputArea.setText(""));
        exitBtn.addActionListener(e -> System.exit(0));

        panel.add(addApplicantBtn);
        panel.add(addScholarshipBtn);
        panel.add(processBtn);
        panel.add(resultsBtn);
        panel.add(clearBtn);
        panel.add(exitBtn);

        return panel;
    }

    private void showAddApplicantDialog() {
        JDialog dialog = new JDialog(this, "Add Applicant", true);
        dialog.setSize(400, 400);
        dialog.setLayout(new GridLayout(7, 2, 10, 10));
        dialog.setLocationRelativeTo(this);

        JTextField nameField = new JTextField();
        JTextField idField = new JTextField();
        JTextField emailField = new JTextField();
        JTextField cgpaField = new JTextField();
        JTextField incomeField = new JTextField();
        JTextField activitiesField = new JTextField();

        dialog.add(new JLabel("Name:"));
        dialog.add(nameField);
        dialog.add(new JLabel("ID:"));
        dialog.add(idField);
        dialog.add(new JLabel("Email:"));
        dialog.add(emailField);
        dialog.add(new JLabel("CGPA:"));
        dialog.add(cgpaField);
        dialog.add(new JLabel("Family Income (RM):"));
        dialog.add(incomeField);
        dialog.add(new JLabel("Activities (comma separated):"));
        dialog.add(activitiesField);

        JButton submitBtn = new JButton("Submit");
        JButton cancelBtn = new JButton("Cancel");
        dialog.add(submitBtn);
        dialog.add(cancelBtn);

        submitBtn.addActionListener(e -> {
            try {
                String name = nameField.getText().trim();
                String id = idField.getText().trim();
                String email = emailField.getText().trim();
                double cgpa = Double.parseDouble(cgpaField.getText().trim());
                double income = Double.parseDouble(incomeField.getText().trim());

                if (name.isEmpty() || id.isEmpty() || email.isEmpty()) {
                    JOptionPane.showMessageDialog(dialog, "Name, ID, and Email are required!");
                    return;
                }

                Applicant applicant = new Applicant(name, id, email, cgpa, income);

                String activities = activitiesField.getText().trim();
                if (!activities.isEmpty()) {
                    for (String act : activities.split(",")) {
                        applicant.addActivity(act.trim());
                    }
                }

                manager.addApplicant(applicant);
                outputArea.append("✅ Applicant added: " + name + " (ID: " + id + ")\n");
                dialog.dispose();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(dialog, "Invalid number format! Please check CGPA and Income.");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(dialog, "Error: " + ex.getMessage());
            }
        });

        cancelBtn.addActionListener(e -> dialog.dispose());
        dialog.setVisible(true);
    }

    private void showAddScholarshipDialog() {
        JDialog dialog = new JDialog(this, "Add Scholarship", true);
        dialog.setSize(450, 350);
        dialog.setLayout(new GridLayout(7, 2, 10, 10));
        dialog.setLocationRelativeTo(this);

        JTextField nameField = new JTextField();
        JTextField amountField = new JTextField();
        JTextField slotsField = new JTextField();
        JComboBox<String> typeCombo = new JComboBox<>(new String[]{"Merit", "Need-Based"});
        JTextField criteriaField = new JTextField();

        dialog.add(new JLabel("Scholarship Name:"));
        dialog.add(nameField);
        dialog.add(new JLabel("Amount (RM):"));
        dialog.add(amountField);
        dialog.add(new JLabel("Max Slots:"));
        dialog.add(slotsField);
        dialog.add(new JLabel("Type:"));
        dialog.add(typeCombo);
        dialog.add(new JLabel("Criteria:"));
        dialog.add(new JLabel("(Merit: Min CGPA | Need: Max Income)"));
        dialog.add(new JLabel("Enter Value:"));
        dialog.add(criteriaField);

        JButton submitBtn = new JButton("Submit");
        JButton cancelBtn = new JButton("Cancel");
        dialog.add(submitBtn);
        dialog.add(cancelBtn);

        submitBtn.addActionListener(e -> {
            try {
                String name = nameField.getText().trim();
                double amount = Double.parseDouble(amountField.getText().trim());
                int slots = Integer.parseInt(slotsField.getText().trim());
                double criteria = Double.parseDouble(criteriaField.getText().trim());
                String type = (String) typeCombo.getSelectedItem();

                if (name.isEmpty()) {
                    JOptionPane.showMessageDialog(dialog, "Scholarship name is required!");
                    return;
                }

                Scholarship scholarship;
                if (type.equals("Merit")) {
                    scholarship = new MeritScholarship(name, amount, slots, criteria);
                } else {
                    scholarship = new NeedBasedScholarship(name, amount, slots, criteria);
                }

                manager.addScholarship(scholarship);
                outputArea.append("✅ Scholarship added: " + name + " (" + type + ")\n");
                dialog.dispose();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(dialog, "Invalid number format! Please check Amount, Slots, and Criteria.");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(dialog, "Error: " + ex.getMessage());
            }
        });

        cancelBtn.addActionListener(e -> dialog.dispose());
        dialog.setVisible(true);
    }

    private void processApplications() {
        if (manager.getApplicants().isEmpty() || manager.getScholarships().isEmpty()) {
            outputArea.append("\n⚠️ Please add at least one applicant AND one scholarship first!\n");
            return;
        }
        outputArea.append("\n===== PROCESSING APPLICATIONS =====\n");
        manager.processApplications();
        outputArea.append("✅ Processing complete!\n");
    }

    private void viewResults() {
        if (manager.getAwardedScholarships().isEmpty()) {
            outputArea.append("\n⚠️ No results yet. Please process applications first!\n");
            return;
        }
        outputArea.append("\n===== AWARD RESULTS =====\n");
        manager.displayResults();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new MainFrame().setVisible(true);
        });
    }
}