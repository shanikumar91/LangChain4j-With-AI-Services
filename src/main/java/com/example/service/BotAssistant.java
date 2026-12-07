package com.example.service;

import dev.langchain4j.service.SystemMessage;

public interface BotAssistant {
    @SystemMessage(fromResource = "ai-system-prompt.txt")
    String getResponse(String input);
}
