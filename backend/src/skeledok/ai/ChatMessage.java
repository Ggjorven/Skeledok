package skeledok.ai;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record ChatMessage(String role, String content) {
	///////////////////////////////////////////////////////////
	// Methods
	///////////////////////////////////////////////////////////
	public ChatMessage {
		if (role == null || !List.of("system", "user", "assistant", "tool").contains(role)) {
			throw new IllegalArgumentException("Unsupported chat role: " + role);
		}

		// TODO: Maybe an enum
	}
}
