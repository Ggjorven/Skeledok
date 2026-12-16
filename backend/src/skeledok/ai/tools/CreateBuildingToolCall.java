package skeledok.ai.tools;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Component;

import skeledok.ai.AITool;
import skeledok.dtos.CreateBuildingRequest;
import skeledok.dtos.VertexRequest;
import skeledok.entities.Building;
import skeledok.services.BuildingService;

// NOTE: This is a BEAN created by Spring Boot
@Component
public class CreateBuildingToolCall implements AITool {
	///////////////////////////////////////////////////////////
	// Variables
	///////////////////////////////////////////////////////////
	private final BuildingService mBuildingService;

	///////////////////////////////////////////////////////////
	// Methods
	///////////////////////////////////////////////////////////
	public CreateBuildingToolCall(BuildingService buildingService) {
		mBuildingService = buildingService;
	}

	@Override
	public String name() {
		return "create_building";
	}

	@Override
	public String description() {
		return "Create a building after checking existing buildings with read_buildings. "
				+ "Ask the user for dimensions in meters and a location using compass directions or nearby buildings "
				+ "when needed; do not ask the user for coordinates. Determine the footprint coordinates yourself. "
				+ "For a relative size such as small or large, infer the dimensions from existing buildings or "
				+ "choose reasonable dimensions for the building type when no suitable comparison exists. "
				+ "Use an ordered, non-intersecting footprint of at least three corners. "
				+ "Do not claim the building was created if the tool returns an error. "
				+ "The entire footprint must be inside the Spoordok boundary in the system instructions.";
	}

	@Override
	public Map<String, Object> parameters() {
		return Map.of("type", "object", "properties", Map.of(
				"name", Map.of("type", "string", "description", "Building name"),
				"blockTypeCode", Map.of("type", "string", "enum", List.of("A", "B", "C", "D"),
						"description", "A: detached house, B: terraced house, C: apartments, D: business building"),
				"height", Map.of("type", "number", "description", "Building height in meters, greater than zero"),
				"vertices", Map.of("type", "array", "minItems", 3, "description", "Footprint corners in order",
						"items", Map.of("type", "object", "properties", Map.of(
								"longitude", Map.of("type", "number"), "latitude", Map.of("type", "number")),
								"required", List.of("longitude", "latitude")))),
				"required", List.of("name", "blockTypeCode", "height", "vertices"));
	}

	@Override
	public String execute(Map<String, Object> arguments) {
		try {
			if (!(arguments.get("name") instanceof String name) || name.isBlank()
					|| !(arguments.get("blockTypeCode") instanceof String code)
					|| !List.of("A", "B", "C", "D").contains(code)
					|| !(arguments.get("height") instanceof Number height)
					|| !Double.isFinite(height.doubleValue()) || height.doubleValue() <= 0
					|| !(arguments.get("vertices") instanceof List<?> points)) {
				return "Error: provide a name, block type A-D, positive height and at least three vertices.";
			}

			List<VertexRequest> vertices = new ArrayList<>();
			for (Object point : points) {
				if (!(point instanceof Map<?, ?> vertex) || !(vertex.get("longitude") instanceof Number longitude)
						|| !(vertex.get("latitude") instanceof Number latitude)) {
					return "Error: each vertex must contain numeric longitude and latitude.";
				}

				vertices.add(new VertexRequest(vertices.size(), longitude.doubleValue(), latitude.doubleValue()));
			}

			if (!SpoordokArea.containsFootprint(vertices)) {
				return "Error: the footprint must be a non-intersecting polygon entirely inside Spoordok. "
						+ SpoordokArea.DESCRIPTION;
			}

			Building building = mBuildingService.createBuilding(new CreateBuildingRequest(name, code,
					height.doubleValue(), vertices));
			return "Building created successfully. ID: " + building.getId() + ", name: " + building.getName();
		} catch (IllegalArgumentException ex) {
			return "Error: " + ex.getMessage();
		}
	}
}
