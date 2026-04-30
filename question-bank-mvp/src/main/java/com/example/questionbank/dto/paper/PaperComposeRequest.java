package com.example.questionbank.dto.paper;

import com.example.questionbank.entity.QuestionType;

import java.util.List;

public record PaperComposeRequest(
        String name,
        List<Long> knowledgePointIds,
        QuestionType questionType,
        Integer questionCount,
        Integer totalScore
) {
}
