public record PlantRequest(Long plant_id,
                              String plant_name,
                              Long position_id,
                              Long dimension_id,
                              String model_path,
                              String texture_path) {
}