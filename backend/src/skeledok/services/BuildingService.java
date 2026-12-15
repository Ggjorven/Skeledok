package skeledok.services;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.Optional;
import java.util.HashSet;
import java.util.Set;

import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import skeledok.mappers.EntityMapper;
import skeledok.dtos.BuildingResponse;
import org.springframework.transaction.annotation.Transactional;

import skeledok.config.Config;
import skeledok.core.Logger;
import skeledok.repositories.BlockTypeM3Repository;
import skeledok.repositories.BuildingRepository;
import skeledok.repositories.DimensionRepository;
import skeledok.repositories.PositionRepository;
import skeledok.dtos.CreateBuildingRequest;
import skeledok.dtos.VertexRequest;
import skeledok.entities.BlockTypeM3;
import skeledok.entities.Building;
import skeledok.entities.Dimension;
import skeledok.entities.Position;
import skeledok.entities.Vertex;

// NOTE: All building logic lives here, so both the controller and (later) an AI tool can use it
@Service
public class BuildingService {
	///////////////////////////////////////////////////////////
	// Variables
	///////////////////////////////////////////////////////////
	private final BuildingRepository mBuildingRepository;
	private final EntityMapper mEntityMapper;
	private final PositionRepository mPositionRepository;
	private final DimensionRepository mDimensionRepository;
	private final BlockTypeM3Repository mBlockTypeM3Repository;

	///////////////////////////////////////////////////////////
	// Methods
	///////////////////////////////////////////////////////////
	public BuildingService(BuildingRepository buildingRepository, PositionRepository positionRepository,
			DimensionRepository dimensionRepository, BlockTypeM3Repository blockTypeM3Repository,
			EntityMapper entityMapper) {
		mBuildingRepository = buildingRepository;
		mEntityMapper = entityMapper;
		mPositionRepository = positionRepository;
		mDimensionRepository = dimensionRepository;
		mBlockTypeM3Repository = blockTypeM3Repository;
	}

	@Transactional(readOnly = true)
	public List<BuildingResponse> findAll() {
		return mBuildingRepository.findAll().stream().map(mEntityMapper::toResponse).toList();
	}

	@Transactional(readOnly = true)
	public BuildingResponse findById(Integer id) {
		return mEntityMapper.toResponse(getBuilding(id));
	}

	@Transactional
	public BuildingResponse updateName(Integer id, String name) {
		Building building = getBuilding(id);
		building.setName(name);
		return mEntityMapper.toResponse(building);
	}

	@Transactional
	public void delete(Integer id) {
		mBuildingRepository.delete(getBuilding(id));
	}

	private Building getBuilding(Integer id) {
		return mBuildingRepository.findById(id)
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Building not found"));
	}

	// NOTE: Transactional means everything is saved, or nothing is (no half
	// buildings on an error)
	@Transactional
	public Building createBuilding(CreateBuildingRequest request) {
		if (request.vertices() == null || request.vertices().size() < 3) {
			throw new IllegalArgumentException("A building needs at least 3 vertices.");
		}
		if (request.name() == null || request.name().isBlank()) {
			throw new IllegalArgumentException("A building needs a name.");
		}
		if (request.height() == null || request.height() < 0) {
			throw new IllegalArgumentException("A building needs a height of 0 or more.");
		}
		Set<Integer> sequences = new HashSet<>();
		for (VertexRequest vertex : request.vertices()) {
			if (vertex == null || vertex.sequenceNumber() == null || vertex.sequenceNumber() < 0
					|| !sequences.add(vertex.sequenceNumber())) {
				throw new IllegalArgumentException("Each vertex needs a unique non-negative sequence number.");
			}
			if (vertex.longitude() == null || !Double.isFinite(vertex.longitude())
					|| vertex.longitude() < -180 || vertex.longitude() > 180
					|| vertex.latitude() == null || !Double.isFinite(vertex.latitude())
					|| vertex.latitude() < -90 || vertex.latitude() > 90) {
				throw new IllegalArgumentException("Each vertex needs a valid longitude and latitude.");
			}
		}

		Optional<BlockTypeM3> result = mBlockTypeM3Repository.findByCode(request.blockTypeCode());
		if (result.isEmpty()) {
			throw new IllegalArgumentException("Unknown block type code: " + request.blockTypeCode());
		}
		BlockTypeM3 blockType = result.get();

		// NOTE: The center is the average of the vertices, not the exact center of the
		// area.
		// NOTE: The bounding box follows north/south and east/west, so a rotated
		// building
		// gets a bigger width/depth than it really has.
		// TODO: Calculate the real floor area (shoelace formula) and store it. Costs
		// and persons
		// in the Excel are per m3, so we need area * height for the totals (and the
		// VIEW later).
		// Center and bounding box of all vertices
		double minLon = Double.MAX_VALUE;
		double maxLon = -Double.MAX_VALUE;
		double minLat = Double.MAX_VALUE;
		double maxLat = -Double.MAX_VALUE;
		double sumLon = 0;
		double sumLat = 0;

		for (VertexRequest vertex : request.vertices()) {
			minLon = Math.min(minLon, vertex.longitude());
			maxLon = Math.max(maxLon, vertex.longitude());
			minLat = Math.min(minLat, vertex.latitude());
			maxLat = Math.max(maxLat, vertex.latitude());
			sumLon += vertex.longitude();
			sumLat += vertex.latitude();
		}

		int count = request.vertices().size();
		double centerLon = sumLon / count;
		double centerLat = sumLat / count;

		Position position = new Position();
		position.setX(centerLon);
		position.setY(centerLat);
		// NOTE: z = 0 means the building stands on ground level.
		position.setZ(0.0);
		mPositionRepository.save(position);

		// Dimension in meters
		double width = (maxLon - minLon) * Config.METERS_PER_DEGREE * Math.cos(Math.toRadians(centerLat));
		double depth = (maxLat - minLat) * Config.METERS_PER_DEGREE;

		Dimension dimension = new Dimension();
		dimension.setWidth(toMeters(width));
		dimension.setDepth(toMeters(depth));
		dimension.setHeight(toMeters(request.height()));
		mDimensionRepository.save(dimension);

		// Building with its vertices
		Building building = new Building();
		building.setName(request.name());
		building.setBlockType(blockType);
		building.setPosition(position);
		building.setDimension(dimension);

		for (VertexRequest vertexRequest : request.vertices()) {
			Vertex vertex = mEntityMapper.toEntity(vertexRequest);
			building.addVertex(vertex);
		}

		Building saved = mBuildingRepository.save(building);
		Logger.info("Saved building '%s' with id %d.", saved.getName(), saved.getId());
		return saved;
	}

	///////////////////////////////////////////////////////////
	// Private methods
	///////////////////////////////////////////////////////////
	private BigDecimal toMeters(double value) {
		return BigDecimal.valueOf(value).setScale(3, RoundingMode.HALF_UP);
	}
}
