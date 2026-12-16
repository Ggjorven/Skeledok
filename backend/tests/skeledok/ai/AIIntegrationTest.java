package skeledok.ai;

import skeledok.services.AIService;

import java.util.List;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class AIIntegrationTest {
	@Test
	void rejectsBlankAssistantResponseAfterToolCall() {
		AI ai = mock(AI.class);
		var call = new ChatMessage.ToolCall("function", new ChatMessage.FunctionCall("unknown", java.util.Map.of()));
		when(ai.chat(anyList(), anyList()))
				.thenReturn(new ChatMessage("assistant", null, List.of(call), null))
				.thenReturn(new ChatMessage("assistant", "  "));

		AIService service = new AIService(ai, List.of());
		assertThrows(IllegalStateException.class, () -> service.chat(List.of(new ChatMessage("user", "Hello"))));
	}

	@Test
	void stopsRepeatedToolCallsAtConfiguredLimit() {
		AI ai = mock(AI.class);

		var call = new ChatMessage.ToolCall("function", new ChatMessage.FunctionCall("unknown", java.util.Map.of()));
		var response = new ChatMessage("assistant", null, List.of(call), null);

		when(ai.chat(anyList(), anyList())).thenReturn(response);

		AIService service = new AIService(ai, List.of());

		assertThrows(IllegalStateException.class, () -> service.chat(List.of(new ChatMessage("user", "Hello"))));

		verify(ai, times(skeledok.config.Config.MAX_TOOL_CALL_ROUNDTRIPS + 1)).chat(anyList(), anyList());
	}
}
