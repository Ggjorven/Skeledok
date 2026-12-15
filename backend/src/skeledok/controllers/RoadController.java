package skeledok.controllers;
//import skeledok.ai.ChatMessage;

import java.util.List;

import skeledok.entities.Road;
import skeledok.services.RoadService;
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
@RequestMapping("/api/entity/road")
public class RoadController {
    ///////////////////////////////////////////////////////////
    // Variables
    ///////////////////////////////////////////////////////////
    private final RoadService mRoadServiceRef;

    public RoadController(RoadService service) {
        this.mRoadServiceRef = service;
    }


    //Create
//    @PostMapping
//    public Integer createRoad(@RequestBody CreateRoadRequest request) {
//        try {
//            Road road = mRoadServiceRef.createRoad(request);
//            return road.getId();
//        } catch (IllegalArgumentException e) {
//            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, e.getMessage());
//        }
//    }

    //Read
    @GetMapping("/read-roads")
    public String getRoad(Model model) {
        List<Road> roads = mRoadServiceRef.findAll();
        model.addAttribute("roads",roads);

        return "roads-list";
    }

    @GetMapping("/read/{id}")
    public String getRoad(@PathVariable Long id, Model model) {
        List<Road> roads = mRoadServiceRef.findById(id);
        model.addAttribute("roads",roads);

        return "road-detail";
    }

    //Update
    @PutMapping("update/{id}")
    public String updateRoad(@PathVariable Long id, @RequestBody String name) {
        // Notification could be added here.
        return "Successfully updated road with ID" + id + ".";
    }

    //Delete
    @DeleteMapping("/roads/{id}")
    public String deleteRoad(@PathVariable Long id) {
        // Notification could be added here.
        return "Successfully deleted road with ID" + id + ".";
    }
}