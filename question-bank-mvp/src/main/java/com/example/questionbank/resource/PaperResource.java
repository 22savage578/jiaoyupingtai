package com.example.questionbank.resource;

import com.example.questionbank.dto.paper.PaperComposeRequest;
import com.example.questionbank.dto.paper.PaperComposeResponse;
import com.example.questionbank.entity.PaperComposeRecord;
import com.example.questionbank.service.PaperComposeService;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

import java.util.List;

@Path("/api/papers")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class PaperResource {

    private final PaperComposeService paperComposeService;

    public PaperResource(PaperComposeService paperComposeService) {
        this.paperComposeService = paperComposeService;
    }

    @POST
    @Path("/compose")
    public PaperComposeResponse compose(PaperComposeRequest request) {
        return paperComposeService.compose(request);
    }

    @GET
    @Path("/demo")
    public List<PaperComposeRecord> demo() {
        return paperComposeService.listRecords();
    }
}
