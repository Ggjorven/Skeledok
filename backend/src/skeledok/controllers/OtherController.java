package skeledok.controllers;

import java.util.List;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import skeledok.entities.OtherModel;
import skeledok.services.OtherModelService;

@RestController
@RequestMapping("/api/entity/other")
public class OtherController {
	///////////////////////////////////////////////////////////
	// Variables
	///////////////////////////////////////////////////////////
	private final OtherModelService mOtherModelServiceRef;

	///////////////////////////////////////////////////////////
	// Methods
	///////////////////////////////////////////////////////////
	public OtherController(OtherModelService service) {
		this.mOtherModelServiceRef = service;
	}

	// Create
	// @PostMapping
	//    public Integer createOtherModel(@RequestBody CreateOtherModelRequest request) {
	//        try {
	//            OtherModel other_model = mOtherModelServiceRef.createOtherModel(request);
	//            return other_model.getId();
	//        } catch (IllegalArgumentException e) {
	//            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, e.getMessage());
	//        }
	//    }

	// TODO: Consider renaming Other to Furniture because Other is vague.

	// Read
	@GetMapping("/read-other-models")
	public String getOtherModel(Model model) {
		List<OtherModel> other_models = mOtherModelServiceRef.findAll();
		model.addAttribute("other_models", other_models);

		return "other-models-list";
	}

	@GetMapping("/read/{id}")
	public String getOtherModel(@PathVariable Integer id, Model model) {
		List<OtherModel> other_models = mOtherModelServiceRef.findById(id);
		model.addAttribute("other_models", other_models);

		return "other-models-detail";
	}

	// Update
	@PutMapping("update/{id}")
	public String updateOther(@PathVariable Integer id, @RequestBody String name) {
		// Notification could be added here.
		return "Successfully updated other entity with ID" + id + ".";
	}

	// Delete
	@DeleteMapping("/others/{id}")
	public String deleteOther(@PathVariable Integer id) {
		// Notification could be added here.
		return "Successfully deleted other entity with ID" + id + ".";
	}
}
