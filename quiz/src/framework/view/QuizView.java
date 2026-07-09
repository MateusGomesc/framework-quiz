package framework.view;

import framework.core.Pergunta;

public interface QuizView {
    void exibirPergunta(Pergunta pergunta);
    void exibirResultadoFinal(int acertos, int erros, double pontos);
}
