package skeledok.controllers;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import skeledok.dto.CreateBuildingRequest;
import skeledok.entities.Building;
import skeledok.services.BuildingService;

// NOTE: The frontend (Vite) runs on another port, so the browser needs CORS permission
@RestController
@RequestMapping("/api/entity/building")
// TODO: localhost:5173 only works in development. Make this configurable for the deployed version.
@CrossOrigin(origins = "http://localhost:5173")
public class BuildingController {
    ///////////////////////////////////////////////////////////
    // Variables
    ///////////////////////////////////////////////////////////
    private final BuildingService mBuildingServiceRef;

    ///////////////////////////////////////////////////////////
    // Methods
    ///////////////////////////////////////////////////////////
    public BuildingController(BuildingService buildingServiceRef) {
        mBuildingServiceRef = buildingServiceRef;
    }

    @PostMapping
    public Integer createBuilding(@RequestBody CreateBuildingRequest request) {
        try {
            Building building = mBuildingServiceRef.createBuilding(request);
            return building.getId();
        } catch (IllegalArgumentException e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, e.getMessage());
        }
    }
}