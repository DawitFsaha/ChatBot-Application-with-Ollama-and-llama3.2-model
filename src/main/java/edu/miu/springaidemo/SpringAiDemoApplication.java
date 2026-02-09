package edu.miu.springaidemo;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.memory.InMemoryChatMemory;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class SpringAiDemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(SpringAiDemoApplication.class, args);
    }

    @Bean
    public ChatClient chatClient(ChatModel chatModel) {
        ChatMemory chatMemory = new InMemoryChatMemory();
        return ChatClient.builder(chatModel)
                .defaultSystem("You are a helpful assistant. Answer questions directly and helpfully. When asked about weather, use the available weather tool.")
                .defaultAdvisors(new MessageChatMemoryAdvisor(chatMemory))
                .defaultTools(new WeatherTool())
                .build();
    }
}
