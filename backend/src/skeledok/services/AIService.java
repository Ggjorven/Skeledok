package skeledok.services;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import jakarta.annotation.PostConstruct;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import skeledok.config.Config;
import skeledok.ai.AI;
import skeledok.ai.AITool;
import skeledok.ai.ChatMessage;
import skeledok.ai.tools.SpoordokArea;
import skeledok.core.Logger;

@Service
public class AIService {
	///////////////////////////////////////////////////////////
	// Variables
	///////////////////////////////////////////////////////////
	private final AI mAI;
	private final List<AITool> mTools;
	private final Map<String, AITool> mToolsByName;

	///////////////////////////////////////////////////////////
	// Methods
	///////////////////////////////////////////////////////////
	// NOTE: The qualifier makes it so the OllamaAI class gets injected
	// NOTE 2: AITools are Components and all implementations get injected
	public AIService(@Qualifier("ollamaAI") AI ai, List<AITool> tools) {
		Logger.trace("Creating AIService using AI: {%s} with available tools: %s.", ai.toString(), tools.toString());

		mAI = ai;
		mTools = List.copyOf(tools);
		mToolsByName = tools.stream().collect(Collectors.toUnmodifiableMap(AITool::name, tool -> tool));
	}

	@PostConstruct
	public void init() {
		Logger.trace("Initializing AIService.");

		mAI.init();
	}

	public List<ChatMessage> chat(List<ChatMessage> messages) {
		if (messages == null || messages.isEmpty() || messages.stream().anyMatch(message -> message == null)) {
			throw new IllegalArgumentException("Conversation must contain at least one message");
		}

		Logger.trace("AIService: Got chat call with messages: %s", messages);

		List<ChatMessage> history = new ArrayList<>();
		history.add(new ChatMessage("system", "You are an assistant for the Spoordok digital twin. "
				+ "Use read_buildings to inspect the current buildings before placing a building. "
				+ "Only report a building as created after the tool confirms success. " + SpoordokArea.DESCRIPTION));
		history.addAll(messages);
		int originalMessageCount = history.size();

		for (int round = 0; round <= Config.MAX_TOOL_CALL_ROUNDTRIPS; round++) {
			ChatMessage response = mAI.chat(List.copyOf(history), mTools);

			if (response == null || !"assistant".equals(response.role())) {
				throw new IllegalStateException("AI returned an invalid assistant message");
			}

			if (response.toolCalls() == null || response.toolCalls().isEmpty()) {
				if (response.content() == null) {
					throw new IllegalStateException("AI returned no message content");
				}

				Logger.trace("Responding with: %s.", response.content());
				history.add(response);
				return List.copyOf(history.subList(originalMessageCount, history.size()));
			}

			if (round == Config.MAX_TOOL_CALL_ROUNDTRIPS) {
				throw new IllegalStateException("AI exceeded the tool call roundtrip limit");
			}

			history.add(response);

			for (ChatMessage.ToolCall call : response.toolCalls()) {
				if (call == null || call.function() == null || call.function().name() == null) {
					throw new IllegalStateException("AI returned an invalid tool call");
				}

				ChatMessage.FunctionCall function = call.function();
				Map<String, Object> arguments = function.arguments() == null ? Map.of() : function.arguments();
				Logger.trace("Executing tool_call '%s' with arguments: %s", function.name(), arguments);
				AITool tool = mToolsByName.get(function.name());
				String result;

				if (tool == null) {
					result = "Error: unknown tool '" + function.name() + "'";
				} else {
					try {
						result = tool.execute(arguments);

						if (result == null) {
							result = "Error: tool returned no result";
						}
					} catch (RuntimeException ex) {
						Logger.error("Tool '%s' failed: %s", function.name(), ex.getMessage());
						result = "Error: tool execution failed";
					}
				}

				Logger.trace("Result of tool_call '%s': %s", function.name(), result);
				history.add(new ChatMessage("tool", result, null, function.name()));
			}
		}

		throw new IllegalStateException("AI exceeded the tool call roundtrip limit");
	}
}
