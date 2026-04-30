package com.example.questionbank.entity;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "knowledge_point")
public class KnowledgePoint extends PanacheEntity {

    @Column(nullable = false)
    public String name;

    @Column(nullable = false, unique = true)
    public String code;

    @Column(name = "parent_id")
    public Long parentId;

    @Column(length = 1000)
    public String description;
}
