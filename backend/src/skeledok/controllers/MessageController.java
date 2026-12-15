package skeledok.controllers;

//import skeledok.services.AIService;
//import skeledok.ai.ChatMessage;

import java.util.List;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/api/message")
public class MessageController {
    ///////////////////////////////////////////////////////////
    // Variables
    ///////////////////////////////////////////////////////////

    @GetMapping("/get/{id}")
    public MessageRequest getMessage(@PathVariable Long id) {
      //Code here
    }

    @DeleteMapping("/delete/{id}")
    public String deleteMessage(@PathVariable Long id) {
        // Temporarily. Notification should be added here.
        return "Successfully deleted message with ID" + id + ".";
    }

    public record MessageRequest(Long message_id,
                                 String other_name,
                                 Long position_id,
                                 Long dimension_id,
                                 String model_path,
                                 String texture_path) {
    }


}