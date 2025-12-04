# Resume-Builder-CLI
Resume Builder: A Maven-based Java CLI app for crafting professional resumes. Interactive prompts gather personal info, education, skills, and custom fields. Choose from templates, preview, and export to PDF/DOCX. Showcases OOP (encapsulation, inheritance, polymorphism, abstraction, generics), validation, exceptions, and collections.

# Features
* Interactive CLI: Guided input for personal info, education (multi-bullets), skills (with suggestions), custom fields; validation (e.g., age 0-150, 10-digit phone).
* Templates: 4 layouts (Classic, Modern, Professional, Simple) with required field checks.
* Preview & Edit: Live console preview; edit standard/custom fields, templates.
* Export: PDF (iText) or DOCX (Apache POI) with formatted sections.
* OOP Focus: ResumeData (encapsulation), Template hierarchy (inheritance/overriding), Renderable interface (abstraction), DataStore<T> (generics), custom exceptions.

# Prerequisites
* Java 13+
* Maven 3.6+

# Installation
<h3>Clone repo:</h3>
<p>git clone https://github.com/yourusername/resumebuilder.git</p>
<p>cd resumebuilder</p>

<h3>Build:</h3>
<p>mvn clean compile</p>

# Usage
<h3>Run:</h3>
<p>mvn exec:java -Dexec.mainClass="com.resume.builder.ResumeMakerApp"</p>

<h3>Workflow:</h3>
* Enter role/experience.
* Select template (suggestions based on input).
* Input details (mandatory/optional).
* Preview/edit.
* Export (PDF/DOCX).

# Dependencies
iText (PDF), Apache POI (DOCX), Commons-IO, JUnit, Log4j2.