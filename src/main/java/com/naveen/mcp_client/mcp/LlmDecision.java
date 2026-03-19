package com.naveen.mcp_client.mcp;

import java.util.Map;

public record LlmDecision(
        boolean toolRequired,
        String toolName,
        Map<String, Object> arguments,
        String directAnswer
) {}
