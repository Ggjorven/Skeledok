package skeledok.ai;

import java.util.Map;

public interface AITool {
	String name();

	String description();

	Map<String, Object> parameters();

	String execute(Map<String, Object> arguments);
}
