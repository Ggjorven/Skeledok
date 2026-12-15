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

import skeledok.dtos.OtherModelResponse;
import skeledok.dtos.UpdateOtherModelRequest;
import skeledok.services.OtherModelService;

@RestController
@RequestMapping("/api/entity/other")
public class OtherController {
	///////////////////////////////////////////////////////////
	// Variables
	///////////////////////////////////////////////////////////
	private final OtherModelService mOtherModelService;

	///////////////////////////////////////////////////////////
	// Methods
	///////////////////////////////////////////////////////////
	public OtherController(OtherModelService service) {
		mOtherModelService = service;
	}

	// @PostMapping
	//    public Integer createOtherModel(@RequestBody CreateOtherModelRequest request) {
	//        try {
	//            OtherModel other_model = mOtherModelService.createOtherModel(request);
	//            return other_model.getId();
	//        } catch (IllegalArgumentException e) {
	//            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, e.getMessage());
	//        }
	//    }

	@GetMapping("/read-other-models")
	public List<OtherModelResponse> findAll() {
		return mOtherModelService.findAll();
	}

	@GetMapping("/read/{id}")
	public OtherModelResponse findById(@PathVariable Integer id) {
		return mOtherModelService.findById(id);
	}

	@PutMapping("/update/{id}")
	public OtherModelResponse update(@PathVariable Integer id, @Valid @RequestBody UpdateOtherModelRequest request) {
		return mOtherModelService.updateName(id, request.name());
	}

	@DeleteMapping("/others/{id}")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	public void delete(@PathVariable Integer id) {
		mOtherModelService.delete(id);
	}
}
