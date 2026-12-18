package flashcard.quiz;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class FlashcardController {

    @GetMapping("/")
    public String home() {
        return "index";
    }
}