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

import skeledok.dtos.PlantResponse;
import skeledok.dtos.UpdatePlantRequest;
import skeledok.services.PlantService;

@RestController
@RequestMapping("/api/entity/plant")
public class PlantController {
	///////////////////////////////////////////////////////////
	// Variables
	///////////////////////////////////////////////////////////
	private final PlantService mPlantService;

	///////////////////////////////////////////////////////////
	// Methods
	///////////////////////////////////////////////////////////
	public PlantController(PlantService service) {
		mPlantService = service;
	}

	@GetMapping("/read-plants")
	public List<PlantResponse> findAll() {
		return mPlantService.findAll();
	}

	@GetMapping("/{id}")
	public PlantResponse findById(@PathVariable Integer id) {
		return mPlantService.findById(id);
	}

	@PutMapping("/{id}")
	public PlantResponse update(@PathVariable Integer id, @Valid @RequestBody UpdatePlantRequest request) {
		return mPlantService.updateName(id, request.name());
	}

	@DeleteMapping("/{id}")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	public void delete(@PathVariable Integer id) {
		mPlantService.delete(id);
	}

	// TODO: Add the ability to create a plant
	// @PostMapping
	// public Integer createPlant(@RequestBody CreatePlantRequest request) {
	// try {
	// Plant plant = mPlantService.createPlant(request);
	// return plant.getId();
	// } catch (IllegalArgumentException e) {
	// throw new ResponseStatusException(HttpStatus.BAD_REQUEST, e.getMessage());
	// }
	// }
}
