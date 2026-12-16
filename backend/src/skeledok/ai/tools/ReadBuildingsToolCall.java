package skeledok.ai.tools;

import java.util.Map;

import org.springframework.stereotype.Component;

import skeledok.ai.AITool;
import skeledok.services.BuildingService;

// NOTE: This is a BEAN created by Spring Boot
@Component
public class ReadBuildingsToolCall implements AITool {
	///////////////////////////////////////////////////////////
	// Variables
	///////////////////////////////////////////////////////////
	private final BuildingService mBuildingService;

	///////////////////////////////////////////////////////////
	// Methods
	///////////////////////////////////////////////////////////
	public ReadBuildingsToolCall(BuildingService buildingService) {
		mBuildingService = buildingService;
	}

	@Override
	public String name() {
		return "read_buildings";
	}

	@Override
	public String description() {
		return "Read the current buildings and their positions, dimensions and footprint vertices. "
				+ SpoordokArea.DESCRIPTION;
	}

	@Override
	public Map<String, Object> parameters() {
		return Map.of("type", "object", "properties", Map.of());
	}

	@Override
	public String execute(Map<String, Object> arguments) {
		return SpoordokArea.DESCRIPTION + "\nCurrent buildings: " + mBuildingService.findAll();
	}
}
