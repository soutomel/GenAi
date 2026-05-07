package acc.br.GenAi.repository;

import acc.br.GenAi.model.PromptResponse;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PromptResponseRepository
        extends JpaRepository<PromptResponse, Long> {
}