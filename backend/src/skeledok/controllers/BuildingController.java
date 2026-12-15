package skeledok.controllers;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.ui.Model;

import skeledok.dtos.CreateBuildingRequest;
import skeledok.entities.Building;
import skeledok.services.BuildingService;

// NOTE: The frontend (Vite) runs on another port, so the browser needs CORS permission
@RestController
@RequestMapping("/api/entity/building")
// TODO: localhost:5173 only works in development. Make this configurable for
// the deployed version.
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

	// Read
	@GetMapping("/read-buildings")
	public String getBuilding(Model model) {
		List<Building> products = mBuildingServiceRef.findAll();
		model.addAttribute("buildings", products);

		return "buildings-list";
	}

	@GetMapping("/read/{id}")
	public String getBuilding(@PathVariable Integer id, Model model) {
		List<Building> products = mBuildingServiceRef.findById(id);
		model.addAttribute("buildings", products);

		return "building-detail";
	}

	// Delete
	@DeleteMapping("/delete/{id}")
	public String deleteBuilding(@PathVariable Integer id) {
		// Notification could be added here.
		return "Successfully deleted building with ID" + id + ".";
	}

	@PutMapping("update/{id}")
	public String updateBuilding(@PathVariable Integer id, @RequestBody String name) {
		// Notification could be added here.
		return "Successfully deleted building with ID" + id + ".";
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
