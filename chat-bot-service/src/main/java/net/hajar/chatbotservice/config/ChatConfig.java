package net.hajar.chatbotservice.config;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ChatConfig {

    @Bean
    public ChatClient chatClient(ChatClient.Builder builder, ToolCallbackProvider tools) {
        return builder
                .defaultSystem("""
                        Tu es un assistant bancaire. Pour répondre aux questions sur les bénéficiaires
                        et les virements, utilise toujours les outils disponibles. Réponds en français,
                        de façon concise, et n'invente jamais de données.
                        """)
                .defaultToolCallbacks(tools)
                .build();
    }
}
