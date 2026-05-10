package com.mcp.demo;

import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.ai.tool.method.MethodToolCallbackProvider;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class McpConfig {

    @Bean
    public ToolCallbackProvider myTools(DevTools myToolService) {
        return MethodToolCallbackProvider.builder()
                .toolObjects(myToolService)
                .build();
    }
}