package com.ca.model;

public class CaFoundationQuestion {

    private int questionNumber;
    private String subject;
    private String chapter;
    private String question;
    private int marks;

    public CaFoundationQuestion(int questionNumber, String subject,
            String chapter, String question, int marks) {
        this.questionNumber = questionNumber;
        this.subject = subject;
        this.chapter = chapter;
        this.question = question;
        this.marks = marks;
    }

    public int getQuestionNumber() {
        return questionNumber;
    }

    public String getSubject() {
        return subject;
    }

    public String getChapter() {
        return chapter;
    }

    public String getQuestion() {
        return question;
    }

    public int getMarks() {
        return marks;
    }
}