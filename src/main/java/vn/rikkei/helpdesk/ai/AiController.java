package vn.rikkei.helpdesk.ai;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/ai")
public class AiController {

    private final AiTriageService aiTriageService;

    public AiController(AiTriageService aiTriageService) {
        this.aiTriageService = aiTriageService;
    }

    @PostMapping("/triage")
    public TriageResponse triage(@Valid @RequestBody TriageRequest req) {
        return aiTriageService.triage(req);
    }
}
