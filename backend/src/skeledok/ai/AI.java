package skeledok.ai;

import java.util.List;

public interface AI {
	void init();

	String chat(List<ChatMessage> messages);
}
