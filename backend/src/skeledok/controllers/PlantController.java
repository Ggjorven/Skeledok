package skeledok.controllers;

//import skeledok.ai.ChatMessage;

import java.util.List;

import skeledok.entities.Plant;
import skeledok.services.PlantService;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/entity/plant")
public class PlantController {
///////////////////////////////////////////////////////////
// Variables
///////////////////////////////////////////////////////////
    private final PlantService mPlantServiceRef;

    public PlantController(PlantService service) {
        this.mPlantServiceRef = service;
    }

    //Read
    @GetMapping("/read-plants")
    public String getPlant(Model model) {
        List<Plant> plants = mPlantServiceRef.findAll();
        model.addAttribute("plants",plants);

        return "plants-list";
    }

    @GetMapping("/read/{id}")
    public String getPlant(@PathVariable Long id, Model model) {
        List<Plant> plants = mPlantServiceRef.findById(id);
        model.addAttribute("plants",plants);

        return "plant-detail";
    }

    @DeleteMapping("/plants/{id}")
    public String deletePlant(@PathVariable Long id) {
        // Notification could be added here.
        return "Successfully deleted plant with ID" + id + ".";
    }

    @PutMapping("update/{id}")
    public String updatePlant(@PathVariable Long id, @RequestBody String name) {
        // Notification could be added here.
        return "Successfully updated other entity with ID" + id + ".";
    }

//    @PostMapping
//    public Integer createPlant(@RequestBody CreatePlantRequest request) {
//        try {
//            Plant plant = mPlantServiceRef.createPlant(request);
//            return plant.getId();
//        } catch (IllegalArgumentException e) {
//            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, e.getMessage());
//        }
//    }
}
