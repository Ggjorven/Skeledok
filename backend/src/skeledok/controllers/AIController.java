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
	private final AIService mAIServiceRef;

	///////////////////////////////////////////////////////////
	// Methods
	///////////////////////////////////////////////////////////
	public AIController(AIService aiServiceRef) {
		mAIServiceRef = aiServiceRef;
	}

	@PostMapping("/chat")
	public ChatResponse chat(@RequestBody ChatRequest request) {
		return new ChatResponse(mAIServiceRef.chat(request.messages()));
	}

	///////////////////////////////////////////////////////////
	// Helper
	///////////////////////////////////////////////////////////
	public record ChatRequest(List<ChatMessage> messages) {
	}

	public record ChatResponse(String response) {
	}
}
