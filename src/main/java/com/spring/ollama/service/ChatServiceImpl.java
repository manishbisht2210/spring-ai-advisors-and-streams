package com.spring.ollama.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

@Service
public class ChatServiceImpl implements ChatService {

    private final ChatClient chatClient;

    @Value("classpath:/prompts/user-message.st")
    private Resource userMessage;

    public ChatServiceImpl(ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    @Override
    public String chatTemplate(String query) {
        return this.chatClient
                .prompt()
                .system(system -> system.text("You are helpful coding assistant. You are expert in coding."))
                .user(user -> user.text(this.userMessage).param("concept", query))
                .call()
                .content();
    }

    @Override
    public Flux<String> streamTemplate(String q) {
        return this.chatClient
                .prompt()
                .system(system -> system.text("You are helpful coding assistant. You are expert in coding."))
                .user(user -> user.text(this.userMessage).param("concept", q))
                .stream()
                .content();
    }
}
