package skeledok.controllers;

//import skeledok.services.AIService;
//import skeledok.ai.ChatMessage;

import java.util.List;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/api/entity")
public class EntityController {
    ///////////////////////////////////////////////////////////
    // Variables
    ///////////////////////////////////////////////////////////
    private final BuildingService mBuildingServiceRef;
    public EntityController(BuildingService = BuildingService){
        mBuildingServiceRef = BuildingService;
    }

    //CRUD - Building
    @GetMapping("/building/{id}")
    public BuildingRequest getBuilding(@PathVariable Long id) {
        // Code here
    }

    @DeleteMapping("/building/{id}")
    public String deleteBuilding(@PathVariable Long id) {
        // Temporarily. Notification should be added here.
        return "Successfully deleted building with ID" + id + ".";
    }

    // CRUD - Plant
    @GetMapping("/plant/{id}")
    public PlantRequest getPlant(@PathVariable Long id) {
        //Code here
    }

    @DeleteMapping("/plant/{id}")
    public String deletePlant(@PathVariable Long id) {
        // Temporarily. Notification should be added here.
        return "Successfully deleted plant with ID" + id + ".";
    }

    // CRUD - Road
    @GetMapping("/road/{id}")
    public RoadRequest getRoad(@PathVariable Long id) {
        //Code here
    }

    @DeleteMapping("/road/{id}")
    public String deleteRoad(@PathVariable Long id) {
        // Temporarily. Notification should be added here.
        return "Successfully deleted road with ID" + id + ".";
    }

    //CRUD - Other
    //Though, I think we should rename Other to Furniture or something,
    //because Other is vague in my opinion.
    @GetMapping("/other/{id}")
    public OtherRequest getOther(@PathVariable Long id) {
        //Code here
    }

    @DeleteMapping("/other/{id}")
    public String deleteOther(@PathVariable Long id) {
        // Temporarily. Notification should be added here.
        return "Successfully deleted other entity with ID" + id + ".";
    }
}