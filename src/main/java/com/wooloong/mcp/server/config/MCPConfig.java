package com.wooloong.mcp.server.config;

import com.wooloong.mcp.server.tool.OpenMeteoTool;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.ai.tool.method.MethodToolCallbackProvider;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class MCPConfig {

    @Bean
    public ToolCallbackProvider weatherTool(OpenMeteoTool openMeteoTool) {
        return MethodToolCallbackProvider.builder()
                .toolObjects(openMeteoTool)
                .build();
    }
}
