package appQuizConhecimentosGerais;

import appQuizConhecimentosGerais.programacao.QuizConhecimentosGerais;
import framework.core.QuizTemplate;
import framework.view.QuizView;
import framework.view.SwingView;

public class App {
    public static void main(){
        QuizTemplate quiz = new QuizConhecimentosGerais();
        QuizView view = new SwingView(quiz, "Conhecimentos Gerais");
        quiz.setView(view);
        quiz.iniciar();
    }
}
