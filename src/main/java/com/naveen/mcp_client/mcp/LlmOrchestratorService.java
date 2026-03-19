package com.naveen.mcp_client.mcp;

import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.stereotype.Service;

@Service
public class LlmOrchestratorService {

    private final ChatClient chatClient;

    public LlmOrchestratorService(ChatClient.Builder builder,
                                  ToolCallbackProvider toolCallbackProvider) {
        this.chatClient = builder
                .defaultToolCallbacks(toolCallbackProvider) // all MCP tools auto-registered
                .build();
    }

    public String handlePrompt(String userPrompt) {
        return chatClient.prompt()
                .user(userPrompt)
                .call()
                .content();
    }
}
