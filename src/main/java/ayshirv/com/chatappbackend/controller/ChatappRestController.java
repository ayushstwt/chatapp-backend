package ayshirv.com.chatappbackend.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/api")
public class ChatappRestController {

    private ChatClient chatClient;

    public ChatappRestController(ChatClient.Builder chatClient) {
        this.chatClient = chatClient.build();
    }

    @GetMapping("/ask")
    public ResponseEntity<?> askQuestion(@RequestParam String question)
    {
        log.debug(question);
        var content = chatClient.prompt(question).call().content();
        if (content.equals(""))
        {
            return ResponseEntity.badRequest().build();
        }
        return ResponseEntity.ok(content);
    }
}
