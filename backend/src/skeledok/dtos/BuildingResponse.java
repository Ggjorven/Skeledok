package skeledok.dtos;

import java.util.List;

public record BuildingResponse(Integer id, String name, PositionResponse position, DimensionResponse dimension, String blockTypeCode, String modelPath, String texturePath, List<VertexResponse> vertices) {
}
