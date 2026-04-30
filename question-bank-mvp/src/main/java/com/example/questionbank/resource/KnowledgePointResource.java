package com.example.questionbank.resource;

import com.example.questionbank.dto.knowledge.KnowledgePointCreateRequest;
import com.example.questionbank.dto.knowledge.KnowledgePointNodeResponse;
import com.example.questionbank.entity.KnowledgePoint;
import com.example.questionbank.service.KnowledgePointService;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.net.URI;
import java.util.List;
import java.util.Map;

@Path("/api/knowledge-points")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class KnowledgePointResource {

    private final KnowledgePointService knowledgePointService;

    public KnowledgePointResource(KnowledgePointService knowledgePointService) {
        this.knowledgePointService = knowledgePointService;
    }

    @POST
    public Response create(KnowledgePointCreateRequest request) {
        KnowledgePoint created = knowledgePointService.create(request);
        return Response.created(URI.create("/api/knowledge-points/" + created.id))
                .entity(Map.of(
                        "id", created.id,
                        "name", created.name,
                        "code", created.code,
                        "parentId", created.parentId,
                        "description", created.description
                ))
                .build();
    }

    @GET
    @Path("/tree")
    public List<KnowledgePointNodeResponse> tree() {
        return knowledgePointService.getTree();
    }
}
