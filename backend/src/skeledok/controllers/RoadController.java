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

import skeledok.dtos.RoadResponse;
import skeledok.dtos.UpdateRoadRequest;
import skeledok.services.RoadService;

@RestController
@RequestMapping("/api/entity/road")
public class RoadController {
	///////////////////////////////////////////////////////////
	// Variables
	///////////////////////////////////////////////////////////
	private final RoadService mRoadService;

	///////////////////////////////////////////////////////////
	// Methods
	///////////////////////////////////////////////////////////
	public RoadController(RoadService service) {
		mRoadService = service;
	}

	@GetMapping("/read-roads")
	public List<RoadResponse> findAll() {
		return mRoadService.findAll();
	}

	@GetMapping("/{id}")
	public RoadResponse findById(@PathVariable Integer id) {
		return mRoadService.findById(id);
	}

	@PutMapping("/{id}")
	public RoadResponse update(@PathVariable Integer id, @Valid @RequestBody UpdateRoadRequest request) {
		return mRoadService.updateName(id, request.name());
	}

	@DeleteMapping("/{id}")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	public void delete(@PathVariable Integer id) {
		mRoadService.delete(id);
	}

	// TODO: Add ability to create a road
	// @PostMapping
	// public Integer createRoad(@RequestBody CreateRoadRequest request) {
	// try {
	// Road road = mRoadService.createRoad(request);
	// return road.getId();
	// } catch (IllegalArgumentException e) {
	// throw new ResponseStatusException(HttpStatus.BAD_REQUEST, e.getMessage());
	// }
	// }
}
