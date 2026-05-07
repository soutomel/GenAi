package acc.br.GenAi;

import javax.swing.*;

public class PromptSwing {

    public static String pedirPrompt() {
        return JOptionPane.showInputDialog(
                null,
                "Digite sua pergunta:",
                "Pergunta para o Gemini",
                JOptionPane.QUESTION_MESSAGE
        );
    }
}