package com.spring.ollama.config;

import com.spring.ollama.advisors.ChatAdvisor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.SafeGuardAdvisor;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.ai.google.genai.GoogleGenAiChatOptions;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class ChatConfig {

    @Bean
    public ChatClient chatClient(ChatClient.Builder builder) {

        return builder
                .defaultAdvisors(new ChatAdvisor(), new SimpleLoggerAdvisor(), new SafeGuardAdvisor(List.of("card")))
                .defaultSystem("You are a helpful coding assistant. You are expert in coding.")
                .defaultOptions(GoogleGenAiChatOptions.builder()
                        .model("gemini-2.0-flash-001")
                        .temperature(0.3)
                        .maxOutputTokens(5)
                        .build())
                .build();
    }
}
