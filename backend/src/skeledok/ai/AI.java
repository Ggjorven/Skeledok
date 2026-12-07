package skeledok.ai;

import java.util.List;

public interface AI {
	void init();

	ChatMessage chat(List<ChatMessage> messages, List<AITool> tools);
}
