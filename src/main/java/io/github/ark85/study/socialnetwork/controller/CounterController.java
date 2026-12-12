package io.github.ark85.study.socialnetwork.controller;

import io.github.ark85.study.socialnetwork.client.CounterClient;
import io.github.ark85.study.socialnetwork.model.api.response.CounterGetResponse;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(path = "/counter")
@Validated
@AllArgsConstructor
public class CounterController {

    private final CounterClient counterClient;

    @GetMapping(path = "/{counterName}")
    public ResponseEntity<CounterGetResponse> getCounterCount(
            @PathVariable String counterName,
            @RequestHeader("Authorization") String authorization) {
        return ResponseEntity.ok(counterClient.getCounterCount(counterName, authorization));
    }
}
