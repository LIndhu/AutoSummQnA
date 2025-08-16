package com.example.pdfchatbot.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.example.pdfchatbot.controller.service.GeminiService;
import com.example.pdfchatbot.controller.service.PdfService;
import com.example.pdfchatbot.model.QuestionRequest;

@RestController
@RequestMapping("/chat")
public class PdfController {

    @Autowired
    private PdfService pdfService;

    @Autowired
    private GeminiService geminiService;

    @PostMapping("/pdf")
    public ResponseEntity<String> uploadPdf(@RequestParam() MultipartFile file) {
        return ResponseEntity.ok(pdfService.extractAndStore(file));
    }

    @PostMapping("/ask")
    public ResponseEntity<String> askQuestion(@RequestBody QuestionRequest request) {
        String response = geminiService.askGemini(request.getQuestion());
        System.out.println(request.getQuestion());
        return ResponseEntity.ok(response);
    }
}
