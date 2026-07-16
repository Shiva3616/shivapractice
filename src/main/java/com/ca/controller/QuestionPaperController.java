package com.ca.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.ca.model.CaFoundationQuestion;
import com.ca.service.ExcelQuestionPaperService;

@RestController
public class QuestionPaperController {

    private final ExcelQuestionPaperService excelService;

    public QuestionPaperController(ExcelQuestionPaperService excelService) {
        this.excelService = excelService;
    }

    @PostMapping("/upload-question-paper")
    public ResponseEntity<List<CaFoundationQuestion>> upload(
            @RequestParam("file") MultipartFile file) throws Exception {

        return ResponseEntity.ok(excelService.readQuestions(file));
    }
}