package com.example.questionbank.service;

import com.example.questionbank.dto.paper.PaperComposeRequest;
import com.example.questionbank.dto.paper.PaperComposeResponse;
import com.example.questionbank.dto.question.QuestionResponse;
import com.example.questionbank.entity.PaperComposeRecord;
import com.example.questionbank.entity.Question;
import com.example.questionbank.entity.QuestionKnowledgePoint;
import com.example.questionbank.entity.QuestionStatus;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.BadRequestException;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@ApplicationScoped
public class PaperComposeService {

    private final QuestionService questionService;

    public PaperComposeService(QuestionService questionService) {
        this.questionService = questionService;
    }

    @Transactional
    public PaperComposeResponse compose(PaperComposeRequest request) {
        if (request.questionCount() == null || request.questionCount() <= 0) {
            throw new BadRequestException("questionCount must be greater than 0");
        }

        Set<Long> targetKnowledgePointIds = request.knowledgePointIds() == null
                ? Set.of()
                : new HashSet<>(request.knowledgePointIds());

        List<Question> candidates = new ArrayList<>();
        for (Question question : Question.<Question>listAll()) {
            if (question.status != QuestionStatus.PUBLISHED) {
                continue;
            }
            if (request.questionType() != null && question.type != request.questionType()) {
                continue;
            }
            if (!targetKnowledgePointIds.isEmpty()) {
                List<Long> questionKnowledgePointIds = questionService.getKnowledgePointIds(question.id);
                boolean matched = questionKnowledgePointIds.stream().anyMatch(targetKnowledgePointIds::contains);
                if (!matched) {
                    continue;
                }
            }
            candidates.add(question);
        }

        candidates.sort(Comparator.comparingLong(q -> q.id));
        if (candidates.size() < request.questionCount()) {
            throw new BadRequestException("Not enough questions to compose paper");
        }

        List<Question> selected = candidates.subList(0, request.questionCount());
        int totalScore = selected.stream().mapToInt(q -> q.score).sum();
        if (request.totalScore() != null && totalScore != request.totalScore()) {
            throw new BadRequestException("Selected questions do not match requested totalScore");
        }

        PaperComposeRecord record = new PaperComposeRecord();
        record.name = request.name();
        record.questionCount = selected.size();
        record.totalScore = totalScore;
        List<Long> questionIds = selected.stream().map(q -> q.id).toList();
        record.questionIdsJson = questionIds.toString();
        record.persist();

        PaperComposeResponse response = new PaperComposeResponse();
        response.recordId = record.id;
        response.name = record.name;
        response.questionCount = record.questionCount;
        response.totalScore = record.totalScore;
        response.questions = selected.stream().map(questionService::toResponse).toList();
        return response;
    }

    public List<PaperComposeRecord> listRecords() {
        return PaperComposeRecord.listAll();
    }
}
