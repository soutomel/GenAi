package acc.br.GenAi.service;

import acc.br.GenAi.model.PromptResponse;
import acc.br.GenAi.repository.PromptResponseRepository;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class GeminiService {

    private final ChatClient chatClient;
    private final PromptResponseRepository repository;

    public GeminiService(ChatClient.Builder builder,
                         PromptResponseRepository repository) {

        this.chatClient = builder.build();
        this.repository = repository;
    }

    public String perguntar(String prompt) {

        String resposta = chatClient.prompt()
                .user(prompt)
                .call()
                .content();

        PromptResponse pr = new PromptResponse();

        pr.setPrompt(prompt);
        pr.setResposta(resposta);

        repository.save(pr);

        return resposta;
    }
}