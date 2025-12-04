package com.resume.builder;

import java.util.*;

/**
 * Stores all data entered by the user for resume generation.
 */
public class ResumeData {

    private String name;
    private Integer age;
    private String role;
    private String experience; // Years of experience as string
    private List<String> skills = new ArrayList<>();
    private String educationLevel;
    private String profession;
    private String city;
    private String phone;
    private String email;
    private String website;
    private String linkedin;
    private List<EducationBullet> educationList = new ArrayList<>();
    private List<String> additionalCourses = new ArrayList<>();
    private String experienceSummary; // Detailed description / summary
    private Map<String, String> customFields = new LinkedHashMap<>();
    private Template selectedTemplate;

    public ResumeData() {}

    // --- Getters / Setters ---
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Integer getAge() { return age; }
    public void setAge(Integer age) { this.age = age; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }

    public String getExperience() { return experience; }
    public void setExperience(String experience) { this.experience = experience; }

    public List<String> getSkills() { return skills; }
    public void setSkillsFromCommaSeparated(String csv) {
        skills.clear();
        if (csv == null || csv.isBlank()) return;
        for (String s : csv.split(",")) {
            if (!s.trim().isEmpty()) skills.add(s.trim());
        }
    }

    public String getEducationLevel() { return educationLevel; }
    public void setEducationLevel(String educationLevel) { this.educationLevel = educationLevel; }

    public String getProfession() { return profession; }
    public void setProfession(String profession) { this.profession = profession; }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getWebsite() { return website; }
    public void setWebsite(String website) { this.website = website; }

    public String getLinkedin() { return linkedin; }
    public void setLinkedin(String linkedin) { this.linkedin = linkedin; }

    public List<EducationBullet> getEducationList() { return educationList; }
    public void addEducationBullet(EducationBullet b) { educationList.add(b); }
    public void removeEducationBullet(int index) { if (index >= 0 && index < educationList.size()) educationList.remove(index); }

    public List<String> getAdditionalCourses() { return additionalCourses; }
    public void setAdditionalCoursesFromCommaSeparated(String csv) {
        additionalCourses.clear();
        if (csv == null || csv.isBlank()) return;
        for (String s : csv.split(",")) {
            if (!s.trim().isEmpty()) additionalCourses.add(s.trim());
        }
    }

    public String getExperienceSummary() { return experienceSummary; }
    public void setExperienceSummary(String experienceSummary) { this.experienceSummary = experienceSummary; }

    public Map<String, String> getCustomFields() { return customFields; }
    public void addCustomField(String k, String v) { customFields.put(k, v); }
    public void removeCustomField(String k) { customFields.remove(k); }

    public Template getSelectedTemplate() { return selectedTemplate; }
    public void setSelectedTemplate(Template t) { this.selectedTemplate = t; }

    // --- Generic API for templates / UserInputHandler ---
    public void updateData(String field, String value) {
        if (field == null) return;
        switch (field.toLowerCase()) {
            case "name": setName(value); break;
            case "age":
                try { setAge(value == null || value.isBlank() ? null : Integer.parseInt(value)); } 
                catch (NumberFormatException e) { setAge(null); }
                break;
            case "role": setRole(value); break;
            case "experience": setExperience(value); break;
            case "skills": setSkillsFromCommaSeparated(value); break;
            case "educationlevel": setEducationLevel(value); break;
            case "profession": setProfession(value); break;
            case "city": setCity(value); break;
            case "phone": setPhone(value); break;
            case "email": setEmail(value); break;
            case "website": setWebsite(value); break;
            case "linkedin": setLinkedin(value); break;
            case "experiencesummary": setExperienceSummary(value); break;
            default:
                if (value == null) customFields.remove(field);
                else customFields.put(field, value);
        }
    }

    public String getData(String field) {
        if (field == null) return "";
        switch (field.toLowerCase()) {
            case "name": return name == null ? "" : name;
            case "age": return age == null ? "" : age.toString();
            case "role": return role == null ? "" : role;
            case "experience": return experience == null ? "" : experience;
            case "skills": return skills.isEmpty() ? "" : String.join(", ", skills);
            case "educationlevel": return educationLevel == null ? "" : educationLevel;
            case "profession": return profession == null ? "" : profession;
            case "city": return city == null ? "" : city;
            case "phone": return phone == null ? "" : phone;
            case "email": return email == null ? "" : email;
            case "website": return website == null ? "" : website;
            case "linkedin": return linkedin == null ? "" : linkedin;
            case "experiencesummary": return experienceSummary == null ? "" : experienceSummary;
            default: return customFields.getOrDefault(field, "");
        }
    }

    /** Inner class for education bullets */
    public static class EducationBullet {
        private String schoolName;
        private String degree;
        private String fieldOfStudy;
        private String graduationDate;

        public EducationBullet(String schoolName, String degree, String fieldOfStudy, String graduationDate) {
            this.schoolName = schoolName;
            this.degree = degree;
            this.fieldOfStudy = fieldOfStudy;
            this.graduationDate = graduationDate;
        }

        public String getSchoolName() { return schoolName; }
        public String getDegree() { return degree; }
        public String getFieldOfStudy() { return fieldOfStudy; }
        public String getGraduationDate() { return graduationDate; }

        @Override
        public String toString() {
            return String.format("%s | %s | %s | %s", schoolName, degree, fieldOfStudy, graduationDate);
        }
    }
}
