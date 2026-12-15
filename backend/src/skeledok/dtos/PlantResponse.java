package skeledok.dtos;

public record PlantResponse(Integer id, String name, PositionResponse position, DimensionResponse dimension, String modelPath, String texturePath) {
}
