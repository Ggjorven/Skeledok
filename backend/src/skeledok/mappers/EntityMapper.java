package skeledok.mappers;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;
import skeledok.dtos.*;
import skeledok.entities.*;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.ERROR)
public interface EntityMapper {
	// NOTE: Entity relationships are mapped to simple response DTOs, not JPA entities.
	@Mapping(target = "blockTypeCode", source = "blockType.code")
	BuildingResponse toResponse(Building building);
	PlantResponse toResponse(Plant plant);
	RoadResponse toResponse(Road road);
	OtherModelResponse toResponse(OtherModel otherModel);
	PositionResponse toResponse(Position position);
	DimensionResponse toResponse(Dimension dimension);
	VertexResponse toResponse(Vertex vertex);

	@Mapping(target = "building", ignore = true)
	Vertex toEntity(VertexRequest request);
}
