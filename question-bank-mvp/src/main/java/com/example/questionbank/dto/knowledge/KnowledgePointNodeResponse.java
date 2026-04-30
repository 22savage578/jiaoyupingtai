package com.example.questionbank.dto.knowledge;

import java.util.ArrayList;
import java.util.List;

public class KnowledgePointNodeResponse {
    public Long id;
    public String name;
    public String code;
    public Long parentId;
    public String description;
    public List<KnowledgePointNodeResponse> children = new ArrayList<>();
}
