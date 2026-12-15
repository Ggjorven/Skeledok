package skeledok.controllers;

import skeledok.dtos.BuildingDTO;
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

    //CRUD - Building
    @GetMapping("/buildings")
    public BuildingResponse getBuilding(BuildingDTO buildingDTO, Model model) {
        return model.addAttribute("buildings", buildingDTO);
    }

//    @GetMapping("/buildings/{id}")
//    public BuildingResponse getBuilding(@PathVariable Long id, Model model) {
//        return model.new BuildingRequest(id);
//    }
//
//    @DeleteMapping("/buildings/{id}")
//    public String deleteBuilding(@PathVariable Long id) {
//        // Notification could be added here.
//        return "Successfully deleted building with ID" + id + ".";
//    }
//
//    // CRUD - Plant
//    @GetMapping("/plants/{id}")
//    public PlantRequest getPlant(@PathVariable Long id) {
//        //Code here
//    }
//
//    @DeleteMapping("/plants/{id}")
//    public String deletePlant(@PathVariable Long id) {
//        // Notification could be added here.
//        return "Successfully deleted plant with ID" + id + ".";
//    }
//
//    // CRUD - Road
//    @GetMapping("/roads/{id}")
//    public RoadRequest getRoad(@PathVariable Long id) {
//        //Code here
//    }
//
//    @DeleteMapping("/roads/{id}")
//    public String deleteRoad(@PathVariable Long id) {
//        // Notification could be added here.
//        return "Successfully deleted road with ID" + id + ".";
//    }
//
//    //CRUD - Other
//    //Though, I think we should rename Other to Furniture or something,
//    //because Other is vague in my opinion.
//    @GetMapping("/others/{id}")
//    public OtherRequest getOther(@PathVariable Long id) {
//        //Code here
//    }
//
//    @DeleteMapping("/others/{id}")
//    public String deleteOther(@PathVariable Long id) {
//        // Notification could be added here.
//        return "Successfully deleted other entity with ID" + id + ".";
//    }
}