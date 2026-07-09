package appQuizFutebol;

import appQuizConhecimentosGerais.programacao.QuizConhecimentosGerais;
import appQuizConhecimentosGerais.programacao.QuizFutebol;
import framework.core.QuizTemplate;
import framework.view.QuizView;
import framework.view.SwingView;
import framework.view.TerminalView;

public class App {
    public static void main(){
        QuizTemplate quiz = new QuizFutebol();
        QuizView view = new TerminalView(quiz);
        quiz.setView(view);
        quiz.iniciar();
    }
}
