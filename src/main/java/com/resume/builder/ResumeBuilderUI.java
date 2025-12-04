package com.resume.builder;

import com.resume.builder.exceptions.*;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.util.List;
import java.util.regex.Pattern;

public class ResumeBuilderUI extends JFrame {

    private JPanel contentPane;
    private JTextField nameField, ageField, roleField, professionField, educationLevelField, cityField,
            phoneField, emailField, websiteField, linkedinField, experienceField, skillsField, coursesField;
    private JTextArea experienceSummaryArea;
    private JList<ResumeData.EducationBullet> educationList;
    private DefaultListModel<ResumeData.EducationBullet> educationModel;
    private JComboBox<String> templateComboBox;
    private JButton previewButton, exportButton, clearButton, suggestSkillsButton, addEducationButton, removeEducationButton,
            addCustomButton, removeCustomButton;
    private JTextArea previewArea;
    private JTable customTable;
    private DefaultTableModel customModel;
    private TemplateManager templateManager;
    private ExportService exportService;
    private ResumeData resumeData;

    public ResumeBuilderUI() {
        templateManager = new TemplateManager();
        exportService = new ExportService();
        resumeData = new ResumeData();
        initializeUI();
        setupEventHandlers();
    }

    private void initializeUI() {
        setTitle("Resume Builder");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 1000, 700);
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        contentPane.setLayout(new BorderLayout(0, 0));
        setContentPane(contentPane);

        // Input Panel
        JScrollPane inputScroll = new JScrollPane(createInputPanel());
        inputScroll.setPreferredSize(new Dimension(350, 600));
        contentPane.add(inputScroll, BorderLayout.WEST);

        // Preview Panel
        JPanel previewPanel = createPreviewPanel();
        contentPane.add(previewPanel, BorderLayout.CENTER);

        // Control Panel
        JPanel controlPanel = createControlPanel();
        contentPane.add(controlPanel, BorderLayout.SOUTH);

