package io.github.ark85.study.socialnetwork.controller;

import io.github.ark85.study.socialnetwork.client.DialogClient;
import io.github.ark85.study.socialnetwork.model.api.request.DialogMessageSendRequest;
import io.github.ark85.study.socialnetwork.model.api.response.DialogMessageGetResponse;
import io.github.ark85.study.socialnetwork.model.api.response.DialogMessageSendResponse;
import io.github.ark85.study.socialnetwork.service.UserService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping(path = "/dialog")
@Validated
@AllArgsConstructor
public class DialogController {

    private final DialogClient dialogClient;
    private final UserService userService;

    @PostMapping(path = "/{userId}/send")
    public ResponseEntity<DialogMessageSendResponse> sendMessage(
            @PathVariable UUID userId, @RequestBody @Valid DialogMessageSendRequest dialogMessageSendRequest,
            @RequestHeader("Authorization") String authorization) {
        // checks if toUser exists
        userService.getUserById(userId);
        return ResponseEntity.ok(dialogClient.sendMessage(userId, dialogMessageSendRequest, authorization));
    }

    @GetMapping(path = "/{userId}/list")
    public ResponseEntity<List<DialogMessageGetResponse>> getMessages(
            @PathVariable UUID userId, @RequestHeader("Authorization") String authorization) {
        return ResponseEntity.ok(dialogClient.getMessages(userId, authorization));
    }

    @PostMapping(path = "/{userId}/read")
    public ResponseEntity<Void> readMessages(
            @PathVariable UUID userId, @RequestHeader("Authorization") String authorization) {
        // checks if toUser exists
        userService.getUserById(userId);
        dialogClient.readMessages(userId, authorization);
        return ResponseEntity.ok().build();
    }
}
