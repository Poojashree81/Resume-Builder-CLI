package com.resume.builder;

import com.resume.builder.exceptions.*;

import java.util.List;
import java.util.Arrays;
import java.io.FileOutputStream;
import java.io.IOException;

import com.itextpdf.text.Document;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.Chunk;
import com.itextpdf.text.Element;
import com.itextpdf.text.Font;
import com.itextpdf.text.Font.FontFamily;
import com.itextpdf.text.pdf.PdfWriter;

import org.apache.poi.xwpf.usermodel.XWPFDocument;
import org.apache.poi.xwpf.usermodel.XWPFParagraph;
import org.apache.poi.xwpf.usermodel.XWPFRun;

/**
 * ExportService supports DOCX (Apache POI) and PDF (iText).
 * Now fully compatible with new fields: multiple education bullets, courses, skills, experience summary, custom fields.
 */
public class ExportService extends AbstractService {

    private final List<String> supportedFormats = Arrays.asList("pdf", "docx");

    @Override
    public void initialize() { /* no-op */ }

    @Override
    public boolean validate() { return true; }

    /**
     * Export resume using a template to the specified format.
     *
     * @param data     ResumeData containing all info
     * @param template Template to render
     * @param format   "pdf" or "docx"
     * @param filePath Path without extension
     * @throws ExportFormatException if unsupported format or failure
     */
    public void export(ResumeData data, Template template, String format, String filePath) throws ExportFormatException {
        format = format.toLowerCase();
        if (!supportedFormats.contains(format)) {
            throw new ExportFormatException("Unsupported format: " + format);
        }
        try {
            if (format.equals("docx")) exportDocx(data, template, filePath + ".docx");
            else if (format.equals("pdf")) exportPdf(data, template, filePath + ".pdf");
        } catch (Exception e) {
            throw new ExportFormatException("Export failed: " + e.getMessage());
        }
    }

    /**
     * Export to DOCX using Apache POI.
     */
    private void exportDocx(ResumeData data, Template template, String outputPath) throws IOException, InvalidInputException {
        XWPFDocument doc = new XWPFDocument();

        // Title
        XWPFParagraph title = doc.createParagraph();
        XWPFRun run = title.createRun();
        run.setBold(true);
        run.setFontSize(16);
        run.setText("Resume - " + data.getData("name"));
        title.setAlignment(org.apache.poi.xwpf.usermodel.ParagraphAlignment.CENTER);

        // Template name
        XWPFParagraph tname = doc.createParagraph();
        tname.createRun().setText("Template: " + template.getTemplateName());
        tname.createRun().addBreak();

        // Rendered content (all fields including custom)
        String rendered = template.render(data);
        for (String line : rendered.split("\n")) {
            XWPFParagraph p = doc.createParagraph();
            p.createRun().setText(line);
        }

        try (FileOutputStream out = new FileOutputStream(outputPath)) {
            doc.write(out);
        } finally {
            doc.close();
        }

        System.out.println("✅ DOCX exported to " + outputPath);
    }

    /**
     * Export to PDF using iText.
     */
    private void exportPdf(ResumeData data, Template template, String outputPath) throws Exception {
        Document document = new Document();
        PdfWriter.getInstance(document, new FileOutputStream(outputPath));
        document.open();

        // Title
        Font titleFont = new Font(FontFamily.HELVETICA, 16, Font.BOLD);
        Paragraph title = new Paragraph("Resume - " + data.getData("name"), titleFont);
        title.setAlignment(Element.ALIGN_CENTER);
        document.add(title);
        document.add(Chunk.NEWLINE);

        // Template name
        document.add(new Paragraph("Template: " + template.getTemplateName()));
        document.add(Chunk.NEWLINE);

        // Rendered content (all fields including custom)
        String rendered = template.render(data);
        Font body = new Font(FontFamily.HELVETICA, 12, Font.NORMAL);
        for (String line : rendered.split("\n")) {
            document.add(new Paragraph(line, body));
        }

        document.close();
        System.out.println("✅ PDF exported to " + outputPath);
    }
}
