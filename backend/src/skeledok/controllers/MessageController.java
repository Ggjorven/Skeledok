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
    public MessageController(){
    }

    @GetMapping("/get/{id}")
    public MessageRequest getMessage(@PathVariable Long id) {
        MessageRequest
        return
    }
}