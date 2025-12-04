package com.resume.builder;

import com.resume.builder.exceptions.InvalidInputException;
import java.util.List;

/**
 * A simple, clean template for resume rendering.
 */
public class SimpleTemplate extends Template {

    public SimpleTemplate() {
        super("simple", "Simple Template", "Simple layout template", List.of(
                "name", "age", "profession", "educationLevel", "phone", "email"
        ));
    }

    @Override
    public String render(ResumeData data) throws InvalidInputException {
        if (data == null) throw new InvalidInputException("ResumeData cannot be null");

        StringBuilder sb = new StringBuilder();

        sb.append("=== ").append(getTemplateName()).append(" ===\n\n");

        sb.append("Name: ").append(data.getName()).append("\n");
        sb.append("Age: ").append(data.getAge()).append("\n");
        sb.append("Profession: ").append(data.getProfession()).append("\n");
        sb.append("Years of Experience: ").append(data.getExperience() != null ? data.getExperience() : "N/A").append("\n");
        sb.append("Education Level: ").append(data.getEducationLevel()).append("\n");
        sb.append("City: ").append(data.getCity()).append("\n");
        sb.append("Phone: ").append(data.getPhone()).append("\n");
        sb.append("Email: ").append(data.getEmail()).append("\n");
        sb.append("Website: ").append(data.getWebsite()).append("\n");
        sb.append("LinkedIn: ").append(data.getLinkedin()).append("\n\n");

        // Education
        sb.append("Education:\n");
        List<ResumeData.EducationBullet> eduList = data.getEducationList();
        if (eduList.isEmpty()) sb.append("  N/A\n");
        else {
            for (ResumeData.EducationBullet b : eduList) {
                sb.append("  - ").append(b.getSchoolName()).append(" | ")
                        .append(b.getDegree()).append(" | ")
                        .append(b.getFieldOfStudy()).append(" | ")
                        .append(b.getGraduationDate()).append("\n");
            }
        }

        // Additional courses
        List<String> courses = data.getAdditionalCourses();
        if (!courses.isEmpty()) {
            sb.append("\nAdditional Courses:\n");
            for (String c : courses) {
                sb.append("  - ").append(c).append("\n");
            }
        }

        // Skills
        List<String> skills = data.getSkills();
        if (!skills.isEmpty()) sb.append("\nSkills: ").append(String.join(", ", skills)).append("\n");

        // Experience Summary
        if (data.getExperienceSummary() != null && !data.getExperienceSummary().isBlank()) {
            sb.append("\nExperience Summary:\n").append(data.getExperienceSummary()).append("\n");
        }

        // Custom fields
        if (!data.getCustomFields().isEmpty()) {
            sb.append("\nCustom Fields:\n");
            data.getCustomFields().forEach((k, v) -> sb.append("  ").append(k).append(": ").append(v).append("\n"));
        }

        sb.append("\n=== End of Resume ===");

        return sb.toString();
    }
}
