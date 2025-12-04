package com.resume.builder;

import com.resume.builder.exceptions.*;
import java.util.*;

public class ResumeMakerApp {

    private final TemplateManager templateManager;
    private final ExportService exportService;
    private final ResumeData resumeData;
    private final UserInputHandler userInputHandler;

    public ResumeMakerApp() {
        templateManager = new TemplateManager();
        exportService = new ExportService();
        resumeData = new ResumeData();
        userInputHandler = new UserInputHandler(templateManager, resumeData, exportService);
    }

    public void startApplication() {
        System.out.println("=== Welcome to Resume Builder ===");
        try { 
            userInputHandler.runInteractiveFlow(); 
        }
        catch (TemplateNotFoundException | InvalidInputException | ExportFormatException e) { 
            System.err.println("Error: " + e.getMessage()); 
        }
        System.out.println("=== Thank you for using Resume Builder! ===");
    }

    public static void main(String[] args) { 
        new ResumeMakerApp().startApplication(); 
    }
}
