package skeledok.dtos;

public record RoadResponse(Integer id, String name, PositionResponse position, DimensionResponse dimension, String texturePath, skeledok.entities.RoadType roadType) {
}
