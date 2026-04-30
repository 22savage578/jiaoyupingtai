package com.example.questionbank.entity;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;

@Entity
@Table(name = "question")
public class Question extends PanacheEntity {

    @Column(nullable = false)
    public String title;

    @Column(nullable = false, length = 4000)
    public String content;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    public QuestionType type;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    public DifficultyLevel difficulty;

    @Column(nullable = false)
    public Integer score;

    @Column(nullable = false, length = 2000)
    public String answer;

    @Column(length = 4000)
    public String analysis;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    public QuestionStatus status;
}
