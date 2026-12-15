package skeledok.dtos;

import java.util.List;

public record CreateBuildingRequest(String name,
		String blockTypeCode,
		Double height,
		List<VertexRequest> vertices) {
}
