package com.example.pdfchatbot.controller.service;


import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

@Service
public class PdfService {

    public static final List<String> chunks = new ArrayList<>();

    public String extractAndStore(MultipartFile file) {
        try (InputStream is = file.getInputStream(); PDDocument doc = PDDocument.load(is)) {
            String text = new PDFTextStripper().getText(doc);
            chunks.clear();
            int chunkSize = 500;
            for (int i = 0; i < text.length(); i += chunkSize) {
                int end = Math.min(i + chunkSize, text.length());
                chunks.add(text.substring(i, end));
            }
            return "PDF processed. " + chunks.size() + " chunks stored.";
        } catch (Exception e) {
            return "Error processing PDF: " + e.getMessage();
        }
    }
}
