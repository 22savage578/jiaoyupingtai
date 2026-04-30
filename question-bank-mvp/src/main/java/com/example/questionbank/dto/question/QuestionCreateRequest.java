package com.example.questionbank.dto.question;

import com.example.questionbank.entity.DifficultyLevel;
import com.example.questionbank.entity.QuestionStatus;
import com.example.questionbank.entity.QuestionType;

public record QuestionCreateRequest(
        String title,
        String content,
        QuestionType type,
        DifficultyLevel difficulty,
        Integer score,
        String answer,
        String analysis,
        QuestionStatus status
) {
}
