package com.example.questionbank.dto.paper;

import com.example.questionbank.dto.question.QuestionResponse;

import java.util.List;

public class PaperComposeResponse {
    public Long recordId;
    public String name;
    public Integer questionCount;
    public Integer totalScore;
    public List<QuestionResponse> questions;
}
