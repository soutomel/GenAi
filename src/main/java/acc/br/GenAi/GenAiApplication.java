package acc.br.GenAi;

import acc.br.GenAi.service.GeminiService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;

import javax.swing.*;

@SpringBootApplication
public class GenAiApplication {

	public static void main(String[] args) {
		System.setProperty("java.awt.headless", "false");
		SpringApplication.run(GenAiApplication.class, args);
	}

	@Bean
	public ApplicationRunner executarJOption(GeminiService geminiService) {
		return args -> {
			String pergunta = PromptSwing.pedirPrompt();

			if (pergunta != null && !pergunta.isBlank()) {
				String resposta = geminiService.perguntar(pergunta);

				JOptionPane.showMessageDialog(
						null,
						"Pergunta:\n" + pergunta + "\n\nResposta:\n" + resposta,
						"Resposta do Gemini",
						JOptionPane.INFORMATION_MESSAGE
				);
			} else {
				JOptionPane.showMessageDialog(null, "Nenhuma pergunta foi digitada.");
			}
		};
	}
}