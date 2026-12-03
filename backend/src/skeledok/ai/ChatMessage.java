package skeledok.ai;

import java.util.List;
import java.util.Map;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record ChatMessage(
		String role,
		String content,
		@JsonProperty("tool_calls") List<ToolCall> toolCalls,
		@JsonProperty("tool_name") String toolName) {
	///////////////////////////////////////////////////////////
	// Methods
	///////////////////////////////////////////////////////////
	public ChatMessage {
		if (role == null || !List.of("system", "user", "assistant", "tool").contains(role)) {
			throw new IllegalArgumentException("Unsupported chat role: " + role);
		}

		if (toolCalls != null) {
			toolCalls = List.copyOf(toolCalls);
		}
	}

	public ChatMessage(String role, String content) {
		this(role, content, null, null);
	}

	///////////////////////////////////////////////////////////
	// Helper
	///////////////////////////////////////////////////////////
	@JsonInclude(JsonInclude.Include.NON_NULL)
	public record ToolCall(String type, FunctionCall function) {
	}

	public record FunctionCall(String name, Map<String, Object> arguments) {
	}
}
