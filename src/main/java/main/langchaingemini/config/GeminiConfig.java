package main.langchaingemini.config;

import dev.langchain4j.model.chat.listener.ChatModelListener;
import dev.langchain4j.model.googleai.GoogleAiGeminiChatModel;
import dev.langchain4j.rag.content.retriever.ContentRetriever;
import dev.langchain4j.service.AiServices;
import main.langchaingemini.logger.LogChatModelListener;
import main.langchaingemini.service.GeminiService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GeminiConfig {
    @Bean
    public ChatModelListener chatModelListener() {
        return new LogChatModelListener();
    }

    @Bean
    public GeminiService geminiRagService(ContentRetriever contentRetriever, GoogleAiGeminiChatModel googleAiGeminiChatModel) {
        return AiServices.builder(GeminiService.class)
                .chatModel(googleAiGeminiChatModel)
                .contentRetriever(contentRetriever)
                .build();
    }
}
