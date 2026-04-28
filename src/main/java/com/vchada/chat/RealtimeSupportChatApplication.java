package com.vchada.chat;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@SpringBootApplication
public class RealtimeSupportChatApplication {
    public static void main(String[] args) {
        SpringApplication.run(RealtimeSupportChatApplication.class, args);
    }
}

@RestController
@RequestMapping("/api")
class ChatController {
    private final List<Conversation> conversations = new ArrayList<>();
    private final List<Message> messages = new ArrayList<>();

    @GetMapping("/conversations")
    List<Conversation> conversations() {
        return conversations;
    }

    @PostMapping("/conversations")
    Conversation start(@Valid @RequestBody ConversationRequest request) {
        Conversation conversation = new Conversation(UUID.randomUUID().toString(), request.customerName(), "OPEN", "unassigned");
        conversations.add(conversation);
        return conversation;
    }

    @GetMapping("/messages")
    List<Message> messages() {
        return messages;
    }

    @PostMapping("/messages")
    Message send(@Valid @RequestBody MessageRequest request) {
        Message message = new Message(UUID.randomUUID().toString(), request.conversationId(), request.sender(), request.body(), Instant.now());
        messages.add(message);
        return message;
    }

    record Conversation(String id, String customerName, String status, String assignedAgent) {
    }

    record Message(String id, String conversationId, String sender, String body, Instant sentAt) {
    }

    record ConversationRequest(@NotBlank String customerName) {
    }

    record MessageRequest(@NotBlank String conversationId, @NotBlank String sender, @NotBlank String body) {
    }
}
