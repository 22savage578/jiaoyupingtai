package com.example.questionbank.dto.question;

import com.example.questionbank.entity.DifficultyLevel;
import com.example.questionbank.entity.QuestionStatus;
import com.example.questionbank.entity.QuestionType;

import java.util.List;

public class QuestionResponse {
    public Long id;
    public String title;
    public String content;
    public QuestionType type;
    public DifficultyLevel difficulty;
    public Integer score;
    public String answer;
    public String analysis;
    public QuestionStatus status;
    public List<Long> knowledgePointIds;
}
