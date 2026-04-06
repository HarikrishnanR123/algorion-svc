package io.algorithm.engine.controllers.Controller;


import io.algorithm.codes.models.GraphRequest;
import io.algorithm.engine.controllers.service.PrimsAlgorithmService;
import io.micronaut.http.annotation.Body;
import io.micronaut.http.annotation.Controller;
import io.micronaut.http.annotation.Post;

@Controller("/graph")
public class PrimsAlgorithmController {

    private final PrimsAlgorithmService primService;

    PrimsAlgorithmController(PrimsAlgorithmService primService) {
        this.primService = primService;

    }

    @Post("/prim")
    public int[][] runPrimsAlgorithm(@Body GraphRequest request) {
        return primService.primMST(request.getGraph());

    }
}
