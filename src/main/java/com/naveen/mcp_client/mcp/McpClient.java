package com.naveen.mcp_client.mcp;

import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.util.Map;

@Component
public class McpClient {

    private final RestClient restClient;

    public McpClient(RestClient.Builder builder) {
        this.restClient = builder
                .baseUrl("http://localhost:9090")
                .build();
    }

    public String listTools() {
        return restClient.get()
                .uri("/sse/tools")
                .retrieve()
                .body(String.class);
    }

    public String callTool(String toolName, Map<String, Object> arguments) {

        Map<String, Object> body = Map.of(
                "toolName", toolName,
                "arguments", arguments
        );

        return restClient.post()
                .uri("/mcp/tools/call")
                .body(body)
                .retrieve()
                .body(String.class);
    }
}
