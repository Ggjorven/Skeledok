package skeledok.controllers;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import skeledok.core.Logger;
import skeledok.dto.CreateBuildingRequest;

// NOTE: The frontend (Vite) runs on another port, so the browser needs CORS permission
@RestController
@RequestMapping("/api/entity/building")
@CrossOrigin(origins = "http://localhost:5173")
public class BuildingController {
    ///////////////////////////////////////////////////////////
    // Methods
    ///////////////////////////////////////////////////////////
    @PostMapping
    public String createBuilding(@RequestBody CreateBuildingRequest request) {
        Logger.info("Received building '%s' with %d vertices.", request.name(), request.vertices().size());
        return "ok";
    }
}