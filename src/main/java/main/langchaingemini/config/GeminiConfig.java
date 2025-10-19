package main.langchaingemini.config;

import dev.langchain4j.model.chat.listener.ChatModelListener;
import main.langchaingemini.logger.LogChatModelListener;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GeminiConfig {
    @Bean
    public ChatModelListener chatModelListener() {
        return new LogChatModelListener();
    }
}
