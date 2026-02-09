# Spring AI ChatBot Application with Ollama and llama3.2 model

## Description

This is a Spring Boot application that demonstrates Spring AI's tool calling capabilities. It provides a simple chat REST API that integrates with Ollama's llama3.2 model and includes a custom `WeatherTool` that returns randomized weather forecasts.

### Features:
- **Chat Memory**: Maintains conversation context using `MessageChatMemoryAdvisor`
- **Weather Tool**: Custom tool that provides weather forecasts for any location
- **Ollama Integration**: Connects to local Ollama instance running llama3.2
- **OpenAI Compatible**: Can be switched to use OpenAI-compatible API

## Prerequisites

- Java 21
- Maven 3.8+
- Docker and Docker Compose (for running Ollama)
- OR a locally installed Ollama with llama3.2 model

## Quick Start with Docker

1. Start Ollama using Docker Compose:
```bash
docker-compose up -d
```

2. Wait for the model to be pulled (check logs):
```bash
docker logs -f ollama-pull
```

3. Once the model is ready, run the Spring Boot application:
```bash
mvn spring-boot:run
```

## Running Without Docker

If you have Ollama installed locally:

1. Make sure Ollama is running:
```bash
ollama serve
```

2. Pull the llama3.2 model:
```bash
ollama pull llama3.2
```

3. Run the Spring Boot application:
```bash
mvn spring-boot:run
```

## Testing the Application

### Test Basic Chat
```bash
curl -G "http://localhost:8080/chat" --data-urlencode "prompt=What is the capital of France?"
```

### Test Chat Memory
```bash
curl -G "http://localhost:8080/chat" --data-urlencode "prompt=Which country did I just ask about?"
```

### Test Weather Tool
```bash
curl -G "http://localhost:8080/chat" --data-urlencode "prompt=Can you tell me the weather forecast for Fairfield, IA?"
```

## Switching to OpenAI API

To use the OpenAI-compatible API instead of the native Ollama integration:

1. In `pom.xml`, comment out the ollama dependency and uncomment the openai dependency:
```xml
<!-- Comment out -->
<!-- <dependency>
    <groupId>org.springframework.ai</groupId>
    <artifactId>spring-ai-starter-model-ollama</artifactId>
</dependency> -->

<!-- Uncomment -->
<dependency>
    <groupId>org.springframework.ai</groupId>
    <artifactId>spring-ai-starter-model-openai</artifactId>
</dependency>
```

2. In `application.properties`, comment out Ollama config and uncomment OpenAI config:
```properties
# Comment out Ollama config
# spring.ai.ollama.chat.options.model=llama3.2
# spring.ai.ollama.base-url=http://localhost:11434
# spring.ai.ollama.chat.options.temperature=0.7

# Uncomment OpenAI config
spring.ai.openai.chat.base-url=http://localhost:11434
spring.ai.openai.chat.options.model=llama3.2
spring.ai.openai.chat.options.temperature=0.7
spring.ai.openai.api-key=none
```

## Project Structure

```
├── src/
│   └── main/
│       ├── java/
│       │   └── edu/miu/springaidemo/
│       │       ├── SpringAiDemoApplication.java  # Main application with ChatClient config
│       │       ├── ChatController.java           # REST API endpoint
│       │       └── WeatherTool.java              # Custom weather tool
│       └── resources/
│           └── application.properties            # Configuration
├── docker-compose.yml                            # Docker setup for Ollama
├── pom.xml                                       # Maven dependencies
└── README.md                                     # This file
```

## API Endpoints

| Method | Endpoint | Parameter | Description |
|--------|----------|-----------|-------------|
| GET | /chat | prompt | Send a message to the chatbot |

## Author

Dawit - MSC in Computer Science, Enterprise Architecture Course
