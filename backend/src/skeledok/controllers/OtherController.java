package skeledok.controllers;

//import skeledok.ai.ChatMessage;

import java.util.List;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/entity/other")
public class OtherController {
    private final OtherModelService mOtherModelServiceRef;

///////////////////////////////////////////////////////////
// Variables
    ///////////////////////////////////////////////////////////

    //Create
   // @PostMapping
//    public Integer createOtherModel(@RequestBody CreateOtherModelRequest request) {
//        try {
//            OtherModel other_model = mOtherModelServiceRef.createOtherModel(request);
//            return other_model.getId();
//        } catch (IllegalArgumentException e) {
//            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, e.getMessage());
//        }
//    }

    ///Though, I think we should rename Other to Furniture or something,
    ///because Other is vague in my opinion.

    //Read
    @GetMapping("/read-other-models")
    public String getOtherModel(Model model) {
        List<OtherModel> other_models = mOtherModelRef.findAll();
        model.addAttribute("other_models",other_models);

        return "other-models-list";
    }

    @GetMapping("/read/{id}")
    public String getOtherModel(@PathVariable Long id, Model model) {
        List<OtherModel> other_models = mOtherModelRef.findById(id);
        model.addAttribute("other_models",other_models);

        return "other-models-detail";
    }

    //Update
    @PutMapping("update/{id}")
    public String updateOther(@PathVariable Long id, @RequestBody String name) {
        // Notification could be added here.
        return "Successfully updated other entity with ID" + id + ".";
    }

    //Delete
    @DeleteMapping("/others/{id}")
    public String deleteOther(@PathVariable Long id) {
        // Notification could be added here.
        return "Successfully deleted other entity with ID" + id + ".";
    }
}
