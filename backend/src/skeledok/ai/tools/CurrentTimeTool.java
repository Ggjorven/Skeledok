package skeledok.ai.tools;

import java.time.Instant;
import java.util.Map;

import org.springframework.stereotype.Component;

import skeledok.ai.AITool;
import skeledok.core.Logger;

// NOTE: This is a BEAN created by Spring Boot
@Component
public class CurrentTimeTool implements AITool {
	///////////////////////////////////////////////////////////
	// Methods
	///////////////////////////////////////////////////////////
	@Override
	public String name() {
		return "get_current_time";
	}

	@Override
	public String description() {
		return "Get the current date and time in UTC.";
	}

	@Override
	public Map<String, Object> parameters() {
		return Map.of("type", "object", "properties", Map.of());
	}

	@Override
	public String execute(Map<String, Object> arguments) {
		Logger.trace("Executing tool_call: CurrentTimeTool");
		String result = Instant.now().toString();
		Logger.trace("Responding to tool_call with: %s", result);
		return result;
	}
}
