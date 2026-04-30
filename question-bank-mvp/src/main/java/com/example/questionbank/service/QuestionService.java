package com.example.questionbank.service;

import com.example.questionbank.dto.question.QuestionCreateRequest;
import com.example.questionbank.dto.question.QuestionResponse;
import com.example.questionbank.entity.DifficultyLevel;
import com.example.questionbank.entity.KnowledgePoint;
import com.example.questionbank.entity.Question;
import com.example.questionbank.entity.QuestionKnowledgePoint;
import com.example.questionbank.entity.QuestionType;
import io.quarkus.panache.common.Parameters;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.NotFoundException;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

@ApplicationScoped
public class QuestionService {

    @Transactional
    public QuestionResponse create(QuestionCreateRequest request) {
        Question question = new Question();
        question.title = request.title();
        question.content = request.content();
        question.type = request.type();
        question.difficulty = request.difficulty();
        question.score = request.score();
        question.answer = request.answer();
        question.analysis = request.analysis();
        question.status = request.status();
        question.persist();
        return toResponse(question);
    }

    public List<QuestionResponse> list(QuestionType type, DifficultyLevel difficulty, Long knowledgePointId) {
        List<Question> questions = Question.listAll();
        Set<Long> filteredIds = null;
        if (knowledgePointId != null) {
            filteredIds = new HashSet<>();
            for (QuestionKnowledgePoint relation : QuestionKnowledgePoint.list("knowledgePointId", knowledgePointId)) {
                filteredIds.add(relation.questionId);
            }
        }

        List<QuestionResponse> responses = new ArrayList<>();
        for (Question question : questions) {
            if (type != null && question.type != type) {
                continue;
            }
            if (difficulty != null && question.difficulty != difficulty) {
                continue;
            }
            if (filteredIds != null && !filteredIds.contains(question.id)) {
                continue;
            }
            responses.add(toResponse(question));
        }
        return responses;
    }

    public QuestionResponse getById(Long id) {
        Question question = Question.findById(id);
        if (question == null) {
            throw new NotFoundException("Question not found: " + id);
        }
        return toResponse(question);
    }

    @Transactional
    public QuestionResponse bindKnowledgePoints(Long questionId, List<Long> knowledgePointIds) {
        Question question = Question.findById(questionId);
        if (question == null) {
            throw new NotFoundException("Question not found: " + questionId);
        }

        for (Long knowledgePointId : knowledgePointIds) {
            if (KnowledgePoint.findById(knowledgePointId) == null) {
                throw new NotFoundException("Knowledge point not found: " + knowledgePointId);
            }
        }

        QuestionKnowledgePoint.delete("questionId", questionId);
        Set<Long> distinctIds = new LinkedHashSet<>(knowledgePointIds);
        for (Long knowledgePointId : distinctIds) {
            QuestionKnowledgePoint relation = new QuestionKnowledgePoint();
            relation.questionId = questionId;
            relation.knowledgePointId = knowledgePointId;
            relation.persist();
        }
        return toResponse(question);
    }

    public List<Long> getKnowledgePointIds(Long questionId) {
        List<QuestionKnowledgePoint> relations = QuestionKnowledgePoint.list("questionId", questionId);
        List<Long> ids = new ArrayList<>();
        for (QuestionKnowledgePoint relation : relations) {
            ids.add(relation.knowledgePointId);
        }
        return ids;
    }

    public Question getEntity(Long id) {
        Question question = Question.findById(id);
        if (question == null) {
            throw new NotFoundException("Question not found: " + id);
        }
        return question;
    }

    public QuestionResponse toResponse(Question question) {
        QuestionResponse response = new QuestionResponse();
        response.id = question.id;
        response.title = question.title;
        response.content = question.content;
        response.type = question.type;
        response.difficulty = question.difficulty;
        response.score = question.score;
        response.answer = question.answer;
        response.analysis = question.analysis;
        response.status = question.status;
        response.knowledgePointIds = getKnowledgePointIds(question.id);
        return response;
    }
}
