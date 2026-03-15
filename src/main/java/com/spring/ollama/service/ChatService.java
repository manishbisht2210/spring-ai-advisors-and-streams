package com.spring.ollama.service;

import reactor.core.publisher.Flux;

public interface ChatService {

    String chatTemplate(String query);

    Flux<String> streamTemplate(String q);
}
