package com.example.questionbank.entity;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Lob;
import jakarta.persistence.Table;

@Entity
@Table(name = "paper_compose_record")
public class PaperComposeRecord extends PanacheEntity {

    @Column(nullable = false)
    public String name;

    @Column(name = "question_count", nullable = false)
    public Integer questionCount;

    @Column(name = "total_score", nullable = false)
    public Integer totalScore;

    @Lob
    @Column(name = "question_ids_json", nullable = false)
    public String questionIdsJson;
}
