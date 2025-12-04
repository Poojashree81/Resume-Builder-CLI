package com.resume.builder;

import com.resume.builder.exceptions.*;
import java.util.*;

public class UserInputHandler {

    private final TemplateManager templateManager;
    private final ResumeData resumeData;
    private final ExportService exportService;
    private final Scanner scanner = new Scanner(System.in);

    public UserInputHandler(TemplateManager tm, ResumeData rd, ExportService es) {
        this.templateManager = tm;
        this.resumeData = rd;
        this.exportService = es;
    }

    public void runInteractiveFlow() throws TemplateNotFoundException, InvalidInputException, ExportFormatException {
        askRoleAndExperience();
        handleTemplateSelection();
        promptForFieldData();
        requestPreviewAndEditLoop();
        chooseExportFormatAndExport();
    }

    // --- Role & Experience ---
    public void askRoleAndExperience() {
        System.out.print("Enter your role (e.g., Software Engineer): ");
        resumeData.setRole(scanner.nextLine().trim());

        int years = -1;
        while (years < 0) {
            System.out.print("Enter years of experience: ");
            try { years = Integer.parseInt(scanner.nextLine().trim()); } 
            catch (NumberFormatException e) { System.out.println("Enter valid number."); }
        }
        resumeData.setExperience(String.valueOf(years));
    }

