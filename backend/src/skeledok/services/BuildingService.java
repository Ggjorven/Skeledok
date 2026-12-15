package skeledok.services;

import java.math.BigDecimal;
import java.math.RoundingMode;

import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import skeledok.core.Logger;
import skeledok.database.BlockTypeM3Repository;
import skeledok.database.BuildingRepository;
import skeledok.database.DimensionRepository;
import skeledok.database.PositionRepository;
import skeledok.dto.CreateBuildingRequest;
import skeledok.dto.VertexRequest;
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
    // NOTE: Approximate length of one degree latitude in meters
    private static final double METERS_PER_DEGREE = 111_320.0;

    private final BuildingRepository mBuildingRepository;
    private final PositionRepository mPositionRepository;
    private final DimensionRepository mDimensionRepository;
    private final BlockTypeM3Repository mBlockTypeM3Repository;

    ///////////////////////////////////////////////////////////
    // Methods
    ///////////////////////////////////////////////////////////
    public BuildingService(BuildingRepository buildingRepository, PositionRepository positionRepository,
                           DimensionRepository dimensionRepository, BlockTypeM3Repository blockTypeM3Repository) {
        mBuildingRepository = buildingRepository;
        mPositionRepository = positionRepository;
        mDimensionRepository = dimensionRepository;
        mBlockTypeM3Repository = blockTypeM3Repository;
    }

    // NOTE: Transactional means everything is saved, or nothing is (no half buildings on an error)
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

        Optional<BlockTypeM3> result = mBlockTypeM3Repository.findByName(request.blockTypeName());
        if (result.isEmpty()) {
            throw new IllegalArgumentException("Unknown block type: " + request.blockTypeName());
        }
        BlockTypeM3 blockType = result.get();

        // NOTE: The center is the average of the vertices, not the exact center of the area.
        // NOTE: The bounding box follows north/south and east/west, so a rotated building
        //       gets a bigger width/depth than it really has.
        // TODO: Calculate the real floor area (shoelace formula) and store it. Costs and persons
        //       in the Excel are per m3, so we need area * height for the totals (and the VIEW later).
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
        double width = (maxLon - minLon) * METERS_PER_DEGREE * Math.cos(Math.toRadians(centerLat));
        double depth = (maxLat - minLat) * METERS_PER_DEGREE;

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
            Vertex vertex = new Vertex();
            vertex.setSequenceNumber(vertexRequest.sequenceNumber());
            vertex.setLongitude(vertexRequest.longitude());
            vertex.setLatitude(vertexRequest.latitude());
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