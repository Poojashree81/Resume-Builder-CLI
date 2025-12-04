package com.resume.builder;

import com.resume.builder.exceptions.TemplateNotFoundException;
import java.util.*;

/**
 * Manages all resume templates and provides suggestions based on role & experience.
 */
public class TemplateManager {

    private final List<Template> templates = new ArrayList<>();

    public TemplateManager() {
        // Add all 4 concrete template instances
        templates.add(new ModernTemplate());
        templates.add(new ClassicTemplate());
        templates.add(new ProfessionalTemplate());
        templates.add(new SimpleTemplate());
    }

    /**
     * Suggest templates based on role and experience.
     * Currently, returns the first 2 templates for demo purposes.
     */
    public List<Template> suggestTemplates(String role, int yearsExp) {
        return templates.subList(0, Math.min(2, templates.size()));
    }

    /** Return all templates */
    public List<Template> getAllTemplates() {
        return Collections.unmodifiableList(templates);
    }

    /**
     * Suggest skills based on role.
     */
    public List<String> suggestSkillsForRole(String role) {
        Map<String, List<String>> roleSkills = new HashMap<>();
        roleSkills.put("Student", Arrays.asList("Communication", "Teamwork"));
        roleSkills.put("Software Engineer", Arrays.asList("Java", "Spring", "SQL"));
        roleSkills.put("Designer", Arrays.asList("Photoshop", "Illustrator", "Figma"));
        roleSkills.put("Data Scientist", Arrays.asList("Python", "Machine Learning", "Statistics"));
        return roleSkills.getOrDefault(role, new ArrayList<>());
    }

    /** Default required fields for input */
    public List<String> getDefaultRequiredFields() {
        return Arrays.asList("name", "age", "profession", "educationLevel", "phone", "email");
    }

    /**
     * Get template by name
     */
    public Template getTemplateByName(String name) throws TemplateNotFoundException {
        for (Template t : templates) {
            if (t.getTemplateName().equalsIgnoreCase(name)) return t;
        }
        throw new TemplateNotFoundException("Template not found: " + name);
    }
}