    // --- Template selection ---
    public void handleTemplateSelection() throws TemplateNotFoundException {
        int yearsExp = Integer.parseInt(resumeData.getExperience());
        List<Template> suggestions = templateManager.suggestTemplates(resumeData.getRole(), yearsExp);

        boolean chosen = false;
        while (!chosen) {
            System.out.println("\nPlease choose a template from suggestions or view all templates:");
            for (int i = 0; i < suggestions.size(); i++)
                System.out.printf("%d. %s\n", i + 1, suggestions.get(i).getTemplateName());
            System.out.printf("%d. View all templates\n", suggestions.size() + 1);

            int pick = -1;
            try { pick = Integer.parseInt(scanner.nextLine().trim()); } catch (Exception e) {}

            if (pick == suggestions.size() + 1) { // User chose "View all templates"
                List<Template> all = templateManager.getAllTemplates();
                System.out.println("All available templates:");
                for (int i = 0; i < all.size(); i++)
                    System.out.printf("%d. %s\n", i + 1, all.get(i).getTemplateName());

                boolean validPick = false;
                while (!validPick) {
                    System.out.print("Choose template number from the list above: ");
                    try {
                        pick = Integer.parseInt(scanner.nextLine().trim());
                        if (pick >= 1 && pick <= all.size()) {
                            resumeData.setSelectedTemplate(all.get(pick - 1));
                            chosen = true;
                            validPick = true;
                        } else {
                            System.out.println("Invalid number, try again.");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Enter a valid number.");
                    }
                }
            } else if (pick >= 1 && pick <= suggestions.size()) {
                resumeData.setSelectedTemplate(suggestions.get(pick - 1));
                chosen = true;
            } else {
                System.out.println("Invalid selection, try again.");
            }
        }
        System.out.println("Selected template: " + resumeData.getSelectedTemplate().getTemplateName());
    }

    // --- Prompt for fields including education bullets ---
    public void promptForFieldData() {
        System.out.println("\nEnter your details (mandatory fields marked *)");
        resumeData.setName(promptMandatory("Name*"));
        resumeData.setAge(Integer.parseInt(promptMandatory("Age*")));
        resumeData.setProfession(promptOptional("Profession"));
        resumeData.setEducationLevel(promptMandatory("Education Level*"));
        resumeData.setCity(promptOptional("City"));
        resumeData.setPhone(promptMandatory("Phone*"));
        resumeData.setEmail(promptMandatory("Email*"));
        resumeData.setWebsite(promptOptional("Website"));
        resumeData.setLinkedin(promptOptional("LinkedIn"));

        // Education
        boolean more = true;
        while (more) {
            System.out.println("\nEnter education bullet:");
            String school = promptMandatory("School name");
            String degree = promptMandatory("Degree");
            String field = promptMandatory("Field of study");
            String grad = promptMandatory("Graduation date");
            resumeData.addEducationBullet(new ResumeData.EducationBullet(school, degree, field, grad));

            System.out.print("Do you want to add more education? (y/n): ");
            more = scanner.nextLine().trim().equalsIgnoreCase("y");
        }

        // Additional courses
        System.out.print("Additional courses (comma-separated, optional): ");
        resumeData.setAdditionalCoursesFromCommaSeparated(scanner.nextLine().trim());

        // Skills
        List<String> suggestedSkills = templateManager.suggestSkillsForRole(resumeData.getRole());
        System.out.println("Suggested skills for " + resumeData.getRole() + ": " + suggestedSkills);
        System.out.print("Enter skills (comma-separated): ");
        resumeData.setSkillsFromCommaSeparated(scanner.nextLine().trim());

        // Separate fields: Experience and Summary (both optional)
        System.out.println("\nTalk about your experience (optional, press Enter to skip):");
        String exp = scanner.nextLine().trim();
        resumeData.setExperienceSummary(exp.isBlank() ? null : exp);

        System.out.println("Write a personal summary (optional, press Enter to skip):");
        String sum = scanner.nextLine().trim();
        resumeData.addCustomField("summary", sum.isBlank() ? null : sum);
    }

    private String promptMandatory(String field) {
        String val = "";
        while (val.isBlank()) { System.out.print(field + ": "); val = scanner.nextLine().trim(); }
        return val;
    }

    private String promptOptional(String field) { System.out.print(field + ": "); return scanner.nextLine().trim(); }

    // --- Preview & edit ---
    public void requestPreviewAndEditLoop() throws InvalidInputException, TemplateNotFoundException {
        boolean done = false;
        while (!done) {
            Template template = resumeData.getSelectedTemplate();
            if (template == null) throw new InvalidInputException("No template selected.");

            System.out.println("\n=== Resume Preview ===");
            System.out.println(template.render(resumeData));
            System.out.println("=== End Preview ===\n");

            System.out.print("Do you want to (e)dit fields, (c)hange template, or (p)roceed to export? (e/c/p): ");
            String choice = scanner.nextLine().trim().toLowerCase();

            switch (choice) {
                case "e": processEditing(); break;
                case "c": handleTemplateSelection(); break;
                case "p": done = true; break;
                default: System.out.println("Please choose e, c, or p.");
            }
        }
    }

    public void processEditing() {
        System.out.println("Which field to edit? (name, age, contactInfo, education, skills, experienceSummary, custom)");
        String field = scanner.nextLine().trim().toLowerCase();

        switch (field) {
            case "name": case "age": case "contactinfo": case "education":
                System.out.print("Enter new value: "); resumeData.updateData(field, scanner.nextLine().trim()); break;
            case "skills":
                System.out.print("Enter comma-separated skills: "); resumeData.setSkillsFromCommaSeparated(scanner.nextLine().trim()); break;
            case "experiencesummary":
                System.out.print("Enter experience summary: "); resumeData.setExperienceSummary(scanner.nextLine().trim()); break;
            case "custom":
                System.out.println("Current custom fields: " + resumeData.getCustomFields());
                System.out.print("Add or remove? (a/r): ");
                String ar = scanner.nextLine().trim().toLowerCase();
                if (ar.equals("a")) {
                    System.out.print("Field name: "); String fn = scanner.nextLine().trim();
                    System.out.print("Value: "); String fv = scanner.nextLine().trim();
                    resumeData.addCustomField(fn, fv);
                } else if (ar.equals("r")) {
                    System.out.print("Field name to remove: "); resumeData.removeCustomField(scanner.nextLine().trim());
                }
                break;
            default: System.out.println("Unknown field.");
        }
    }

    public void chooseExportFormatAndExport() throws ExportFormatException {
        System.out.print("Choose export format (pdf/docx): "); String format = scanner.nextLine().trim().toLowerCase();
        System.out.print("Enter file name (without extension): "); String fname = scanner.nextLine().trim();
        if (fname.isBlank()) fname = "resume_output";
        exportService.export(resumeData, resumeData.getSelectedTemplate(), format, fname);
    }
}
