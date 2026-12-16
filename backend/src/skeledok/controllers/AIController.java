package skeledok.controllers;

import skeledok.services.AIService;
import skeledok.ai.ChatMessage;

import java.util.List;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

// NOTE: This is a BEAN, AIService gets injected from Spring Boot
@RestController
@RequestMapping("/api/ai")
public class AIController {
	///////////////////////////////////////////////////////////
	// Variables
	///////////////////////////////////////////////////////////
	private final AIService mAIService;

	///////////////////////////////////////////////////////////
	// Methods
	///////////////////////////////////////////////////////////
	public AIController(AIService aiService) {
		mAIService = aiService;
	}

	// NOTE: The response contains only new messages, in conversation order.
	@PostMapping("/chat")
	public ChatResponse chat(@RequestBody ChatRequest request) {
		return new ChatResponse(mAIService.chat(request.messages()));
	}

	///////////////////////////////////////////////////////////
	// Helper
	///////////////////////////////////////////////////////////
	public record ChatRequest(List<ChatMessage> messages) {
	}

	public record ChatResponse(List<ChatMessage> messages) {
	}
}
