package com.example.questionbank.resource;

import com.example.questionbank.dto.question.QuestionCreateRequest;
import com.example.questionbank.dto.question.QuestionKnowledgePointBindRequest;
import com.example.questionbank.dto.question.QuestionResponse;
import com.example.questionbank.entity.DifficultyLevel;
import com.example.questionbank.entity.QuestionType;
import com.example.questionbank.service.QuestionService;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.net.URI;
import java.util.List;

@Path("/api/questions")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class QuestionResource {

    private final QuestionService questionService;

    public QuestionResource(QuestionService questionService) {
        this.questionService = questionService;
    }

    @POST
    public Response create(QuestionCreateRequest request) {
        QuestionResponse response = questionService.create(request);
        return Response.created(URI.create("/api/questions/" + response.id)).entity(response).build();
    }

    @GET
    public List<QuestionResponse> list(
            @QueryParam("type") QuestionType type,
            @QueryParam("difficulty") DifficultyLevel difficulty,
            @QueryParam("knowledgePointId") Long knowledgePointId) {
        return questionService.list(type, difficulty, knowledgePointId);
    }

    @GET
    @Path("/{id}")
    public QuestionResponse getById(@PathParam("id") Long id) {
        return questionService.getById(id);
    }

    @POST
    @Path("/{id}/knowledge-points")
    public QuestionResponse bindKnowledgePoints(
            @PathParam("id") Long id,
            QuestionKnowledgePointBindRequest request) {
        return questionService.bindKnowledgePoints(id, request.knowledgePointIds());
    }
}
