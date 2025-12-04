package com.resume.builder;

import com.resume.builder.exceptions.InvalidInputException;
import java.util.Arrays;

public class ModernTemplate extends Template {

    public ModernTemplate() {
        super("modern", "Modern Template", "Modern layout", Arrays.asList(
                "name", "age", "profession", "educationLevel", "phone"
        ));
    }

    @Override
    public String render(ResumeData data) throws InvalidInputException {
        StringBuilder sb = new StringBuilder();
        sb.append("=== Modern Resume ===\n");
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

        sb.append("Education:\n");
        for (ResumeData.EducationBullet b : data.getEducationList()) {
            sb.append(" - ").append(b.toString()).append("\n");
        }

        if (!data.getAdditionalCourses().isEmpty()) {
            sb.append("Additional Courses:\n");
            for (String c : data.getAdditionalCourses()) {
                sb.append(" - ").append(c).append("\n");
            }
        }

        if (!data.getSkills().isEmpty()) {
            sb.append("Skills: ").append(String.join(", ", data.getSkills())).append("\n");
        }

        if (data.getExperienceSummary() != null && !data.getExperienceSummary().isBlank()) {
            sb.append("\nExperience Summary:\n").append(data.getExperienceSummary()).append("\n");
        }

        if (!data.getCustomFields().isEmpty()) {
            sb.append("\nCustom Fields:\n");
            data.getCustomFields().forEach((k,v) -> sb.append(k).append(": ").append(v).append("\n"));
        }

        return sb.toString();
    }
}
