
package com.tomato.delivery.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import com.tomato.delivery.dto.EvalActorsRequest;
import com.tomato.delivery.dto.EvalActorsResponse;
import com.tomato.delivery.service.EvalActorService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/eval")
public class EvalController {

    private final EvalActorService evalActorService;

    @Value("${app.eval.enabled:false}")
    private boolean evalEnabled;

    public EvalController(EvalActorService evalActorService) {
        this.evalActorService = evalActorService;
    }

    @PostMapping("/actors")
    public EvalActorsResponse createActors(
            @Valid @RequestBody EvalActorsRequest request) {

        if (!evalEnabled) {
            throw new org.springframework.web.server.ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Evaluation endpoint is disabled");
        }

        return evalActorService.createActors(request);
    }
}
