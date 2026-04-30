package com.example.questionbank.dto.knowledge;

public record KnowledgePointCreateRequest(
        String name,
        String code,
        Long parentId,
        String description
) {
}