        setVisible(true);
    }

    private JPanel createInputPanel() {
        JPanel inputPanel = new JPanel();
        inputPanel.setLayout(new BoxLayout(inputPanel, BoxLayout.Y_AXIS));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Input Sections"));

        // Personal Information
        inputPanel.add(createSectionPanel("Personal Information", createPersonalPanel()));

        inputPanel.add(Box.createVerticalStrut(10));
        inputPanel.add(new JSeparator(JSeparator.HORIZONTAL));
        inputPanel.add(Box.createVerticalStrut(10));

        // Education
        inputPanel.add(createSectionPanel("Education", createEducationPanel()));

        inputPanel.add(Box.createVerticalStrut(10));
        inputPanel.add(new JSeparator(JSeparator.HORIZONTAL));
        inputPanel.add(Box.createVerticalStrut(10));

        // Skills and Courses
        inputPanel.add(createSectionPanel("Skills and Courses", createSkillsAndCoursesPanel()));

        inputPanel.add(Box.createVerticalStrut(10));
        inputPanel.add(new JSeparator(JSeparator.HORIZONTAL));
        inputPanel.add(Box.createVerticalStrut(10));

        // Experience Summary
        inputPanel.add(createSectionPanel("Experience Summary", createExperienceSummaryPanel()));

        inputPanel.add(Box.createVerticalStrut(10));
        inputPanel.add(new JSeparator(JSeparator.HORIZONTAL));
        inputPanel.add(Box.createVerticalStrut(10));

        // Custom Fields
        inputPanel.add(createSectionPanel("Custom Fields", createCustomFieldsPanel()));

        return inputPanel;
    }

    private JPanel createSectionPanel(String title, Component content) {
        JPanel section = new JPanel(new BorderLayout());
        section.setBorder(BorderFactory.createTitledBorder(title));
        section.add(content, BorderLayout.CENTER);
        return section;
    }

    private JPanel createPersonalPanel() {
        JPanel panel = new JPanel(new GridLayout(0, 2, 5, 5));
        panel.add(new JLabel("Name*:")); panel.add(nameField = new JTextField());
        panel.add(new JLabel("Age*:")); panel.add(ageField = new JTextField());
        panel.add(new JLabel("Role:")); panel.add(roleField = new JTextField());
        panel.add(new JLabel("Profession:")); panel.add(professionField = new JTextField());
        panel.add(new JLabel("Education Level*:")); panel.add(educationLevelField = new JTextField());
        panel.add(new JLabel("City:")); panel.add(cityField = new JTextField());
        panel.add(new JLabel("Phone*:")); panel.add(phoneField = new JTextField());
        panel.add(new JLabel("Email*:")); panel.add(emailField = new JTextField());
        panel.add(new JLabel("Website:")); panel.add(websiteField = new JTextField());
        panel.add(new JLabel("LinkedIn:")); panel.add(linkedinField = new JTextField());
        panel.add(new JLabel("Experience Years:")); panel.add(experienceField = new JTextField());
        return panel;
    }

    private Component createEducationPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        educationModel = new DefaultListModel<>();
        educationList = new JList<>(educationModel);
        educationList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        panel.add(new JScrollPane(educationList), BorderLayout.CENTER);

        JPanel buttons = new JPanel(new FlowLayout());
        addEducationButton = new JButton("Add Education");
        removeEducationButton = new JButton("Remove Education");
        buttons.add(addEducationButton);
        buttons.add(removeEducationButton);
        panel.add(buttons, BorderLayout.SOUTH);
        return panel;
    }

    private Component createSkillsAndCoursesPanel() {
        JPanel panel = new JPanel(new GridLayout(2, 1));
        JPanel coursesP = new JPanel(new FlowLayout());
        coursesP.add(new JLabel("Additional Courses (comma-separated):"));
        coursesP.add(coursesField = new JTextField(15));
        panel.add(coursesP);

        JPanel skillsP = new JPanel(new FlowLayout());
        skillsP.add(new JLabel("Skills (comma-separated):"));
        skillsP.add(skillsField = new JTextField(15));
        suggestSkillsButton = new JButton("Suggest Skills");
        skillsP.add(suggestSkillsButton);
        panel.add(skillsP);
        return panel;
    }

    private Component createExperienceSummaryPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.add(new JLabel("Experience Summary:"), BorderLayout.NORTH);
        experienceSummaryArea = new JTextArea(3, 20);
        experienceSummaryArea.setLineWrap(true);
        experienceSummaryArea.setWrapStyleWord(true);
        panel.add(new JScrollPane(experienceSummaryArea), BorderLayout.CENTER);
        return panel;
    }

    private Component createCustomFieldsPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        customModel = new DefaultTableModel(new String[]{"Key", "Value"}, 0);
        customTable = new JTable(customModel);
        panel.add(new JScrollPane(customTable), BorderLayout.CENTER);

        JPanel buttons = new JPanel(new FlowLayout());
        addCustomButton = new JButton("Add Custom Field");
        removeCustomButton = new JButton("Remove Custom Field");
        buttons.add(addCustomButton);
        buttons.add(removeCustomButton);
        panel.add(buttons, BorderLayout.SOUTH);
        return panel;
    }

    private JPanel createPreviewPanel() {
        JPanel previewPanel = new JPanel(new BorderLayout());
        previewPanel.setBorder(BorderFactory.createTitledBorder("Preview"));
        previewArea = new JTextArea();
        previewArea.setEditable(false);
        previewArea.setFont(new Font("Times New Roman", Font.PLAIN, 13));
        JScrollPane scrollPane = new JScrollPane(previewArea);
        previewPanel.add(scrollPane, BorderLayout.CENTER);
        return previewPanel;
    }

    private JPanel createControlPanel() {
        JPanel controlPanel = new JPanel(new FlowLayout());

        // Template Selector
        List<Template> templates = templateManager.getAllTemplates();
        String[] templateNames = new String[templates.size()];
        for (int i = 0; i < templates.size(); i++) {
            templateNames[i] = templates.get(i).getTemplateName();
        }
        templateComboBox = new JComboBox<>(templateNames);
        if (templateNames.length > 0) {
            templateComboBox.setSelectedIndex(0);
        }
        controlPanel.add(new JLabel("Template:"));
        controlPanel.add(templateComboBox);

        // Buttons
        previewButton = new JButton("Preview");
        exportButton = new JButton("Export");
        clearButton = new JButton("Clear All");

        controlPanel.add(previewButton);
        controlPanel.add(exportButton);
        controlPanel.add(clearButton);

        return controlPanel;
    }

    private void setupEventHandlers() {
        // Template change
        templateComboBox.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String selectedName = (String) templateComboBox.getSelectedItem();
                if (selectedName != null) {
                    try {
                        Template t = templateManager.getTemplateByName(selectedName);
                        resumeData.setSelectedTemplate(t);
                    } catch (TemplateNotFoundException ex) {
                        JOptionPane.showMessageDialog(ResumeBuilderUI.this, "Error: " + ex.getMessage());
                    }
                }
            }
        });

        // Suggest Skills
        suggestSkillsButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String role = roleField.getText().trim();
                if (!role.isEmpty()) {
                    List<String> suggested = templateManager.suggestSkillsForRole(role);
                    skillsField.setText(String.join(", ", suggested));
                    JOptionPane.showMessageDialog(ResumeBuilderUI.this, "Suggested skills for '" + role + "': " + String.join(", ", suggested));
                } else {
                    JOptionPane.showMessageDialog(ResumeBuilderUI.this, "Please enter a role first.");
                }
            }
        });

        // Add Education
        addEducationButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                showAddEducationDialog();
            }
        });

        // Remove Education
        removeEducationButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int index = educationList.getSelectedIndex();
                if (index >= 0) {
                    educationModel.remove(index);
                } else {
                    JOptionPane.showMessageDialog(ResumeBuilderUI.this, "Please select an education entry to remove.");
                }
            }
        });

        // Add Custom
        addCustomButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                showAddCustomDialog();
            }
        });

        // Remove Custom
        removeCustomButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int row = customTable.getSelectedRow();
                if (row >= 0) {
                    customModel.removeRow(row);
                } else {
                    JOptionPane.showMessageDialog(ResumeBuilderUI.this, "Please select a custom field to remove.");
                }
            }
        });

        // Preview
        previewButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    updateResumeDataFromUI();
                    Template selectedTemplate = resumeData.getSelectedTemplate();
                    if (selectedTemplate == null) {
                        JOptionPane.showMessageDialog(ResumeBuilderUI.this, "Please select a template.");
                        return;
                    }
                    String preview = selectedTemplate.render(resumeData);
                    previewArea.setText(preview);
                } catch (InvalidInputException ex) {
                    JOptionPane.showMessageDialog(ResumeBuilderUI.this, "Invalid Input: " + ex.getMessage());
                }
            }
        });

        // Export
        exportButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    updateResumeDataFromUI();
                    Template selectedTemplate = resumeData.getSelectedTemplate();
                    if (selectedTemplate == null) {
                        JOptionPane.showMessageDialog(ResumeBuilderUI.this, "Please select a template.");
                        return;
                    }
                    JFileChooser fileChooser = new JFileChooser();
                    fileChooser.setDialogTitle("Save Resume");
                    if (fileChooser.showSaveDialog(ResumeBuilderUI.this) == JFileChooser.APPROVE_OPTION) {
                        File file = fileChooser.getSelectedFile();
                        String filePath = file.getAbsolutePath();
                        String format;
                        if (filePath.toLowerCase().endsWith(".pdf")) {
                            format = "pdf";
                        } else if (filePath.toLowerCase().endsWith(".docx")) {
                            format = "docx";
                        } else {
                            Object[] options = {"PDF", "DOCX"};
                            int choice = JOptionPane.showOptionDialog(ResumeBuilderUI.this, "Choose format:", "Export Format",
                                    JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, null, options, options[0]);
                            format = (choice == 0) ? "pdf" : "docx";
                            filePath += "." + format;
                        }
                        String basePath = filePath.substring(0, filePath.lastIndexOf("."));
                        exportService.export(resumeData, selectedTemplate, format, basePath);
                        JOptionPane.showMessageDialog(ResumeBuilderUI.this, "Exported to: " + filePath);
                    }
                } catch (InvalidInputException ex) {
                    JOptionPane.showMessageDialog(ResumeBuilderUI.this, "Invalid Input: " + ex.getMessage());
                } catch (ExportFormatException ex) {
                    JOptionPane.showMessageDialog(ResumeBuilderUI.this, "Export error: " + ex.getMessage());
                }
            }
        });

        // Clear
        clearButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                clearAllFields();
                previewArea.setText("");
            }
        });
    }

    private void showAddEducationDialog() {
        JDialog dialog = new JDialog(this, "Add Education Bullet", true);
        dialog.setLayout(new BoxLayout(dialog.getContentPane(), BoxLayout.Y_AXIS));
        dialog.setLocationRelativeTo(this);

        JTextField schoolField = new JTextField(20);
        JTextField degreeField = new JTextField(20);
        JTextField fieldOfStudyField = new JTextField(20);
        JTextField graduationDateField = new JTextField(20);

        addLabeledFieldToDialog(dialog, "School Name:", schoolField);
        addLabeledFieldToDialog(dialog, "Degree:", degreeField);
        addLabeledFieldToDialog(dialog, "Field of Study:", fieldOfStudyField);
        addLabeledFieldToDialog(dialog, "Graduation Date:", graduationDateField);

        JButton okButton = new JButton("Add");
        okButton.addActionListener(ev -> {
            ResumeData.EducationBullet bullet = new ResumeData.EducationBullet(
                    schoolField.getText().trim(),
                    degreeField.getText().trim(),
                    fieldOfStudyField.getText().trim(),
                    graduationDateField.getText().trim()
            );
            educationModel.addElement(bullet);
            dialog.dispose();
        });
        dialog.add(okButton);
        dialog.pack();
        dialog.setVisible(true);
    }

    private void showAddCustomDialog() {
        JDialog dialog = new JDialog(this, "Add Custom Field", true);
        dialog.setLayout(new BoxLayout(dialog.getContentPane(), BoxLayout.Y_AXIS));
        dialog.setLocationRelativeTo(this);

        JTextField keyField = new JTextField(20);
        JTextField valueField = new JTextField(20);

        addLabeledFieldToDialog(dialog, "Key:", keyField);
        addLabeledFieldToDialog(dialog, "Value:", valueField);

        JButton okButton = new JButton("Add");
        okButton.addActionListener(ev -> {
            customModel.addRow(new Object[]{keyField.getText().trim(), valueField.getText().trim()});
            dialog.dispose();
        });
        dialog.add(okButton);
        dialog.pack();
        dialog.setVisible(true);
    }

    private void addLabeledFieldToDialog(JDialog dialog, String label, JTextField field) {
        JPanel subPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        subPanel.add(new JLabel(label));
        subPanel.add(field);
        dialog.add(subPanel);
        dialog.add(Box.createVerticalStrut(5));
    }

    private void updateResumeDataFromUI() throws InvalidInputException {
        // Validate and set Name
        String name = nameField.getText().trim();
        if (name.isEmpty()) {
            throw new InvalidInputException("Name is required.");
        }
        resumeData.setName(name);

        // Validate and set Age
        String ageStr = ageField.getText().trim();
        if (ageStr.isEmpty()) {
            throw new InvalidInputException("Age is required.");
        }
        try {
            resumeData.setAge(Integer.parseInt(ageStr));
        } catch (NumberFormatException ex) {
            throw new InvalidInputException("Age must be a valid number.");
        }

        // Set Role
        resumeData.setRole(roleField.getText().trim());

        // Set Profession
        resumeData.setProfession(professionField.getText().trim());

        // Validate and set Experience Years
        String expStr = experienceField.getText().trim();
        if (!expStr.isEmpty()) {
            try {
                Integer.parseInt(expStr);
                resumeData.setExperience(expStr);
            } catch (NumberFormatException ex) {
                throw new InvalidInputException("Years of Experience must be a valid number.");
            }
        } else {
            resumeData.setExperience(null);
        }

        // Validate and set Education Level
        String eduLevel = educationLevelField.getText().trim();
        if (eduLevel.isEmpty()) {
            throw new InvalidInputException("Education Level is required.");
        }
        resumeData.setEducationLevel(eduLevel);

        // Set City
        resumeData.setCity(cityField.getText().trim());

        // Validate and set Phone
        String phone = phoneField.getText().trim();
        if (phone.isEmpty()) {
            throw new InvalidInputException("Phone is required.");
        }
        if (!Pattern.matches("\\d+", phone)) {
            throw new InvalidInputException("Phone number must contain only digits.");
        }
        resumeData.setPhone(phone);

        // Validate and set Email
        String email = emailField.getText().trim();
        if (email.isEmpty()) {
            throw new InvalidInputException("Email is required.");
        }
        resumeData.setEmail(email);

        // Validate and set Website
        String website = websiteField.getText().trim();
        if (!website.isEmpty() && !website.toLowerCase().endsWith(".com")) {
            throw new InvalidInputException("Website URL must end with .com");
        }
        resumeData.setWebsite(website);

        // Set LinkedIn
        resumeData.setLinkedin(linkedinField.getText().trim());

        // Set Skills
        resumeData.setSkillsFromCommaSeparated(skillsField.getText().trim());

        // Set Courses
        resumeData.setAdditionalCoursesFromCommaSeparated(coursesField.getText().trim());

        // Set Experience Summary
        resumeData.setExperienceSummary(experienceSummaryArea.getText().trim());

        // Education
        resumeData.getEducationList().clear();
        for (int i = 0; i < educationModel.size(); i++) {
            resumeData.addEducationBullet(educationModel.get(i));
        }

        // Custom Fields
        resumeData.getCustomFields().clear();
        for (int i = 0; i < customModel.getRowCount(); i++) {
            String key = (String) customModel.getValueAt(i, 0);
            String value = (String) customModel.getValueAt(i, 1);
            if (key != null && !key.trim().isEmpty()) {
                resumeData.addCustomField(key.trim(), value != null ? value.trim() : "");
            }
        }
    }

    private void clearAllFields() {
        nameField.setText(""); ageField.setText(""); roleField.setText(""); professionField.setText("");
        educationLevelField.setText(""); cityField.setText(""); phoneField.setText(""); emailField.setText("");
        websiteField.setText(""); linkedinField.setText(""); experienceField.setText(""); skillsField.setText("");
        coursesField.setText(""); experienceSummaryArea.setText("");
        educationModel.clear();
        customModel.setRowCount(0);
        if (templateComboBox.getItemCount() > 0) {
            templateComboBox.setSelectedIndex(0);
        }
        resumeData = new ResumeData();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                try {
                    UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
                } catch (Exception e) {
                    e.printStackTrace();
                }
                new ResumeBuilderUI();
            }
        });
    }
}