package com.resume.builder;

import com.resume.builder.exceptions.*;
import java.util.*;

/**
 * Abstract base class for all resume templates.
 * Implements Renderable and requires concrete templates to implement render().
 */
public abstract class Template implements Renderable {

    private final String templateId;
    private final String templateName;
    private final String templateContent; // placeholder or text content
    private final List<String> requiredFields;

    public Template(String id, String name, String content, List<String> requiredFields) {
        this.templateId = id;
        this.templateName = name;
        this.templateContent = content;
        this.requiredFields = new ArrayList<>(requiredFields);
    }

    public String getTemplateId() { return templateId; }
    public String getTemplateName() { return templateName; }
    public String getTemplateContent() { return templateContent; }
    public List<String> getRequiredFields() { return Collections.unmodifiableList(requiredFields); }

    /**
     * Concrete templates must implement this to render ResumeData into a formatted text/string
     * @param data User-entered ResumeData
     * @return Formatted resume as String
     * @throws InvalidInputException if required data is missing
     */
    @Override
    public abstract String render(ResumeData data) throws InvalidInputException;

    /**
     * Helper method for rendering education bullets
     */
    protected String renderEducation(ResumeData data) {
        StringBuilder sb = new StringBuilder();
        if (!data.getEducationList().isEmpty()) {
            sb.append("Education:\n");
            for (ResumeData.EducationBullet e : data.getEducationList()) {
                sb.append(" - ").append(e.toString()).append("\n");
            }
        }
        if (!data.getAdditionalCourses().isEmpty()) {
            sb.append("Additional Courses:\n");
            for (String course : data.getAdditionalCourses()) {
                sb.append(" - ").append(course).append("\n");
            }
        }
        return sb.toString();
    }

    /**
     * Helper method for rendering skills
     */
    protected String renderSkills(ResumeData data) {
        if (!data.getSkills().isEmpty()) {
            return "Skills: " + String.join(", ", data.getSkills()) + "\n";
        }
        return "";
    }

    /**
     * Helper method for rendering experience separately
     */
    protected String renderExperience(ResumeData data) {
        StringBuilder sb = new StringBuilder();
        if (data.getExperience() != null && !data.getExperience().isBlank()) {
            sb.append("Years of Experience: ").append(data.getExperience()).append("\n");
        }
        if (data.getExperienceSummary() != null && !data.getExperienceSummary().isBlank()) {
            sb.append("Professional Summary:\n").append(data.getExperienceSummary()).append("\n");
        }
        return sb.toString();
    }

    /**
     * Helper method for rendering custom fields
     */
    protected String renderCustomFields(ResumeData data) {
        if (!data.getCustomFields().isEmpty()) {
            StringBuilder sb = new StringBuilder();
            data.getCustomFields().forEach((k, v) -> {
                if (v != null && !v.isBlank()) sb.append(k).append(": ").append(v).append("\n");
            });
            return sb.toString();
        }
        return "";
    }

    /**
     * Utility to check if required fields are present
     */
    protected void validateRequiredFields(ResumeData data) throws InvalidInputException {
        for (String field : requiredFields) {
            String value = data.getData(field);
            if (value == null || value.isBlank()) {
                throw new InvalidInputException("Required field missing: " + field);
            }
        }
    }
}
