package skeledok.ai;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;

import skeledok.core.Logger;

// NOTE: This is a BEAN, it gets constructed by Spring Boot
// When it is injected into the AIService class
@Component
public class OllamaAI implements AI {
	///////////////////////////////////////////////////////////
	// Variables
	///////////////////////////////////////////////////////////
	private final RestClient mClient;
	private final String mModel;
	private final int mContextSize;

	///////////////////////////////////////////////////////////
	// Methods
	///////////////////////////////////////////////////////////
	// NOTE: These values are either injected from the ENV variables:
	// SKELEDOK_OLLAMA_URL, SKELEDOK_OLLAMA_MODEL or SKELEDOK_OLLAMA_CONTEXT_SIZE
	// Or they are injected from the values in the application.yml
	public OllamaAI(@Value("${skeledok.ollama.url:http://localhost:11434}") String url,
			@Value("${skeledok.ollama.model:gemma4:e4b-it-q4_K_M}") String model,
			@Value("${skeledok.ollama.context-size:16384}") int contextSize) {
		if (model == null || model.isBlank()) {
			throw new IllegalArgumentException("Ollama model must not be blank");
		}

		if (contextSize < 1024) {
			throw new IllegalArgumentException("Ollama context size must be at least 1024 tokens");
		}

		mClient = RestClient.create(url);
		mModel = model;
		mContextSize = contextSize;
	}

	@Override
	public void init() {
		Logger.info("Initializing ollama AI...");

		try {
			mClient.post().uri("/api/show").body(Map.of("model", mModel)).retrieve().toBodilessEntity();
		} catch (RestClientException ex) {
			throw new IllegalStateException("Could not initialize Ollama model '" + mModel
					+ "'. Check the server and ensure the model is installed.", ex);
		}
	}

	@Override
	public ChatMessage chat(List<ChatMessage> messages, List<AITool> tools) {
		if (messages == null || messages.isEmpty()) {
			throw new IllegalArgumentException("Conversation must contain at least one message");
		}

		try {
			var body = new java.util.HashMap<String, Object>();
			body.put("model", mModel);
			body.put("messages", List.copyOf(messages));
			body.put("stream", false);
			body.put("options", Map.of("num_ctx", mContextSize));

			if (!tools.isEmpty()) {
				body.put("tools", tools.stream().map(tool -> Map.of(
						"type", "function",
						"function", Map.of(
								"name", tool.name(),
								"description", tool.description(),
								"parameters", tool.parameters())))
						.toList());
			}

			ChatResponse response = mClient.post().uri("/api/chat")
					.body(body)
					.retrieve().body(ChatResponse.class);

			if (response == null || response.message() == null || ((response.message().content() == null
					|| response.message().content().isBlank())
					&& (response.message().toolCalls() == null || response.message().toolCalls().isEmpty()))) {
				throw new IllegalStateException("Ollama returned a response without message content");
			}

			if ("length".equals(response.doneReason())) {
				throw new IllegalStateException("Ollama stopped because the response exceeded the context limit");
			}

			return response.message();
		} catch (RestClientException ex) {
			throw new IllegalStateException("Ollama chat request failed for model '" + mModel + "'", ex);
		}
	}

	///////////////////////////////////////////////////////////
	// Helper
	///////////////////////////////////////////////////////////
	private record ChatResponse(ChatMessage message,
			@com.fasterxml.jackson.annotation.JsonProperty("done_reason") String doneReason) {
	}
}
