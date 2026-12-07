package com.example.service;
import com.example.dto.StudyPlan;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.ollama.OllamaChatModel;
import dev.langchain4j.service.AiServices;

import java.time.Duration;

public class ChatHelper {
    public static String getResponse(String input){
        ChatModel chatModel = OllamaChatModel.builder()
                .baseUrl("http://localhost:11434")
                .modelName("llama3.2:latest")
                .timeout(Duration.ofMinutes(5))
                .temperature(0.7)
                .build();

        BotAssistant botAssistant = AiServices.create(BotAssistant.class, chatModel);
        return botAssistant.getResponse(input);

    }

    public static StudyPlan prepareStudyPlan(String topic){
        ChatModel chatModel = OllamaChatModel.builder()
                .baseUrl("http://localhost:11434")
                .modelName("llama3.2:latest")
                .timeout(Duration.ofMinutes(5))
                .temperature(0.7)
                .build();

        StudyPlannerAssistant studyPlanner = AiServices.create(StudyPlannerAssistant.class, chatModel);
        return studyPlanner.getStudyPlan(topic);

    }
}
