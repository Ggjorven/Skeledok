package skeledok.services;

import skeledok.Config;
import skeledok.ai.AI;
import skeledok.ai.ChatMessage;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

// NOTE: AIService is a Spring Boot Service and created and managed by Spring boot
// References to this class can be injected into @Component's constructors
@Service
public class AIService {
	///////////////////////////////////////////////////////////
	// Variables
	///////////////////////////////////////////////////////////
	private final AI mAI;

	///////////////////////////////////////////////////////////
	// Methods
	///////////////////////////////////////////////////////////
	public AIService(AI ai) {
		mAI = ai;
	}

	public void init() {
		mAI.init();
	}

	public String chat(List<ChatMessage> messages) {
		if (messages == null || messages.isEmpty()) {
			throw new IllegalArgumentException("Conversation must contain at least one message");
		}

		return "SUPER REALISTIC AI RESPONSE.";
	}
}
