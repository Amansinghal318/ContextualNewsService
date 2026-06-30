package com.example.contextual_news_service_1;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication(exclude = {
		org.springframework.ai.model.openai.autoconfigure.OpenAiAudioSpeechAutoConfiguration.class
})
@EnableCaching
public class ContextualNewsService1Application {

	public static void main(String[] args) {
		SpringApplication.run(ContextualNewsService1Application.class, args);
	}

}
