package acc.br.GenAi.controller;

import acc.br.GenAi.service.GeminiService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/gemini")
public class GeminiController {

    private final GeminiService service;

    public GeminiController(GeminiService service) {
        this.service = service;
    }

    @GetMapping ("/{prompt}")
    public ResponseEntity<String> perguntar(@PathVariable String prompt) {
        String resposta = service.perguntar(prompt);
        return ResponseEntity.ok(resposta);
    }
}