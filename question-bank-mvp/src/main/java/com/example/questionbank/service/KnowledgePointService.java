package com.example.questionbank.service;

import com.example.questionbank.dto.knowledge.KnowledgePointCreateRequest;
import com.example.questionbank.dto.knowledge.KnowledgePointNodeResponse;
import com.example.questionbank.entity.KnowledgePoint;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@ApplicationScoped
public class KnowledgePointService {

    @Transactional
    public KnowledgePoint create(KnowledgePointCreateRequest request) {
        KnowledgePoint knowledgePoint = new KnowledgePoint();
        knowledgePoint.name = request.name();
        knowledgePoint.code = request.code();
        knowledgePoint.parentId = request.parentId();
        knowledgePoint.description = request.description();
        knowledgePoint.persist();
        return knowledgePoint;
    }

    public List<KnowledgePointNodeResponse> getTree() {
        List<KnowledgePoint> knowledgePoints = KnowledgePoint.listAll();
        Map<Long, KnowledgePointNodeResponse> nodes = new LinkedHashMap<>();
        for (KnowledgePoint knowledgePoint : knowledgePoints) {
            KnowledgePointNodeResponse response = new KnowledgePointNodeResponse();
            response.id = knowledgePoint.id;
            response.name = knowledgePoint.name;
            response.code = knowledgePoint.code;
            response.parentId = knowledgePoint.parentId;
            response.description = knowledgePoint.description;
            nodes.put(response.id, response);
        }

        List<KnowledgePointNodeResponse> roots = new ArrayList<>();
        for (KnowledgePointNodeResponse node : nodes.values()) {
            if (node.parentId == null) {
                roots.add(node);
            } else {
                KnowledgePointNodeResponse parent = nodes.get(node.parentId);
                if (parent != null) {
                    parent.children.add(node);
                } else {
                    roots.add(node);
                }
            }
        }
        return roots;
    }
}
