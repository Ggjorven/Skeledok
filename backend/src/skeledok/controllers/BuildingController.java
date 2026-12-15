package skeledok.controllers;

import java.util.List;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.server.ResponseStatusException;
import skeledok.dtos.CreateBuildingRequest;
import skeledok.entities.Building;

import skeledok.dtos.BuildingResponse;
import skeledok.dtos.UpdateBuildingRequest;
import skeledok.services.BuildingService;

// NOTE: The frontend runs on a separate port during development.
// TODO: Make the allowed origin configurable for deployment.
@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api/entity/building")
public class BuildingController {
	///////////////////////////////////////////////////////////
	// Variables
	///////////////////////////////////////////////////////////
	private final BuildingService mBuildingService;

	///////////////////////////////////////////////////////////
	// Methods
	///////////////////////////////////////////////////////////
	public BuildingController(BuildingService service) {
		mBuildingService = service;
	}

	@GetMapping("/read-buildings")
	public List<BuildingResponse> findAll() {
		return mBuildingService.findAll();
	}

	@GetMapping("/read/{id}")
	public BuildingResponse findById(@PathVariable Integer id) {
		return mBuildingService.findById(id);
	}

	@PutMapping("/update/{id}")
	public BuildingResponse update(@PathVariable Integer id, @Valid @RequestBody UpdateBuildingRequest request) {
		return mBuildingService.updateName(id, request.name());
	}

	@DeleteMapping("/delete/{id}")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	public void delete(@PathVariable Integer id) {
		mBuildingService.delete(id);
	}

	@PostMapping
	public Integer createBuilding(@RequestBody CreateBuildingRequest request) {
		try {
			Building building = mBuildingService.createBuilding(request);
			return building.getId();
		} catch (IllegalArgumentException ex) {
			throw new ResponseStatusException(HttpStatus.BAD_REQUEST, ex.getMessage(), ex);
		}
	}
}
