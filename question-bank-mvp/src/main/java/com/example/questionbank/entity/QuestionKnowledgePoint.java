package com.example.questionbank.entity;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "question_knowledge_point")
public class QuestionKnowledgePoint extends PanacheEntity {

    @Column(name = "question_id", nullable = false)
    public Long questionId;

    @Column(name = "knowledge_point_id", nullable = false)
    public Long knowledgePointId;
}
