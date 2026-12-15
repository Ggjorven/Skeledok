package skeledok.dto;

import java.util.List;

public record CreateBuildingRequest(String name, String blockTypeName, Double height, List<VertexRequest> vertices) {
}