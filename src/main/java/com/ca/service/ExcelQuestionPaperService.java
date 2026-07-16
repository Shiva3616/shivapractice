package com.ca.service;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.ca.model.CaFoundationQuestion;

@Service
public class ExcelQuestionPaperService {

    public List<CaFoundationQuestion> readQuestions(MultipartFile file)
            throws Exception {

        List<CaFoundationQuestion> questions = new ArrayList<>();
        DataFormatter formatter = new DataFormatter();

        try (InputStream inputStream = file.getInputStream();
             Workbook workbook = new XSSFWorkbook(inputStream)) {

            Sheet sheet = workbook.getSheetAt(0);

            // Skip row 0 because it has column headings
            for (int rowIndex = 1; rowIndex <= sheet.getLastRowNum(); rowIndex++) {
                Row row = sheet.getRow(rowIndex);

                if (row == null) {
                    continue;
                }

                String questionNo = formatter.formatCellValue(row.getCell(0));
                String marks = formatter.formatCellValue(row.getCell(4));

                if (questionNo.isBlank()) {
                    continue;
                }

                CaFoundationQuestion question = new CaFoundationQuestion(
                    Integer.parseInt(questionNo),
                    formatter.formatCellValue(row.getCell(1)),
                    formatter.formatCellValue(row.getCell(2)),
                    formatter.formatCellValue(row.getCell(3)),
                    Integer.parseInt(marks)
                );

                questions.add(question);
            }
        }

        return questions;
    }
}