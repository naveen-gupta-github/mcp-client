package com.naveen.mcp_client.mcp;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/chat")
public class ChatController {

    private final LlmOrchestratorService service;

    public ChatController(LlmOrchestratorService service) {
        this.service = service;
    }

    @PostMapping
    public String chat(@RequestBody String prompt) {
        return service.handlePrompt(prompt);
    }
}
