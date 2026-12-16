package skeledok.ai.tools;

import java.util.Map;
import java.util.Locale;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import skeledok.ai.AITool;
import skeledok.dtos.BuildingResponse;
import skeledok.dtos.VertexResponse;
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
		return "Read the current buildings and their positions, dimensions and footprint vertices.";
	}

	@Override
	public Map<String, Object> parameters() {
		return Map.of("type", "object", "properties", Map.of());
	}

	@Override
	public String execute(Map<String, Object> arguments) {
		return "Buildings (coordinates in longitude, latitude degrees; dimensions in meters):\n"
				+ mBuildingService.findAll().stream().map(this::formatBuilding).collect(Collectors.joining("\n"));
	}

	///////////////////////////////////////////////////////////
	// Private methods
	///////////////////////////////////////////////////////////
	private String formatBuilding(BuildingResponse building) {
		String vertices = building.vertices().stream().map(this::formatVertex).collect(Collectors.joining(" "));
		return String.format(Locale.ROOT, "id=%s name=%s type=%s center=(%.6f,%.6f) width=%s depth=%s height=%s footprint=%s",
				building.id(), building.name(), building.blockTypeCode(), building.position().x(), building.position().y(),
				building.dimension().width(), building.dimension().depth(), building.dimension().height(), vertices);
	}

	private String formatVertex(VertexResponse vertex) {
		return String.format(Locale.ROOT, "(%.6f,%.6f)", vertex.longitude(), vertex.latitude());
	}
}
