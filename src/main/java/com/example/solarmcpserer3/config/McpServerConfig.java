package com.example.solarmcpserer3.config;

import com.example.solarmcpserer3.service.IStudentService;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.ai.tool.method.MethodToolCallbackProvider;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
@Configuration
public class McpServerConfig {
    @Bean
    public ToolCallbackProvider studentToolCallbackProvider(IStudentService studentService) {
        MethodToolCallbackProvider provider = MethodToolCallbackProvider.builder()
                .toolObjects(studentService)
                .build();
        return provider;
    }
}