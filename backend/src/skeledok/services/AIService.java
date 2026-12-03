package skeledok.services;

import skeledok.core.Logger;
import skeledok.ai.AI;
import skeledok.ai.ChatMessage;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Qualifier;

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
	public AIService(@Qualifier("ollamaAI") AI ai) { // NOTE: The qualifier makes it so the OllamaAI class gets injected
		Logger.trace("Creating AIService.");

		mAI = ai;
	}

	public void init() {
		Logger.trace("Initializing AIService.");

		mAI.init();
	}

	public String chat(List<ChatMessage> messages) {
		Logger.trace("AIService: Got chat call with messages: %s", messages.toString());

		if (messages == null || messages.isEmpty()) {
			throw new IllegalArgumentException("Conversation must contain at least one message");
		}

		return "SUPER REALISTIC AI RESPONSE.";
	}
}
