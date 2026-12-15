package skeledok.dtos;

public record OtherModelResponse(Integer id, String name, PositionResponse position, DimensionResponse dimension, String modelPath, String texturePath) {
}
