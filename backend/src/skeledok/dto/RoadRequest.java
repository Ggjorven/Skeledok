public record RoadRequest(Long road_id,
                              String road_name,
                              Long position_id,
                              Long dimension_id,
                              String texture_path,
                              Enum road_type) {
}