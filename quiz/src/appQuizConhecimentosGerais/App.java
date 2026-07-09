package appQuizConhecimentosGerais;

import appQuizConhecimentosGerais.programacao.QuizProgramacao;
import framework.core.QuizTemplate;
import framework.view.QuizView;
import framework.view.SwingView;

public class App {
    public static void main(){
        QuizTemplate quiz = new QuizProgramacao();
        QuizView view = new SwingView(quiz, "Programação");
        quiz.setView(view);
        quiz.iniciar();
    }
}
